package br.com.ajf.tilemaploader.tmx.tiles;

import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import br.com.ajf.tilemaploader.tmx.utils.FrameAnimation;

/**
 * The Class TileAnimation.
 * 
 * <p>Class that create a real animation for the TileAnimated.
 * <br>Contains a list of all frames</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TileAnimation implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 2974673734510716226L;

	/** The frames. */
	private final List<FrameAnimation> frames = new ArrayList<>();
	
	/** The current frame index. */
	private int currentFrameIndex;
	
	/** The anime time. */
	private float animeTime;
	
	/** The total duration. */
	private float totalDuration;
	
	/**
	 * Instantiates a new tile animation.
	 */
	public TileAnimation()
	{
		totalDuration = 0;
		animeTime = 0;
		currentFrameIndex = 0;
	}
	
	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(Float.valueOf(animeTime), Integer.valueOf(currentFrameIndex), frames, Float.valueOf(
				totalDuration));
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
		final TileAnimation other = (TileAnimation) obj;
		return Float.floatToIntBits(animeTime) == Float.floatToIntBits(other.animeTime)
				&& currentFrameIndex == other.currentFrameIndex && Objects.equals(frames, other.frames) && Float
						.floatToIntBits(totalDuration) == Float.floatToIntBits(other.totalDuration);
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TileAnimation [frames=" + frames + ", currentFrameIndex=" + currentFrameIndex + ", animeTime="
				+ animeTime + ", totalDuration=" + totalDuration + "]\n";
	}

	/**
	 * Update.
	 *
	 * @param delta the delta
	 */
	public synchronized void update(float delta)
	{
		if (frames.size() <= 1)
		{
			return;
		}
		
		animeTime += delta;
		if(animeTime >= totalDuration)
		{
			animeTime = animeTime % totalDuration;
			currentFrameIndex = 0;
		}
		while(animeTime > getFrame(currentFrameIndex).endTime)
		{
			currentFrameIndex++;
		}
	}

	/**
	 * Gets the frame.
	 *
	 * @param index the index
	 * @return the frame
	 */
	private FrameAnimation getFrame(int index)
	{
		return frames.get(index);
	}
	
	/**
	 * Gets the image.
	 *
	 * @return the image
	 */
	public synchronized BufferedImage getImage()
	{
		return (frames.isEmpty()) ? null : getFrame(currentFrameIndex).image;
	}

	/**
	 * Adds the frame.
	 *
	 * @param image the image
	 * @param duration the duration
	 */
	public synchronized void addFrame(BufferedImage image,float duration)
	{
		totalDuration += duration;
		frames.add(new FrameAnimation(image,totalDuration));
	}

	/**
	 * Gets the width.
	 *
	 * @return the width
	 */
	public int getWidth()
	{
		return getFrame(currentFrameIndex).image.getWidth();
	}

	/**
	 * Gets the height.
	 *
	 * @return the height
	 */
	public int getHeight()
	{
		return getFrame(currentFrameIndex).image.getHeight();
	}
}