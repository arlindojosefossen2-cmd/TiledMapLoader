package br.com.ajf.tilemaploader.tmx.utils;

import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.Objects;

/**
 * The Class FrameAnimation.
 * 
 * <p>Class container used for the TileAnimation</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class FrameAnimation implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -3016565421740431504L;
	
	/** The end time. */
	public final float endTime;
	
	/** The image. */
	public final BufferedImage image;

	/**
	 * Instantiates a new frame animation.
	 *
	 * @param image the image
	 * @param endTime the end time
	 */
	public FrameAnimation(BufferedImage image, float endTime)
	{
		this.image = image;
		this.endTime = endTime;
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(Float.valueOf(endTime), image);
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
		final FrameAnimation other = (FrameAnimation) obj;
		return Float.floatToIntBits(endTime) == Float.floatToIntBits(other.endTime) && Objects.equals(image,
				other.image);
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "FrameAnimation [endTime=" + endTime + ", image=" + image + "]\n";
	}
}