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

public final class TiledTileParser implements Serializable
{
	private static final long serialVersionUID = -1927735951840876350L;
	
	private final List<ITile> tiles;
	private final List<Image> images;
	
	public TiledTileParser(TiledTileSet tileSet)
	{
		this.tiles = new ArrayList<>();
		this.images = new ArrayList<>();
		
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
				this.images.add(img1);
			}
		}
		else
		{
			this.images.add(img);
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
					final float duration = Float.parseFloat(frame.getDuration());
					ta.addFrame(this.images.get(id), duration);
				});
				
				this.tiles.add(ta);
			}
			else
			{
				final Tile tile = new Tile(id, solid, this.images.get(id));
				this.tiles.add(tile);
			}
		});
	}

	@Override
	public String toString()
	{
		return "TiledTileParser [tiles=" + tiles + ",\nimages=" + images + "]\n";
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(images, tiles);
	}

	public List<ITile> getTiles()
	{
		return tiles;
	}

	public List<Image> getImages()
	{
		return images;
	}
}