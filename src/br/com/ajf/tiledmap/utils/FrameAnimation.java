package br.com.ajf.tiledmap.utils;

import java.awt.Image;

public final class FrameAnimation
{
	public final float endTime;
	public final Image image;

	public FrameAnimation(Image image, float endTime)
	{
		this.image = image;
		this.endTime = endTime;
	}	
}