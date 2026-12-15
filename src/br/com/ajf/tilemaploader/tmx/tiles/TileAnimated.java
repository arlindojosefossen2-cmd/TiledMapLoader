package br.com.ajf.tilemaploader.tmx.tiles;

import java.awt.image.BufferedImage;
import java.util.Objects;

/**
 * The Class TileAnimated.
 * 
 * <p>A simple Animated tile class</p>
 * 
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
	
	/** The animation. */
	private final TileAnimation animation;

	/**
	 * Instantiates a new tile animated.
	 *
	 * @param id the id
	 */
	public TileAnimated(int id)
	{
		this.id = id;
		this.animation = new TileAnimation();
	}
	
	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(animation, Integer.valueOf(id));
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
		final TileAnimated other = (TileAnimated) obj;
		return Objects.equals(animation, other.animation) && id == other.id;
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TileAnimated [id=" + id + ", animation=" + animation + "]\n";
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
	public synchronized TileAnimated addFrame(BufferedImage image,float duration)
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
	 * Gets the image.
	 *
	 * @return the image
	 */
	@Override
	public BufferedImage getImage()
	{
		return animation.getImage();
	}
}