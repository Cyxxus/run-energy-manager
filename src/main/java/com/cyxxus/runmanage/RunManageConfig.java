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
		description = "Threshold where character runs regardless of weight"
	)
	default int topThreshold()
	{
		return 80;
	}

	@ConfigItem(
			keyName = "bottomThreshold",
			name = "Bottom Threshold",
			description = "Threshold where character only runs with 0 weight"
	)
	default int bottomThreshold()
	{
		return 20;
	}
}
