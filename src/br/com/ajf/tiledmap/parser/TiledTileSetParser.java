package br.com.ajf.tiledmap.parser;

import java.awt.Image;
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

/**
 * The Class TiledTileSetParser.
 * <p>Class used to parse the all elements in the tileset tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledTileSetParser implements Serializable
{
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
		final List<Image> images = new ArrayList<>();
		
		final TiledImageParser tp = new TiledImageParser(tileSet);
		
		final int imgw = tp.getWidth();
		final int imgh = tp.getHeight();
		final Image img = tp.getImage();
		
		final int tw = Integer.parseInt(tileSet.getAttribute("tilewidth"));
		final int th = Integer.parseInt(tileSet.getAttribute("tileheight"));
		
		if(imgw > tw || imgh > th)
		{
			final Image[] imgs = TiledImageUtils.cropImage(img, imgh/th, imgw/tw);
			for (Image img1 : imgs)
			{
				images.add(img1);
			}
		}
		else
		{
			images.add(img);
		}
		
		final List<TiledTile> tiledTiles = tileSet.getTiles();
		
		tiledTiles.forEach(t -> 
		{
			final int id = Integer.parseInt(t.getAttribute("id"));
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