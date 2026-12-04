package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The Class TiledAnimation.
 * <p>Used to Create a new TiledAnimation from tmx file.
 * <br>Have a list of all frames.</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledAnimation implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -386904265110719411L;
	
	/** The frames. */
	private final List<TiledFrame> frames = new ArrayList<>();
	
	/**
	 * Instantiates a new tiled animation.
	 */
	public TiledAnimation()
	{
		
	}
	
	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<animation>\n");
		
		frames.forEach(frame -> sb.append("\t").append(frame.toString()));
		
		sb.append("</animation>\n");

		return sb.toString();
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(frames);
	}
	
	/**
	 * Removes the frame.
	 *
	 * @param frameIndex the frame index
	 */
	public void removeFrame(int frameIndex)
	{
		this.frames.remove(frameIndex);
	}
	
	/**
	 * Removes the frame.
	 *
	 * @param frame the frame
	 */
	public void removeFrame(TiledFrame frame)
	{
		this.frames.remove(frame);
	}

	/**
	 * Adds the frame.
	 *
	 * @param frame the frame
	 */
	public void addFrame(TiledFrame frame)
	{
		this.frames.add(frame);
	}

	/**
	 * Gets the frames.
	 *
	 * @return the frames
	 */
	public List<TiledFrame> getFrames()
	{
		return frames;
	}
}