package main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;

import br.com.ajf.simplegamelibrary.model.core.Game;
import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.inputs.GameAction;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;

/**
*@author Arlindo Jose Fossem . Date: Dec 7, 2026.
*@version 1.0v.
*@since 1.5v.
**/
@SuppressWarnings("serial")
public final class MainMenuSceneTest extends AbstractScene
{
	private final GameAction start = new GameAction("start", GameAction.DETECT_INITIAL_PRES_ONLY);
	
	public MainMenuSceneTest(IGame game)
	{
		super(game);
	}

	public static void main(String[] args)
	{
		final IGame game = new Game("MainGameTestScene2", 800, 800, 30);
		game.addScene(new MainMenuSceneTest(game));
		game.start();
	}

	@Override
	public void start()
	{
		this.inputs.mapToKey(start, KeyEvent.VK_ENTER);
	}

	@Override
	public void update(float delta)
	{
		if(start.ispressed())
		{
			setStop(true);
		}
	}

	@Override
	public void draw(Graphics2D g2d)
	{
		g2d.setFont(g2d.getFont().deriveFont(Font.BOLD, 32));
		g2d.setColor(Color.white);
		g2d.drawString("Press Enter", 380, 380);
	}

	@Override
	public void stop()
	{
		game.addScene(new MainGameSceneTest2(game));
	}

	@Override
	public void resize(int xPos, int yPos, int width, int height)
	{
		
	}
}