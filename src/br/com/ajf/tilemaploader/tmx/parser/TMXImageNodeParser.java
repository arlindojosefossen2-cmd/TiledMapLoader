package br.com.ajf.tilemaploader.tmx.parser;

import static br.com.ajf.tilemaploader.tmx.utils.TMXConstants.*;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.Serializable;

import br.com.ajf.tilemaploader.tmx.utils.TMXImageUtil;
import br.com.ajf.tilemaploader.tmx.utils.TMXNode;

/**
 * The Class TMXImageNodeParser.
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXImageNodeParser implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -1665577316872862476L;

	/**
	 * Instantiates a new TMX image node parser.
	 */
	public TMXImageNodeParser()
	{
		
	}

	/**
	 * Parses the to buffered image.
	 *
	 * @param image the image
	 * @return the buffered image
	 */
	public BufferedImage parseToBufferedImage(TMXNode image)
	{
		return new TMXImageUtil().loadBufferedImage(image.getAttribute(SOURCE).replace(REGEX_DOT_DOT, REPLACEMENT));
	}
	
	/**
	 * Parses the to image.
	 *
	 * @param image the image
	 * @return the image
	 */
	public Image parseToImage(TMXNode image)
	{
		return new TMXImageUtil().loadImage(image.getAttribute(SOURCE).replace(REGEX_DOT_DOT, REPLACEMENT));
	}
}