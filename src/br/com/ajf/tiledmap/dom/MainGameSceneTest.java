package br.com.ajf.tiledmap.dom;

import java.awt.Graphics2D;
import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import br.com.ajf.simplegamelibrary.model.core.Game;
import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;
import br.com.ajf.tiledmap.dom.parser.TiledImageParser;
import br.com.ajf.tiledmap.dom.parser.TiledLayerDataParser;

public final class MainGameSceneTest extends AbstractScene
{
	TiledImageParser image;
	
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
			final TiledMap map = new TiledMapLoader().load("/maps/test.tmx");
			
			final TiledImageLayer imageLayer = map.getImagelayers().get(0);
			
			if(imageLayer != null)
			{
				image = new TiledImageParser(imageLayer);
			}
			
			final TiledLayerDataParser dataParser = new TiledLayerDataParser();
			final short[][] data = dataParser.parseDataToShortDoubleArray(map.getLayers().get(1));
			
			for (short[] aData : data)
			{
				for (short anAData : aData)
				{
					System.out.print(anAData+",");
				}
				System.out.println();
			}
			
			
			System.out.println(map);
		}
		catch (SAXException | IOException | ParserConfigurationException e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public void draw(Graphics2D g2d)
	{
		if(image != null && image.getImage() != null)
		{
			g2d.drawImage(image.getImage(), 0, 0, null);
		}
	}

	@Override
	public void update(float delta)
	{
		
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