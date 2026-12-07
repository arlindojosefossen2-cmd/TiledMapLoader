package br.com.ajf.tiledmap.parser;

import java.awt.image.*;
import java.io.Serializable;
import java.util.Objects;

import br.com.ajf.tiledmap.dom.TiledImage;
import br.com.ajf.tiledmap.dom.TiledImageLayer;
import br.com.ajf.tiledmap.dom.TiledTileSet;
import br.com.ajf.tiledmap.utils.TiledImageUtils;

import static br.com.ajf.tiledmap.utils.TiledMapConstants.SOURCE;

/**
 * The Class TiledImageParser.
 *
 * <p>Class used to parse the all elements in the image tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledImageParser implements Serializable
{
	
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 2641669239959698761L;
	
	/** The image. */
	private final BufferedImage image;

	/**
	 * Instantiates a new tiled image parser.
	 *
	 * @param image the image
	 */
	public TiledImageParser(TiledImage image)
	{
		this.image = TiledImageUtils.loadBufferedImage(image.getAttributeByName(SOURCE).replace("..", ""));
	}
	
	/**
	 * Instantiates a new tiled image parser.
	 *
	 * @param tileset the tileset
	 */
	public TiledImageParser(TiledTileSet tileset)
	{
		this(tileset.getImage());
	}
	
	/**
	 * Instantiates a new tiled image parser.
	 *
	 * @param imageLayer the image layer
	 */
	public TiledImageParser(TiledImageLayer imageLayer)
	{
		this(imageLayer.getImage());
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TiledImageParser [image=" + image + "]\n";
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(image);
	}

	/**
	 * Gets the image.
	 *
	 * @return the image
	 */
	public BufferedImage getImage()
	{
		return image;
	}
	
	/**
	 * Gets the width.
	 *
	 * @return the width
	 */
	public int getWidth()
	{
		return this.image.getWidth(null);
	}
	
	/**
	 * Gets the height.
	 *
	 * @return the height
	 */
	public int getHeight()
	{
		return this.image.getHeight(null);
	}
}