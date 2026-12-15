package br.com.ajf.tilemaploader.tmx.tiles;

import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * The Class Tile.
 * 
 * <p>Simple Tile class.Basic Implementation of the ITile interface</p>
 *
 * @author Arlindo Jose Fossem . Date: Dec 13, 2026.
 * @version 1.0v.
 * @since 1.5v.
 * {@link ITile}
 */
public final class Tile implements ITile
{
	
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 8256756956616353756L;

	/** The id. */
	private final int id;
	
	/** The image. */
	private final BufferedImage image;
	
	/**
	 * Instantiates a new tile.
	 *
	 * @param id the id
	 * @param image the image
	 */
	public Tile(int id, BufferedImage image)
	{
		this.id = id;
		this.image = image;
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(Integer.valueOf(id), image);
	}
	
	/**
	 * Equals.
	 *
	 * @param obj the obj
	 * @return true, if successful
	 */
	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
		{
			return true;
		}
		if (obj == null)
		{
			return false;
		}
		if (getClass() != obj.getClass())
		{
			return false;
		}
		 
		final Tile other = (Tile) obj;
		return id == other.id && Objects.equals(image, other.image);
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "Tile [id=" + id + ", image=" + image + "]\n";
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	@Override
	public int getId()
	{
		return this.id;
	}

	/**
	 * Gets the image.
	 *
	 * @return the image
	 */
	@Override
	public BufferedImage getImage()
	{
		return this.image;
	}
}