package com.cyxxus.runmanage;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.KeyCode;
import net.runelite.api.events.FocusChanged;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

import java.awt.AWTException;
import java.awt.Robot;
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

	private int oldRunState = -1;
	private boolean wasManaged = false;
	private boolean focused = true;

	private void pressControl()
	{
		if(!client.isKeyPressed(KeyCode.KC_CONTROL)) {
			try {
				(new Robot()).keyPress(KeyEvent.VK_CONTROL);
				if(config.showMessages()) {
					client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "<col=600080>Run Energy Manager holding ctrl...</col>", null);
				}
			} catch (AWTException ex) {
			}
		}
	}

	private void releaseControl()
	{
		if(client.isKeyPressed(KeyCode.KC_CONTROL)) {
			try {
				(new Robot()).keyRelease(KeyEvent.VK_CONTROL);
				if(config.showMessages()) {
					client.addChatMessage(ChatMessageType.GAMEMESSAGE, "", "<col=600080>Run Energy Manager releasing ctrl</col>", null);
				}
			} catch (AWTException ex) {
			}
		}
	}

	@Subscribe
	public void onGameTick(GameTick gt)
	{
		if(client.getGameState() == GameState.LOGGED_IN && focused) {
			int runState = client.getVarpValue(173);
			if (runState == 0) {
				if (Math.min(client.getWeight(), 64) <=
						Math.max(64 * ((client.getEnergy() / 100) - config.bottomThreshold()) / (config.topThreshold() - config.bottomThreshold()), 0)) {
					pressControl();
				} else {
					releaseControl();
				}
			} else if(oldRunState != runState) {
				releaseControl();
			}
			wasManaged = true;
			oldRunState = runState;
		} else if (wasManaged) {
			releaseControl();
			wasManaged = false;
		}
	}

	@Provides
	RunManageConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(RunManageConfig.class);
	}

	@Subscribe
	protected void onGameStateChanged(GameStateChanged gsc)
	{
		if(gsc.getGameState() != GameState.LOGGED_IN
				&& gsc.getGameState() != GameState.LOADING) {
			releaseControl();
		}
	}

	@Subscribe
	protected void onFocusChanged(FocusChanged fc)
	{
		focused = fc.isFocused();
		releaseControl();
	}
}
