package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.Objects;

/**
 * The Class TiledFrame.
 * <p>This class contains all frames data loaded from the tmx file</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledFrame implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -386904265110719411L;
	
	/** The tileid. */
	private String tileid;
	
	/** The duration. */
	private String duration;
	
	/**
	 * Instantiates a new tiled frame.
	 */
	public TiledFrame()
	{
		
	}

	/**
	 * Instantiates a new tiled frame.
	 *
	 * @param tileid the tileid
	 * @param duration the duration
	 */
	public TiledFrame(String tileid, String duration)
	{
		
		this.setTileid(tileid);
		this.setDuration(duration);
	}
	
	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "<frame tileid=" + tileid + ", duration=" + duration + " />\n";
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(duration, tileid);
	}

	/**
	 * Gets the tileid.
	 *
	 * @return the tileid
	 */
	public String getTileid()
	{
		return tileid;
	}

	/**
	 * Sets the tileid.
	 *
	 * @param tileid the new tileid
	 */
	public void setTileid(String tileid)
	{
		this.tileid = tileid;
	}

	/**
	 * Gets the duration.
	 *
	 * @return the duration
	 */
	public String getDuration()
	{
		return duration;
	}

	/**
	 * Sets the duration.
	 *
	 * @param duration the new duration
	 */
	public void setDuration(String duration)
	{
		this.duration = duration;
	}
}