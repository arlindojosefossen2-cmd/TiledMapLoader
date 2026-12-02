package main;


import java.awt.Graphics2D;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import br.com.ajf.simplegamelibrary.model.core.Game;
import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;
import br.com.ajf.tiledmap.dom.EmbebedTiledMapLoader;
import br.com.ajf.tiledmap.dom.TiledMap;
import br.com.ajf.tiledmap.parser.TiledImageLayerParser;
import br.com.ajf.tiledmap.tiles.ByteTileManager;
import br.com.ajf.tiledmap.tiles.ITile;
import br.com.ajf.tiledmap.tiles.TileAnimated;

public final class MainGameSceneTest extends AbstractScene
{
	private ByteTileManager intTileManager;
	TileAnimated anim;

	public MainGameSceneTest(IGame game)
	{
		super(game);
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
		try
		{
			final TiledMap map = new EmbebedTiledMapLoader().load("/maps/world.tmx");
			
			intTileManager = new ByteTileManager(map);
			
			final List<ITile> tiles = intTileManager.getTiles();
			
			anim = (tiles.get(1) instanceof TileAnimated) ?  (TileAnimated) tiles.get(1) : null;
		
			final Map<Integer, byte[][]> mad = intTileManager.getDatas();
			 
			mad.keySet().stream().mapToInt(Integer::valueOf).forEach(key -> 
			{
				System.out.println("Map key: "+key);
				final byte[][] d = mad.get(key);
				
				for (byte[] aD : d)
				{
					for (byte anAD : aD)
					{
						System.out.print(anAD+",");
					}
					System.out.println();
				}
				
			});
			
			final List<TiledImageLayerParser> imagesLayer = intTileManager.getImageLayers();
			
			imagesLayer.forEach(p -> System.out.println("id: " + p.getId() + ", name: " + p.getName()));
		}
		catch (SAXException | IOException | ParserConfigurationException e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public void draw(Graphics2D g2d)
	{
		g2d.drawImage(anim.getImage(), 220, 220,64,64, null);
	}

	@Override
	public void update(float delta)
	{
		anim.update(delta);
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