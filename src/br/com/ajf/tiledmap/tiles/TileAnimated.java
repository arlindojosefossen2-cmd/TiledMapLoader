package br.com.ajf.tiledmap.tiles;

import java.awt.Image;

import br.com.ajf.tiledmap.utils.TileAnimation;

/**
 * The Class TileAnimated.
 * <p>A simple Animated tile class</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link ITile}
 */
public final class TileAnimated implements ITile
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 698053768402735965L;
	
	/** The id. */
	private final int id;
	
	/** The solid. */
	private final boolean solid;
	
	/** The animation. */
	private final TileAnimation animation;

	/**
	 * Instantiates a new tile animated.
	 *
	 * @param id the id
	 * @param solid the solid
	 */
	public TileAnimated(int id, boolean solid)
	{
		this.id = id;
		this.solid = solid;
		this.animation = new TileAnimation();
	}
	
	/**
	 * Update.
	 *
	 * @param delta the delta
	 */
	public void update(float delta)
	{
		this.animation.update(delta);
	}
	
	/**
	 * Adds the frame.
	 *
	 * @param image the image
	 * @param duration the duration
	 * @return the tile animated
	 */
	public synchronized TileAnimated addFrame(Image image,float duration)
	{
		this.animation.addFrame(image, duration);
		return this;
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
		return animation.getImage();
	}
}