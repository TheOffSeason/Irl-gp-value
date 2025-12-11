package com.osrsirlvalue;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("irlvalue")
public interface IRLValueConfig extends Config
{
    @ConfigItem(
            position = 0,
            keyName = "usdPerMil",
            name = "USD per million",
            description = "Dollars (or local currency) per 1,000,000 GP. Example: 0.18."
    )
    default double usdPerMil()
    {
        return 0.18;
    }

    @ConfigItem(
            position = 1,
            keyName = "currencySymbol",
            name = "Currency symbol",
            description = "Prefix for the IRL value, e.g. $, €, £."
    )
    default String currencySymbol()
    {
        return "$";
    }

    @ConfigItem(
            position = 2,
            keyName = "showGp",
            name = "Show raw GP",
            description = "Include the GP total next to the IRL value in the tooltip."
    )
    default boolean showGp()
    {
        return true;
    }
}

