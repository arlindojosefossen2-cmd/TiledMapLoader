package br.com.ajf.tiledmap.tiles;

import java.awt.Graphics2D;
import java.io.Serializable;
import java.util.List;

import br.com.ajf.tiledmap.parser.TiledImageLayerParser;
import br.com.ajf.tiledmap.utils.TiledObjectTileRect;

/**
 * The Class ByteTiledMapRender.
 * 
 * <p>This class draw the TiledMap using the TiledMapMenager</p>
 * @author Arlindo Jose Fossem . Date: Dec 3, 2026.
 * @version 1.0v.
 * @since 1.5v.
 * {@link Serializable}
 */
public final class ShortTiledMapRender implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 3761908155930093918L;

	/** The tiles. */
	private final List<ITile> tiles;
	
	/** The datas. */
	private final List<short[][]> datas;
	
	/** The image layers. */
	private final List<TiledImageLayerParser> imageLayers;
	
	/** The tile size width. */
	private final int tileWidth;
	
	/** The tile size height. */
	private final int tileHeight;

	/**
	 * Instantiates a new byte tiled map render.
	 *
	 * @param tileManager the tile manager
	 */
	ShortTiledMapRender(ShortTileManager tileManager)
	{
		this(tileManager.getTiles(), tileManager.getDatas(), tileManager.getImageLayers());
	}

	/**
	 * Instantiates a new byte tiled map render.
	 *
	 * @param tiles the tiles
	 * @param datas the datas
	 * @param imageLayers the image layers
	 */
	ShortTiledMapRender(List<ITile> tiles, List<short[][]> datas, List<TiledImageLayerParser> imageLayers)
	{
		this.tiles = tiles;
		this.datas = datas;
		this.imageLayers = imageLayers;
		this.tileWidth = this.tiles.get(0).getImage().getWidth(null);
		this.tileHeight = this.tiles.get(0).getImage().getHeight(null);
	}

	/**
	 * Update.
	 *
	 * @param delta the delta
	 */
	public void update(float delta)
	{
		this.imageLayers.forEach(tip ->
		{
			tip.setOffsetx(tip.getOffsetx()+tip.getParallaxx()*delta);
			tip.setOffsety(tip.getOffsety()+tip.getParallaxy()*delta);
		});
		
		this.tiles.stream().filter(tile -> tile instanceof TileAnimated).forEach(tile -> ((TileAnimated) tile).update(
				delta));
	}
	
	/**
	 * Render image layer.
	 *
	 * @param g2d the g 2 d
	 * @param playerX the player X
	 * @param playerY the player Y
	 */
	public void renderImageLayer(Graphics2D g2d,int playerX,int playerY)
	{
		this.imageLayers.forEach(tilp -> 
		{
			for (int r = 0; r < tilp.getRepeatx(); r++)
			{
				for (int c = 0; c < tilp.getRepeaty(); c++)
				{
					g2d.drawImage(tilp.getImage().getImage(),
							(int)tilp.getOffsetx()+tilp.getImage().getWidth()*c+playerX,
							(int)tilp.getOffsety()+tilp.getImage().getHeight()*r+playerY, null);
				}
			}
		});
	}
	
	/**
	 * Render object from tile list.
	 *
	 * @param g2d the g 2 d
	 * @param totr the totr
	 * @param playerX the player X
	 * @param playerY the player Y
	 */
	public void renderObjectFromTileList(Graphics2D g2d,TiledObjectTileRect totr,int playerX,int playerY)
	{
		final int index = totr.getGid()-1;
		
		if(index < 0 || index >= this.tiles.size())
		{
			return;
		}
		
		g2d.drawImage(this.tiles.get(index).getImage(),(int)totr.getxPos()+playerX,
				(int)totr.getyPos() +playerY, null);
	}

	/**
	 * Render.
	 *
	 * @param g2d the g 2 d
	 * @param playerOffsetX the player offset X
	 * @param playerOffsetY the player offset Y
	 * @param playerScreenX the player screen X
	 * @param playerScreenY the player screen Y
	 */
	public void render(Graphics2D g2d, int playerOffsetX, int playerOffsetY, int playerScreenX, int playerScreenY)
	{
		for (short[][] data : this.datas)
		{
			for (int row = 0; row < data.length; row++)
			{
				for (int col = 0; col < data[row].length; col++)
				{
					final int tileIndex = data[row][col] - 1;

					if (tileIndex == -1)
					{
						continue;
					}

					final int worldX = (col * tileWidth);
					final int worldY = (row * tileHeight);

					final int screenX = (worldX - playerOffsetX + playerScreenX);
					final int screenY = (worldY - playerOffsetY + playerScreenY);

					if (isPlayerOnScreen(worldX, worldY, playerOffsetX, playerOffsetY, playerScreenX, playerScreenY))
					{
						g2d.drawImage(this.tiles.get(tileIndex).getImage(), screenX, screenY, null);
					}
				}
			}
		}
	}

	/**
	 * Render.
	 *
	 * @param g2d the g 2 d
	 * @param playerOffsetX the player offset X
	 * @param playerOffsetY the player offset Y
	 * @param playerScreenX the player screen X
	 * @param playerScreenY the player screen Y
	 * @param layerIndexArray the layer index array
	 */
	public void render(Graphics2D g2d, int playerOffsetX, int playerOffsetY, int playerScreenX, int playerScreenY,int[] layerIndexArray)
	{
		for (int layerIndex = 0; layerIndex < layerIndexArray.length; layerIndex++)
		{
			if (layerIndex == layerIndexArray[layerIndex])
			{
				render(g2d, playerOffsetX, playerOffsetY, playerScreenX, playerScreenY, layerIndex);
			}
		}
	}

	/**
	 * Render.
	 *
	 * @param g2d the g 2 d
	 * @param playerOffsetX the player offset X
	 * @param playerOffsetY the player offset Y
	 * @param playerScreenX the player screen X
	 * @param playerScreenY the player screen Y
	 * @param layerIndex the layer index
	 */
	public void render(Graphics2D g2d, int playerOffsetX, int playerOffsetY, int playerScreenX, int playerScreenY,int layerIndex)
	{
		final short[][] data = datas.get(layerIndex);

		for (int row = 0; row < data.length; row++)
		{
			for (int col = 0; col < data[row].length; col++)
			{
				final int tileIndex = data[row][col] - 1;

				if (tileIndex == -1)
				{
					continue;
				}

				final int worldX = (col * tileWidth);
				final int worldY = (row * tileHeight);

				final int screenX = (worldX - playerOffsetX + playerScreenX);
				final int screenY = (worldY - playerOffsetY + playerScreenY);

				if (isPlayerOnScreen(worldX, worldY, playerOffsetX, playerOffsetY, playerScreenX, playerScreenY))
				{
					g2d.drawImage(this.tiles.get(tileIndex).getImage(), screenX, screenY, null);
				}
			}
		}
	}

	/**
	 * Checks if is player on screen.
	 *
	 * @param worldX the world X
	 * @param worldY the world Y
	 * @param playerOffsetX the player offset X
	 * @param playerOffsetY the player offset Y
	 * @param playerScreenX the player screen X
	 * @param playerScreenY the player screen Y
	 * @return true, if is player on screen
	 */
	private boolean isPlayerOnScreen(int worldX, int worldY, int playerOffsetX, int playerOffsetY, int playerScreenX,
			int playerScreenY)
	{
		return (worldX + 5*tileWidth > playerOffsetX - playerScreenX && 
				worldX - 5*tileWidth < playerOffsetX + playerScreenX &&
				worldY + 5*tileHeight > playerOffsetY - playerScreenY &&
				worldY - 5*tileHeight < playerOffsetY + playerScreenY);
	}
	
	/**
	 * Gets the layers.
	 *
	 * @return the layers
	 */
	public int[] getLayers()
	{
		final int[] layers = new int[this.datas.size()];
		
		for (int i = 0; i < layers.length; i++)
		{
			layers[i] = i;
		}
		
		return layers;
	}
}