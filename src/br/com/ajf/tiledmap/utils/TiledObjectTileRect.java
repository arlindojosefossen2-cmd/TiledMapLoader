package br.com.ajf.tiledmap.utils;

import java.awt.*;
import java.util.Objects;

/**
 * The Class TiledObjectTileRect.
 * 
 * <p>Class used to draw object by tile image</p>
 *
 * @author Arlindo Jose Fossem . Date: Dec 4, 2026.
 * @version 1.0v.
 * @since 1.5v.
 * {@link TiledRectangle}
 */
public final class TiledObjectTileRect extends TiledRectangle
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 666101873955601096L;

	/** The gid. */
	private int gid;
	
	/**
	 * Instantiates a new tiled object tile rect.
	 */
	public TiledObjectTileRect()
	{
	
	}

	/**
	 * Instantiates a new tiled object tile rect.
	 *
	 * @param id the id
	 * @param xPos the x pos
	 * @param yPos the y pos
	 * @param width the width
	 * @param height the height
	 * @param name the name
	 * @param type the type
	 * @param gid the gid
	 */
	public TiledObjectTileRect(int id, float xPos, float yPos, float width, float height, String name, String type, int gid)
	{
		super(id, xPos, yPos, width, height, name, type);
		this.gid = gid;
	}
	
	/**
	 * Draw.
	 *
	 * @param g2d the g 2 d
	 * @param playerX the player X
	 * @param playerY the player Y
	 */
	public void draw(Graphics2D g2d,int playerX,int playerY)
	{
		g2d.setFont(g2d.getFont().deriveFont(Font.BOLD,16));
		g2d.drawString(String .format("%s(x= %s ,y= %s, width= %s, height= %s,gid= %s)", 
				getName(),  getxPos(), getyPos(),getWidth(),getHeight(),getGid())
				,(int)getxPos()-4+playerX,(int)getyPos()-4+playerY);
		g2d.drawRect((int)getxPos()+playerX,  (int)getyPos()+playerY, (int)getWidth(),(int)getHeight());
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(gid);
		return result;
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TiledObjectTileRect [getGid()=" + getGid() + ", getHeight()=" + getHeight() + ", getWidth()="
				+ getWidth() + ", getId()=" + getId() + ", getxPos()=" + getxPos() + ", getyPos()=" + getyPos()
				+ ", getName()=" + getName() + ", getType()=" + getType() + "]";
	}

	/**
	 * Gets the gid.
	 *
	 * @return the gid
	 */
	public int getGid()
	{
		return gid;
	}

	/**
	 * Sets the gid.
	 *
	 * @param gid the new gid
	 */
	public void setGid(int gid)
	{
		this.gid = gid;
	}
}