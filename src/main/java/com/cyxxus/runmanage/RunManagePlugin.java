package com.cyxxus.runmanage;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.events.GameTick;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

import java.awt.*;
import java.awt.event.KeyEvent;

@Slf4j
@PluginDescriptor(
	name = "Run Energy Manager",
	description = "Manages when you run based off of run energy and weight"
)
public class RunManagePlugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private RunManageConfig config;

	@Subscribe
	public void onGameTick(GameTick gt)
	{
		int runState = client.getVarpValue(173);
		if(runState == 1) {
			if(Math.min(client.getWeight(), 64) >=
					Math.max(64 * ((client.getEnergy() / 100) - config.bottomThreshold()) / (config.topThreshold() - config.bottomThreshold()), 0))
			{
				try {
					(new Robot()).keyPress(KeyEvent.VK_CONTROL);
				}
				catch(AWTException ex){}
			}
			else
			{
				try {
					(new Robot()).keyRelease(KeyEvent.VK_CONTROL);
				}
				catch(AWTException ex){}
			}
		}
	}

	@Provides
	RunManageConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(RunManageConfig.class);
	}
}
