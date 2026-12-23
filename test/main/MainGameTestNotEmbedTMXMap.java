package main;

import java.awt.Graphics2D;

import br.com.ajf.simplegamelibrary.model.core.Game;
import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;
import br.com.ajf.tilemaploader.tmx.TMXMap;
import br.com.ajf.tilemaploader.tmx.sax.TMXMapSAXLoader;
import br.com.ajf.tilemaploader.tmx.tiles.ByteTMXMapManager;
import br.com.ajf.tilemaploader.tmx.tiles.ByteTMXMapRender;

/**
 * The Class MainGameTestNotEmbedTMXMap.
 * 
 * <p>Test TMXMap loader and render when Not Embed Tileset 
 * <br>need change the files names int the tmx file and tsx file
 * <br>for load from resource path</p>
 */
@SuppressWarnings("serial")
public class MainGameTestNotEmbedTMXMap extends AbstractScene
{
	
	/** The brender. */
	private ByteTMXMapRender brender;

	/**
	 * Instantiates a new main game test not embed TMX map.
	 *
	 * @param game the game
	 */
	public MainGameTestNotEmbedTMXMap(IGame game)
	{
		super(game);
	}

	/**
	 * The main method.
	 *
	 * @param args the arguments
	 */
	public static void main(String[] args)
	{
		final IGame game = new Game("Test",720,576,30);
		game.addScene(new MainGameTestNotEmbedTMXMap(game));
		game.start();
	}

	/**
	 * Start.
	 */
	@Override
	public void start()
	{
		final TMXMap map = new TMXMapSAXLoader().load("/maps/t3.tmx");
		final ByteTMXMapManager ma = new ByteTMXMapManager(map);
		brender = ma.createTiledMapRender();
	}

	/**
	 * Update.
	 *
	 * @param delta the delta
	 */
	@Override
	public void update(float delta)
	{
		brender.update(delta);
	}

	/**
	 * Draw.
	 *
	 * @param g2d the g 2 d
	 */
	@Override
	public void draw(Graphics2D g2d)
	{
		brender.render(g2d, 720/2, 576/2, 720/2, 576/2);
	}

	/**
	 * Stop.
	 */
	@Override
	public void stop()
	{
		
	}

	/**
	 * Resize.
	 *
	 * @param xPos the x pos
	 * @param yPos the y pos
	 * @param width the width
	 * @param height the height
	 */
	@Override
	public void resize(int xPos, int yPos, int width, int height)
	{
		
	}
}