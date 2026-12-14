package br.com.ajf.tiledmap.parser;

import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import br.com.ajf.tiledmap.dom.TiledFrame;
import br.com.ajf.tiledmap.dom.TiledTile;
import br.com.ajf.tiledmap.dom.TiledTileSet;
import br.com.ajf.tiledmap.tiles.ITile;
import br.com.ajf.tiledmap.tiles.Tile;
import br.com.ajf.tiledmap.tiles.TileAnimated;
import br.com.ajf.tiledmap.utils.TiledImageUtils;

import static br.com.ajf.tiledmap.utils.TiledMapConstants.TILE_WIDTH;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.TILE_HEIGHT;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.TILE_COUNT;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.TILE_ID;

/**
 * The Class TiledTileSetParser.
 * 
 * <p>Class used to parse the all elements in the tileset tag</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledTileSetParser implements Serializable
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
	public TiledTileSetParser(TiledTileSet tileSet)
	{
		this.tiles = new ArrayList<>();
		final List<BufferedImage> images = new ArrayList<>();
		
		final TiledImageParser tp = new TiledImageParser(tileSet);
		
		final int imgw = tp.getWidth();
		final int imgh = tp.getHeight();
		final BufferedImage img = tp.getImage();
		
		final int tw = Integer.parseInt(tileSet.getAttribute(TILE_WIDTH));
		final int th = Integer.parseInt(tileSet.getAttribute(TILE_HEIGHT));
		final int tc = Integer.parseInt(tileSet.getAttribute(TILE_COUNT));
		
		if(imgw > tw || imgh > th && tc > 1)
		{
			final BufferedImage[] imgs = TiledImageUtils.cropBufferedImage(img, imgh/th, imgw/tw);
			for (int i = 0; i < tc;i++)
			{
				images.add(imgs[i]);
			}
		}
		else
		{
			images.add(img);
		}
		
		final List<TiledTile> tiledTiles = tileSet.getTiles();
		
		if(tiledTiles.size() == tc)
		{
			tiledTiles.forEach(t -> 
			{
				final int id = Integer.parseInt(t.getAttribute(TILE_ID));
				final boolean solid = false;
			
				if(t.getAnimation() != null)
				{
					final List<TiledFrame> frames = t.getAnimation().getFrames();	
					final TileAnimated ta = new TileAnimated(id, solid);
					
					frames.forEach(frame -> 
					{
						final int tId = Integer.parseInt(frame.getTileid());
						final float duration = Float.parseFloat(frame.getDuration());
						ta.addFrame(images.get(tId), duration);
					});
					
					this.tiles.add(ta);
				}
				else
				{
					final Tile tile = new Tile(id, solid, images.get(id));
					this.tiles.add(tile);
				}
			});
		}
//		info: need add a else case.If the tile not has tag.
	}
	
	/**
	 * Instantiates a new tiled tile set parser.
	 *
	 * @param tileSet the tile set
	 * @param scale the factor to scale tileset image
	 */
	public TiledTileSetParser(TiledTileSet tileSet,float scale)
	{
		this.tiles = new ArrayList<>();
		final List<BufferedImage> images = new ArrayList<>();
		
		final TiledImageParser tp = new TiledImageParser(tileSet);
		
		BufferedImage img = tp.getImage();
		
		if(scale > MIN_SCALE_1F)
		{
			img = TiledImageUtils.scaleBufferedImage(img, scale);
		}
	
		final int imgw =  img.getWidth(null);
		final int imgh =  img.getHeight(null);
		
		final int tw = (int) (Integer.parseInt(tileSet.getAttribute(TILE_WIDTH))*scale);
		final int th = (int) (Integer.parseInt(tileSet.getAttribute(TILE_HEIGHT))*scale);
		final int tc = Integer.parseInt(tileSet.getAttribute(TILE_COUNT));
		
		if(imgw > tw || imgh > th && tc > 1)
		{
			final BufferedImage[] imgs = TiledImageUtils.cropBufferedImage(img, imgh/th, imgw/tw);
			for (int i = 0; i < tc;i++)
			{
				images.add(imgs[i]);
			}
		}
		else
		{
			images.add(img);
		}
		
		final List<TiledTile> tiledTiles = tileSet.getTiles();
		
		if(tiledTiles.size() == tc)
		{
			tiledTiles.forEach(t -> 
			{
				final int id = Integer.parseInt(t.getAttribute(TILE_ID));
				final boolean solid = false;
			
				if(t.getAnimation() != null)
				{
					final List<TiledFrame> frames = t.getAnimation().getFrames();	
					final TileAnimated ta = new TileAnimated(id, solid);
					
					frames.forEach(frame -> 
					{
						final int tId = Integer.parseInt(frame.getTileid());
						final float duration = Float.parseFloat(frame.getDuration());
						ta.addFrame(images.get(tId), duration);
					});
					
					this.tiles.add(ta);
				}
				else
				{
					final Tile tile = new Tile(id, solid, images.get(id));
					this.tiles.add(tile);
				}
			});
		}
//		info: need add a else case.If the tile not has tag.
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TiledTileSetParser [tiles=" + tiles + "]\n";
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