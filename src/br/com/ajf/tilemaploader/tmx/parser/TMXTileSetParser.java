package br.com.ajf.tilemaploader.tmx.parser;

import static br.com.ajf.tilemaploader.tmx.utils.TMXConstants.*;

import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import br.com.ajf.tilemaploader.tmx.tiles.ITile;
import br.com.ajf.tilemaploader.tmx.tiles.Tile;
import br.com.ajf.tilemaploader.tmx.tiles.TileAnimated;
import br.com.ajf.tilemaploader.tmx.utils.TMXImageUtil;
import br.com.ajf.tilemaploader.tmx.utils.TMXNode;

/**
 * The Class TMXTileSetParser.
 * 
 * <p>Class used to parse the all elements in the tileset tag</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXTileSetParser implements Serializable
{
	/** The Constant MIN_SCALE_1F. */
	private static final float MIN_SCALE_1F = 1f;

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -1927735951840876350L;

	/** The tiles. */
	private final List<ITile> tiles;
	
	/**
	 * Instantiates a new tiled tile set parser.
	 *
	 * @param tileSet the tile set
	 */
	public TMXTileSetParser(TMXNode tileSet)
	{
		this(tileSet,1F);
	}
	
	/**
	 * Instantiates a new tiled tile set parser.
	 *
	 * @param tileSet the tile set
	 * @param scale the factor to scale tileset image
	 */
	public TMXTileSetParser(TMXNode tileSet,float scale)
	{
		this.tiles = new ArrayList<>();
		final List<BufferedImage> images = new ArrayList<>();
		
		final TMXImageNodeParser tp = new TMXImageNodeParser();
		
		BufferedImage img = tp.parseToBufferedImage(tileSet.getChild(IMAGE).get(0));
		
		if(scale > MIN_SCALE_1F)
		{
			img = TMXImageUtil.scaleBufferedImage(img, scale);
		}
	
		final int imgw =  img.getWidth();
		final int imgh =  img.getHeight();
		
		final int tw = (int) (Integer.parseInt(tileSet.getAttribute(TILE_WIDTH))*scale);
		final int th = (int) (Integer.parseInt(tileSet.getAttribute(TILE_HEIGHT))*scale);
		final int tc = Integer.parseInt(tileSet.getAttribute(TILE_COUNT));
		
		if(imgw > tw || imgh > th && tc > 1)
		{
			final BufferedImage[] imgs = TMXImageUtil.cropBufferedImage(img, imgh/th, imgw/tw);
			for (int i = 0; i < tc;i++)
			{
				images.add(imgs[i]);
			}
		}
		else
		{
			images.add(img);
		}
		
		final List<TMXNode> tiledTiles = tileSet.getChild(TILE);
	
		for (int i = 0; i < images.size(); i++)
		{
			ITile t = new Tile(i, images.get(i));
				
			for (TMXNode tile : tiledTiles)
			{
				final int id = Integer.parseInt(tile.getAttribute(OBJECT_ID));
					
				if(id == i)
				{
					final List<TMXNode> animation = tile.getChild(ANIMATION);
						
					if(animation != null && !animation.isEmpty())
					{
						final TMXNode children = animation.get(0);		
							
						if(children != null)
						{
							final List<TMXNode> frames = children.getChild(FRAME);	
							final TileAnimated ta = new TileAnimated(id);
							
							frames.forEach(frame -> 
							{
								final int tId = Integer.parseInt(frame.getAttribute(TILE_ID));
								final float duration = Float.parseFloat(frame.getAttribute(DURATION));
								ta.addFrame(images.get(tId), duration);
							});
								
							t = ta;
						}
					}
				}
			}
			
			this.tiles.add(t);
		}
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TMXTileSetParser [tiles=" + tiles + "]\n";
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(tiles);
	}

	/**
	 * Gets the tiles.
	 *
	 * @return the tiles
	 */
	public List<ITile> getTiles()
	{
		return tiles;
	}
}