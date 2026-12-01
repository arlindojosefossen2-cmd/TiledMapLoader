package br.com.ajf.tiledmap.dom;

import java.awt.Graphics2D;
import java.awt.Image;
import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import br.com.ajf.simplegamelibrary.model.core.Game;
import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;
import br.com.ajf.tiledmap.parser.TiledTileSetParser;

public final class MainGameSceneTest extends AbstractScene
{
	Image image;
	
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
			final TiledMap map = new EmbebedTiledMapLoader().load("/maps/test.tmx");
			final TiledTileSet tileSet = map.getTilesets().get(0);
			
			final TiledTileSetParser tparser = new TiledTileSetParser(tileSet);
			
			image = tparser.getTiles().get(0).getImage();
			
		}
		catch (SAXException | IOException | ParserConfigurationException e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public void draw(Graphics2D g2d)
	{
		if(image != null)
		{
			g2d.drawImage(image, 200,200, null);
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