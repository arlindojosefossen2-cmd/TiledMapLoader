package br.com.ajf.tiledmap.utils;

import java.awt.Image;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public final class TileAnimation implements Serializable
{
	private static final long serialVersionUID = 2974673734510716226L;

	private final List<FrameAnimation> frames = new ArrayList<>();
	
	private int currentFrameIndex;
	
	private float animeTime;
	
	private float totalDuration;
	
	public TileAnimation()
	{
		totalDuration = 0;
		animeTime = 0;
		currentFrameIndex = 0;
	}
	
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

	private FrameAnimation getFrame(int index)
	{
		return frames.get(index);
	}
	
	public synchronized Image getImage()
	{
		return (frames.size() == 0) ? null : getFrame(currentFrameIndex).image;
	}

	public synchronized void addFrame(Image image,float duration)
	{
		totalDuration += duration;
		frames.add(new FrameAnimation(image,totalDuration));
	}

	public int getWidth()
	{
		return getFrame(currentFrameIndex).image.getWidth(null);
	}

	public int getHeight()
	{
		return getFrame(currentFrameIndex).image.getHeight(null);
	}
}