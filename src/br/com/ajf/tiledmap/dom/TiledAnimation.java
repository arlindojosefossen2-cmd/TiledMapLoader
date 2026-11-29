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
		return "TiledAnimation [frames=" + frames + "]\n";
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