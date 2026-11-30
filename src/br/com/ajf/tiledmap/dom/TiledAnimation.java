package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class TiledAnimation implements Serializable
{
	private static final long serialVersionUID = -386904265110719411L;
	
	private final List<TiledFrame> frames = new ArrayList<>();
	
	public TiledAnimation()
	{
		
	}
	
	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<animation>\n");
		
		frames.forEach(frame -> sb.append(frame.toString()));
		
		sb.append("</animation>\n");

		return sb.toString();
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(frames);
	}
	
	public void removeFrame(int frameIndex)
	{
		this.frames.remove(frameIndex);
	}
	
	public void removeFrame(TiledFrame frame)
	{
		this.frames.remove(frame);
	}

	public void addFrame(TiledFrame frame)
	{
		this.frames.add(frame);
	}

	public List<TiledFrame> getFrames()
	{
		return frames;
	}
}