package com.cyxxus.runmanage;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup("runManage")
public interface RunManageConfig extends Config
{
	@ConfigItem(
		keyName = "topThreshold",
		name = "Top Threshold",
		description = "Threshold where character runs regardless of weight",
		position = 0
	)
	default int topThreshold()
	{
		return 80;
	}

	@ConfigItem(
		keyName = "bottomThreshold",
		name = "Bottom Threshold",
		description = "Threshold where character only runs with 0 weight",
		position = 1
	)
	default int bottomThreshold()
	{
		return 20;
	}

	@ConfigItem(
			keyName = "showMessages",
			name = "Show Messages",
			description = "Show messages for when ctrl is pressed and released",
			position = 2
	)
	default boolean showMessages()
	{
		return true;
	}
}
