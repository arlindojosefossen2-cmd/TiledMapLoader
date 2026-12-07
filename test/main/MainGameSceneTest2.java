package main;


import br.com.ajf.simplegamelibrary.model.core.Game;
import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.inputs.GameAction;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;
import br.com.ajf.tiledmap.dom.EmbedTiledMapLoader;
import br.com.ajf.tiledmap.dom.TiledMap;
import br.com.ajf.tiledmap.tiles.ByteTileManager;
import br.com.ajf.tiledmap.tiles.ByteTiledMapRender;

import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

@SuppressWarnings("serial")
public final class MainGameSceneTest2 extends AbstractScene
{
	private  final int PLAYER_X;
	private  final int PLAYER_Y;
	private ByteTiledMapRender tiledMapRender;
	
	int x;
	int y;
	
	Rectangle rect = new Rectangle(32, 32);
	
	GameAction up = new GameAction("up");
	GameAction down = new GameAction("down");
	GameAction left = new GameAction("left");
	GameAction right = new GameAction("right");

	public MainGameSceneTest2(IGame game)
	{
		super(game);
		PLAYER_X = game.getScreenWidth() / 2 - 32 / 2;
		PLAYER_Y = game.getScreenHieght() / 2 - 32 / 2;
		rect.x= PLAYER_X;
		rect.y = PLAYER_Y;
	}

	public static void main(String[] args)
	{
		final IGame game = new Game("MainGameTestScene", 800, 800, 30);
		game.addScene(new MainGameSceneTest2(game));
		game.start();
	}
	
	@Override
	public void start()
	{
		this.inputs.mapToKey(up, KeyEvent.VK_UP);
		this.inputs.mapToKey(down, KeyEvent.VK_DOWN);
		this.inputs.mapToKey(left, KeyEvent.VK_LEFT);
		this.inputs.mapToKey(right, KeyEvent.VK_RIGHT);
		
		x = PLAYER_X;
		y = PLAYER_Y;
		
		try
		{
			final TiledMap map = new EmbedTiledMapLoader().load("/maps/t2.tmx");
			
			final ByteTileManager byteTileManager = new ByteTileManager(map,2f);
			
			tiledMapRender = byteTileManager.createTiledMapRender();
		}
		catch (SAXException | IOException | ParserConfigurationException e)
		{
			e.printStackTrace();
		}
	}
	
	@Override
	public void draw(Graphics2D g2d)
	{
		this.tiledMapRender.render(g2d, x, y, PLAYER_X, PLAYER_Y);
	
		g2d.setColor(Color.red);
		g2d.fillRect(rect.x, rect.y, rect.width, rect.height);
	}

	@Override
	public void update(float delta)
	{
		if(up.ispressed())
		{
			y -= 10;
		}
		else if(down.ispressed())
		{
			y += 10;
		}
		else if(left.ispressed())
		{
			x -= 10;
		}
		else if(right.ispressed())
		{
			x += 10;
		}
		
		this.tiledMapRender.update(delta);
	}

	@Override
	public void stop()
	{
		
	}

	@Override
	public void resize(int xPos, int yPos, int width, int height)
	{
		
	}
}