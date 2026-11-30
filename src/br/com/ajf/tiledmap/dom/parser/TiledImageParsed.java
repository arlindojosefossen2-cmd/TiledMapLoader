package br.com.ajf.tiledmap.dom.parser;

import java.awt.Image;
import java.io.Serializable;
import java.util.Objects;

import br.com.ajf.tiledmap.dom.TiledImage;
import br.com.ajf.tiledmap.dom.TiledImageLayer;
import br.com.ajf.tiledmap.dom.TiledTileSet;
import br.com.ajf.tiledmap.dom.utils.TiledImageUtils;

public final class TiledImageParsed implements Serializable
{
	private static final long serialVersionUID = 2641669239959698761L;
	private final Image image;

	public TiledImageParsed(TiledImage image)
	{
		this.image = TiledImageUtils.loadImage(image.getAttributeByName("source").replace("..", ""));
	}
	
	public TiledImageParsed(TiledTileSet tileset)
	{
		this(tileset.getImage());
	}
	
	public TiledImageParsed(TiledImageLayer imageLayer)
	{
		this(imageLayer.getImage());
	}

	@Override
	public String toString()
	{
		return "TiledImageParsed [image=" + image + "]\n";
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(image);
	}

	public Image getImage()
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