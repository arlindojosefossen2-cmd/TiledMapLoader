package br.com.ajf.tiledmap.tiles;

import java.awt.Image;

/**
 * The Class Tile.
 * <p>A basic tile class</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link ITile}
 */
public final class Tile implements ITile
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 7607753071190507871L;
	
	/** The id. */
	private final int id;
	
	/** The solid. */
	private final boolean solid;
	
	/** The image. */
	private final Image image;

	/**
	 * Instantiates a new tile.
	 *
	 * @param id the id
	 * @param solid the solid
	 * @param image the image
	 */
	public Tile(int id, boolean solid, Image image)
	{
		this.id = id;
		this.solid = solid;
		this.image = image;
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	@Override
	public int getId()
	{
		return id;
	}

	/**
	 * Checks if is solid.
	 *
	 * @return true, if is solid
	 */
	@Override
	public boolean isSolid()
	{
		return solid;
	}

	/**
	 * Gets the image.
	 *
	 * @return the image
	 */
	@Override
	public Image getImage()
	{
		return image;
	}
}