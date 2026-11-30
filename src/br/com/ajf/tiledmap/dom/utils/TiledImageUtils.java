package br.com.ajf.tiledmap.dom.utils;

import java.awt.Image;

import javax.swing.ImageIcon;

public final class TiledImageUtils
{
	private TiledImageUtils()
	{
		
	}

	public static Image loadImage(String attributeByName)
	{
		return new ImageIcon(TiledImageUtils.class.getResource(attributeByName)).getImage();
	}
}