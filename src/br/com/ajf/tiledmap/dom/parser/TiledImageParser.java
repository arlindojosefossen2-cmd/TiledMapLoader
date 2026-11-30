package br.com.ajf.tiledmap.dom.parser;

import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.Objects;

import br.com.ajf.tiledmap.dom.TiledImage;
import br.com.ajf.tiledmap.dom.TiledImageLayer;
import br.com.ajf.tiledmap.dom.TiledTileSet;
import br.com.ajf.tiledmap.dom.utils.TiledImageUtils;

public final class TiledImageParser implements Serializable
{
	private static final long serialVersionUID = 2641669239959698761L;
	private final BufferedImage image;

	public TiledImageParser(TiledImage image)
	{
		this.image = TiledImageUtils.loadImage(image.getAttributeByName("source").replace("..", ""));
	}
	
	public TiledImageParser(TiledTileSet tileset)
	{
		this(tileset.getImage());
	}
	
	public TiledImageParser(TiledImageLayer imageLayer)
	{
		this(imageLayer.getImage());
	}

	@Override
	public String toString()
	{
		return "TiledImageParser [image=" + image + "]\n";
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(image);
	}

	public BufferedImage getImage()
	{
		return image;
	}
	
	public int getWidth()
	{
		return this.image.getWidth(null);
	}
	
	public int getHeight()
	{
		return this.image.getHeight(null);
	}
}