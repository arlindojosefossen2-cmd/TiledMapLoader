package br.com.ajf.tilemaploader.tmx.utils;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.Serializable;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

/**
 * The Class TMXImageUtil.
 * 
 * <p>Class used to load images</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXImageUtil implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 3741023886654270672L;

	/**
	 * Instantiates a new TMX image util.
	 */
	public TMXImageUtil()
	{
		
	}

	/**
	 * Load image.
	 *
	 * @param resourceFilePath the resource file path
	 * @return the image
	 */
	public Image loadImage(String resourceFilePath)
	{
		return new ImageIcon(getClass().getResource(resourceFilePath)).getImage();
	}
	
	/**
	 * Load buffered image.
	 *
	 * @param resourceFilePath the resource file path
	 * @return the buffered image
	 */
	public BufferedImage loadBufferedImage(String resourceFilePath)
	{
		try
		{
			return ImageIO.read(getClass().getResourceAsStream(resourceFilePath));
		} 
		catch (IOException e)
		{
			e.printStackTrace();
			return null;
		}
	}
}