package br.com.ajf.tiledmap.tiles;

import java.awt.Image;

public final class Tile implements ITile
{
	private static final long serialVersionUID = 7607753071190507871L;
	
	private final int id;
	private final boolean solid;
	private final Image image;

	public Tile(int id, boolean solid, Image image)
	{
		this.id = id;
		this.solid = solid;
		this.image = image;
	}

	@Override
	public int getId()
	{
		return id;
	}

	@Override
	public boolean isSolid()
	{
		return solid;
	}

	@Override
	public Image getImage()
	{
		return image;
	}
}