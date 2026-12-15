package br.com.ajf.tilemaploader.tmx.tiles;

import java.awt.image.BufferedImage;
import java.io.Serializable;

/**
 * The Interface ITile.
 * 
 * <p>Basic tile interface</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public interface ITile extends Serializable
{
	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	int getId();
	
	/**
	 * Gets the image.
	 *
	 * @return the image
	 */
	BufferedImage getImage();
}