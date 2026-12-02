package br.com.ajf.tiledmap.utils;

import java.awt.Image;
import java.io.Serializable;

// TODO: Auto-generated Javadoc
/**
 * The Class FrameAnimation.
 * <p>Class container used for the TileAnimation</p>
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
	public final Image image;

	/**
	 * Instantiates a new frame animation.
	 *
	 * @param image the image
	 * @param endTime the end time
	 */
	public FrameAnimation(Image image, float endTime)
	{
		this.image = image;
		this.endTime = endTime;
	}
}