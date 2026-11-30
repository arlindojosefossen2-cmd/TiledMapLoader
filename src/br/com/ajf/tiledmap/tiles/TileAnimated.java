package br.com.ajf.tiledmap.tiles;

import java.awt.Image;
import br.com.ajf.tiledmap.utils.TileAnimation;

public final class TileAnimated implements ITile
{
	private static final long serialVersionUID = 698053768402735965L;
	
	private final int id;
	private final boolean solid;
	private final TileAnimation animation;

	public TileAnimated(int id, boolean solid)
	{
		this.id = id;
		this.solid = solid;
		this.animation = new TileAnimation();
	}
	
	public void update(float delta)
	{
		this.animation.update(delta);
	}
	
	public synchronized TileAnimated addFrame(Image image,float duration)
	{
		this.animation.addFrame(image, duration);
		return this;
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
		return animation.getImage();
	}
}