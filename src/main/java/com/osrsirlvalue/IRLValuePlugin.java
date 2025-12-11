package com.osrsirlvalue;

import com.google.inject.Provides;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.events.MenuEntryAdded;
import net.runelite.api.widgets.Widget;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.game.ItemManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.tooltip.Tooltip;
import net.runelite.client.ui.overlay.tooltip.TooltipManager;

@Slf4j
@PluginDescriptor(
        name = "IRL Value",
        description = "Shows estimated real-world value for items based on a GP -> cash conversion rate.",
        tags = {"irl", "value", "gold", "cash"}
)
public class IRLValuePlugin extends Plugin
{
    private static final double GP_PER_MILLION = 1_000_000d;

    private final DecimalFormat currencyFormat = new DecimalFormat("#,##0.00",
            new DecimalFormatSymbols(Locale.US));
    private final NumberFormat gpFormat = NumberFormat.getInstance(Locale.US);

    @Inject
    private Client client;

    @Inject
    private TooltipManager tooltipManager;

    @Inject
    private ItemManager itemManager;

    @Inject
    private IRLValueConfig config;

    @Provides
    IRLValueConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(IRLValueConfig.class);
    }

    @Subscribe
    public void onMenuEntryAdded(MenuEntryAdded event)
    {
        if (!"Examine".equalsIgnoreCase(event.getOption()))
        {
            return;
        }

        final int itemId = event.getItemId() > 0 ? event.getItemId() : event.getIdentifier();
        if (itemId <= 0)
        {
            return;
        }

        final int quantity = resolveQuantity(event);
        final int price = itemManager.getItemPrice(itemId);
        if (price <= 0)
        {
            return;
        }

        final long gpTotal = (long) price * Math.max(quantity, 1);
        final double irlValue = (gpTotal / GP_PER_MILLION) * config.usdPerMil();

        final String irlText = config.currencySymbol() + currencyFormat.format(irlValue);
        final String tooltipText = config.showGp()
                ? String.format("IRL: %s (%s gp)", irlText, gpFormat.format(gpTotal))
                : "IRL: " + irlText;

        tooltipManager.add(new Tooltip(tooltipText));
    }

    private int resolveQuantity(MenuEntryAdded event)
    {
        final int widgetId = event.getActionParam1();
        final int index = event.getActionParam0();

        Widget container = client.getWidget(widgetId);
        Widget itemWidget = findChild(container, index);

        if (itemWidget != null && itemWidget.getItemQuantity() > 0)
        {
            return itemWidget.getItemQuantity();
        }

        return 1;
    }

    private Widget findChild(Widget container, int index)
    {
        if (container == null || index < 0)
        {
            return null;
        }

        Widget[] possible = container.getDynamicChildren();
        if (possible != null && index < possible.length)
        {
            return possible[index];
        }

        possible = container.getStaticChildren();
        if (possible != null && index < possible.length)
        {
            return possible[index];
        }

        possible = container.getChildren();
        if (possible != null && index < possible.length)
        {
            return possible[index];
        }

        return null;
    }
}

