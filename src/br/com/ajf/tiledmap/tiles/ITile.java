package br.com.ajf.tiledmap.tiles;

import java.awt.Image;

public interface ITile
{
	int getId();
	boolean isSolid();
	Image getImage();
}