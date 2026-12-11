package main;


import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;

import br.com.ajf.tiledmap.dom.EmbedTiledMapLoader;
import br.com.ajf.tiledmap.utils.*;
import org.xml.sax.SAXException;

import br.com.ajf.simplegamelibrary.model.core.Game;
import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.inputs.GameAction;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;

import br.com.ajf.tiledmap.dom.TiledMap;

import br.com.ajf.tiledmap.tiles.ByteTileManager;
import br.com.ajf.tiledmap.tiles.ByteTiledMapRender;

@SuppressWarnings("serial")
public final class MainGameSceneTest extends AbstractScene
{
	private int PLAYER_X;
	private int PLAYER_Y;
	private ByteTiledMapRender tiledMapRender;
	
	int x;
	int y;
	
	Rectangle rect = new Rectangle(32, 32);
	
	GameAction up = new GameAction("up");
	GameAction down = new GameAction("down");
	GameAction left = new GameAction("left");
	GameAction right = new GameAction("right");
	
	private List<TiledPoint> points;
	private List<TiledRectangle> rects;
	private List<TiledTransition> transitions;
	private List<TiledObjectTileRect> okees;

	public MainGameSceneTest(IGame game)
	{
		super(game);
        PLAYER_X = (game.getScreenWidth() - 32) / 2;
        PLAYER_Y = (game.getScreenHieght() - 32) / 2;
		rect.x= PLAYER_X;
		rect.y = PLAYER_Y;
	}

	public static void main(String[] args)
	{
		final IGame game = new Game("MainGameTestScene", 800, 800, 30);
		game.addScene(new MainGameSceneTest(game));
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
			final TiledMap map = new EmbedTiledMapLoader().load("/maps/world.tmx");
			
			final ByteTileManager byteTileManager = new ByteTileManager(map,2f);
			
			tiledMapRender = byteTileManager.createTiledMapRender(); 
			
			points = map.getPoints("Position", 2f);
			
			rects = map.getRects("Rectangle", 2f);
			
			transitions = map.getTransitions("Transition", 2f);
			
			okees = map.getObjectTileRects("Okee", 2);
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
		
		g2d.setColor(Color.GREEN);
		if(!points.isEmpty())
		{
			points.forEach(p -> p.draw(g2d, -x + PLAYER_X, -y + PLAYER_Y));
		}
		
		g2d.setColor(Color.blue);
		if(!rects.isEmpty())
		{
			rects.forEach(r -> r.draw(g2d, -x + PLAYER_X, -y + PLAYER_Y));
		}
		g2d.setColor(Color.YELLOW);
		if(!transitions.isEmpty())
		{
			transitions.forEach(t -> t.draw(g2d, -x + PLAYER_X, -y + PLAYER_Y));
		}
		
		g2d.setColor(Color.BLACK);
		if(!okees.isEmpty())
		{
			okees.forEach(t -> t.draw(g2d, -x + PLAYER_X, -y + PLAYER_Y));
			okees.forEach(tr -> this.tiledMapRender.renderObjectFromTileList(g2d, tr, -x + PLAYER_X, -y + PLAYER_Y));
		}
		
		this.tiledMapRender.renderImageLayer(g2d, -x + PLAYER_X, -y + PLAYER_Y);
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
		PLAYER_X = (width - 32) / 2;
	    PLAYER_Y = (height- 32) / 2;
	}
}