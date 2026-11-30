package br.com.ajf.tiledmap.tiles;

import java.awt.Image;
import java.io.Serializable;

public interface ITile extends Serializable
{
	int getId();
	boolean isSolid();
	Image getImage();
}