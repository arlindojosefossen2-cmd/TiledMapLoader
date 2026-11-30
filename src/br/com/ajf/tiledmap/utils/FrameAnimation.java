package br.com.ajf.tiledmap.utils;

import java.awt.Image;
import java.io.Serializable;

public final class FrameAnimation implements Serializable
{
	private static final long serialVersionUID = -3016565421740431504L;
	
	public final float endTime;
	public final Image image;

	public FrameAnimation(Image image, float endTime)
	{
		this.image = image;
		this.endTime = endTime;
	}	
}