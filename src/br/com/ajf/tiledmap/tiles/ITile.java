package br.com.ajf.tiledmap.tiles;

import java.awt.Image;
import java.io.Serializable;

/**
 * The Interface ITile.
 * <p>Simple Interface for all Tile classes</p>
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
	 * Checks if is solid.
	 *
	 * @return true, if is solid
	 */
	boolean isSolid();
	
	/**
	 * Gets the image.
	 *
	 * @return the image
	 */
	Image getImage();
}