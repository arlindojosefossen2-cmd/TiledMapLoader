package br.com.ajf.tiledmap.dom;

import java.awt.Graphics2D;
import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import br.com.ajf.simplegamelibrary.model.core.Game;
import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;
import br.com.ajf.tiledmap.dom.parser.TiledImageParsed;

/**
*@author Arlindo Jose Fossem . Date: Nov 30, 2026.
*@version 1.0v.
*@since 1.5v.
**/
public final class MainGameSceneTest extends AbstractScene
{
	TiledImageParsed image;
	
	public MainGameSceneTest(IGame game)
	{
		super(game);
	}

	public static void main(String[] args)
	{
		final IGame game = new Game("MainGameTestScene", 720, 576, 30);
		game.addScene(new MainGameSceneTest(game));
		game.start();
	}
	
	@Override
	public void start()
	{
		final TiledMap map = new TiledMap();
		try
		{
			map.load("/maps/test.tmx");
		} 
		catch (SAXException | IOException | ParserConfigurationException e)
		{
			e.printStackTrace();
		}
		
		final TiledImageLayer imageLayer = map.getImagelayers().get(0);
		
		if(imageLayer != null)
		{
			image = new TiledImageParsed(imageLayer);
		}
		
		System.out.println(map);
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