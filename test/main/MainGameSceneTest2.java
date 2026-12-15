package main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.util.List;

import br.com.ajf.simplegamelibrary.model.core.IGame;
import br.com.ajf.simplegamelibrary.model.inputs.GameAction;
import br.com.ajf.simplegamelibrary.model.scenes.AbstractScene;
import br.com.ajf.tilemaploader.tmx.TMXMap;
import br.com.ajf.tilemaploader.tmx.sax.EmbedTMXMapSAXLoader;
import br.com.ajf.tilemaploader.tmx.tiles.ByteTMXMapManager;
import br.com.ajf.tilemaploader.tmx.tiles.ByteTMXMapRender;
import br.com.ajf.tilemaploader.tmx.utils.TMXObjectRectangle;

@SuppressWarnings("serial")
public final class MainGameSceneTest2 extends AbstractScene
{
	private int PLAYER_X;
	private int PLAYER_Y;
	
	private ByteTMXMapRender tiledMapRender;

	private final TMXObjectRectangle player = new TMXObjectRectangle();

	GameAction up = new GameAction("up");
	GameAction down = new GameAction("down");
	GameAction left = new GameAction("left");
	GameAction right = new GameAction("right");

	private List<TMXObjectRectangle> collisions;
	private List<TMXObjectRectangle> transitions;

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

		final TMXMap map = new EmbedTMXMapSAXLoader().load("/maps/t2.tmx");

		final ByteTMXMapManager byteTileManager = new ByteTMXMapManager(map, 2f);

		tiledMapRender = byteTileManager.createTiledMapRender();

		layers = tiledMapRender.getLayers();

		final TMXObjectRectangle position = map.getObjectsAsRectangles("Position", 2f).get(0);

		player.setxPos(position.getxPos());
		player.setyPos(position.getyPos());
		player.setWidth(32);
		player.setHeight(32);
		player.setId(0);
		player.setName("Player");
		player.setLayer((byte) 0);

		collisions = map.getObjectsAsRectangles("Collision", 2f);

		transitions = map.getObjectsAsRectangles("Transition", 2f);

	}

	public static boolean intersects(TMXObjectRectangle r1, TMXObjectRectangle r2)
	{
		if (r1 == null || r2 == null)
		{
			return false;
		}

		if (r1.getWidth() <= 0 || r1.getHeight() <= 0 || r2.getWidth() <= 0 || r2.getHeight() <= 0)
		{
			return false;
		}

		return r2.getxPos() + r2.getWidth() > r1.getxPos() && r2.getyPos() + r2.getHeight() > r1.getyPos() && r2
				.getxPos() < r1.getxPos() + r1.getWidth() && r2.getyPos() < r1.getyPos() + r1.getHeight();
	}

	@Override
	public void draw(Graphics2D g2d)
	{
		for (int layer : layers)
		{
			this.tiledMapRender.render(g2d, (int) player.getxPos(), (int) player.getyPos(), PLAYER_X, PLAYER_Y, layer);

			if (player.getLayer() == layer)
			{
				g2d.setColor(Color.red);
				g2d.fillRect(PLAYER_X, PLAYER_Y, Math.round(player.getWidth()), Math.round(player.getHeight()));
			}
		}
	}

	@Override
	public void update(float delta)
	{
		if (up.ispressed())
		{
			player.setyPos(player.getyPos() - 10);

			this.collisions.stream().filter(r -> intersects(player, r)).forEach(r -> player.setyPos(r.getyPos() + r
					.getHeight() + 1));

		} else if (down.ispressed())
		{
			player.setyPos(player.getyPos() + 10);

			this.collisions.stream().filter(r -> intersects(player, r)).forEach(r -> player.setyPos(r.getyPos() - player
					.getHeight() - 1));
		} else if (left.ispressed())
		{
			player.setxPos(player.getxPos() - 10);

			this.collisions.stream().filter(r -> intersects(player, r)).forEach(r -> player.setxPos(r.getxPos() + r
					.getWidth() + 1));
		} else if (right.ispressed())
		{
			player.setxPos(player.getxPos() + 10);

			this.collisions.stream().filter(r -> intersects(player, r)).forEach(r -> player.setxPos(r.getxPos() - player
					.getWidth() - 1));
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
		if (game.isScreenResize())
		{
			PLAYER_X = (int) ((width - player.getWidth()) / 2);
			PLAYER_Y = (int) ((height - player.getHeight()) / 2);
		} else
		{
			final float x = (width + game.getScreenWidth()) / 2;
			final float y = (height + game.getScreenHieght()) / 2;
			PLAYER_X = (int) (x - (width - player.getWidth()) / 2);
			PLAYER_Y = (int) (y - (height - player.getHeight()) / 2);
		}
	}
}