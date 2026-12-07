package main;

import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.inputs.GameAction;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;
import br.com.ajf.tiledmap.dom.EmbedTiledMapLoader;
import br.com.ajf.tiledmap.dom.TiledMap;
import br.com.ajf.tiledmap.tiles.ByteTileManager;
import br.com.ajf.tiledmap.tiles.ByteTiledMapRender;
import br.com.ajf.tiledmap.utils.TiledPoint;
import br.com.ajf.tiledmap.utils.TiledRectangle;
import br.com.ajf.tiledmap.utils.TiledTransition;

import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.List;

@SuppressWarnings("serial")
public final class MainGameSceneTest2 extends AbstractScene
{
	private  final int PLAYER_X;
	private  final int PLAYER_Y;
	private ByteTiledMapRender tiledMapRender;
	
	private final TiledTransition player = new TiledTransition();
	
	GameAction up = new GameAction("up");
	GameAction down = new GameAction("down");
	GameAction left = new GameAction("left");
	GameAction right = new GameAction("right");
	
	private List<TiledRectangle> collisions;
	private List<TiledTransition> transitions;
	
	private int[] layers;

	public MainGameSceneTest2(IGame game)
	{
		super(game);
		
		PLAYER_X = game.getScreenWidth() / 2 - 32 / 2;
		PLAYER_Y = game.getScreenHieght() / 2 - 32 / 2;
	}
	
	@Override
	public void start()
	{
		this.inputs.mapToKey(up, KeyEvent.VK_UP);
		this.inputs.mapToKey(down, KeyEvent.VK_DOWN);
		this.inputs.mapToKey(left, KeyEvent.VK_LEFT);
		this.inputs.mapToKey(right, KeyEvent.VK_RIGHT);
		
		try
		{
			final TiledMap map = new EmbedTiledMapLoader().load("/maps/t2.tmx");
			
			final ByteTileManager byteTileManager = new ByteTileManager(map,2f);
			
			tiledMapRender = byteTileManager.createTiledMapRender();
			
			layers = tiledMapRender.getLayers();
			
			final TiledPoint position = map.getPoints("Position", 2f).get(0);
			
			player.setxPos(position.getxPos());
			player.setyPos(position.getyPos());
			player.setWidth(32);
			player.setHeight(32);
			player.setId(0);
			player.setName("Player");
			player.setLayer(0);
			
			collisions = map.getRects("Collision", 2f);
			
			transitions = map.getTransitions("Transition", 2f);
			
		}
		catch (SAXException | IOException | ParserConfigurationException e)
		{
			e.printStackTrace();
		}
	}
	
	public static boolean intersects(TiledRectangle r1,TiledRectangle r2)
	{
		if(r1 == null || r2 == null)
		{
			return false;
		}
		
		if(r1.getWidth() <= 0 || r1.getHeight() <= 0 || r2.getWidth() <= 0 || r2.getHeight() <= 0)
		{
			return false;
		}
		
		return r2.getxPos() + r2.getWidth() > r1.getxPos() &&
				r2.getyPos() + r2.getHeight() > r1.getyPos() &&
				r2.getxPos() < r1.getxPos() + r1.getWidth() &&
				r2.getyPos() < r1.getyPos() + r1.getHeight();
	}
	
	@Override
	public void draw(Graphics2D g2d)
	{
		for(int layer : layers)
		{
			this.tiledMapRender.render(g2d, 
					(int)player.getxPos(),
					(int)player.getyPos(), 
					PLAYER_X, PLAYER_Y,layer);
	
			if(player.getLayer() == layer)
			{
				g2d.setColor(Color.red);
				g2d.fillRect(PLAYER_X,PLAYER_Y,
						Math.round(player.getWidth()),
						Math.round(player.getHeight()));
			}
		}
	}

	@Override
	public void update(float delta)
	{
		if(up.ispressed())
		{
			player.setyPos(player.getyPos()-10);
			
			this.collisions.stream().filter(r -> intersects(player, r)).forEach(r -> player.setyPos(r.getyPos() + r.getHeight() + 1));
			
		}
		else if(down.ispressed())
		{
			player.setyPos(player.getyPos()+10);
			
			this.collisions.stream().filter(r -> intersects(player, r)).forEach(r -> player.setyPos(r.getyPos() - player.getHeight() - 1));
		}
		else if(left.ispressed())
		{
			player.setxPos(player.getxPos()-10);
			
			this.collisions.stream().filter(r -> intersects(player, r)).forEach(r -> player.setxPos(r.getxPos() + r.getWidth() + 1));
		}
		else if(right.ispressed())
		{
			player.setxPos(player.getxPos()+10);
			
			this.collisions.stream().filter(r -> intersects(player, r)).forEach(r -> player.setxPos(r.getxPos() - player.getWidth() - 1));
		}
		
		this.transitions.stream().filter(tr -> intersects(tr, player)).forEach(tr -> player.setLayer(tr.getLayer()));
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