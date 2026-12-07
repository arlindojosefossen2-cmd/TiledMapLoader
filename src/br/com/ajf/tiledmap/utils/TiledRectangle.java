package br.com.ajf.tiledmap.utils;

import java.awt.*;
import java.util.Objects;

/**
 * The Class TiledRectangle.
 *
 * @author Arlindo Jose Fossem . Date: Dec 3, 2026.
 * @version 1.0v.
 * @since 1.5v.
 * {@link TiledPoint}
 */
public class TiledRectangle extends TiledPoint
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -1673928384519794661L;
	
	/** The width. */
	private float width;
	
	/** The height. */
	private float height;
	
	/**
	 * Instantiates a new tiled rectangle.
	 */
	public TiledRectangle()
	{
		
	}

	/**
	 * Instantiates a new tiled rectangle.
	 *
	 * @param id the id
	 * @param xPos the x pos
	 * @param yPos the y pos
	 * @param width the width
	 * @param height the height
	 * @param name the name
	 * @param type the type
	 */
	public TiledRectangle(int id, float xPos, float yPos,float width,float height, String name, String type)
	{
		super(id, xPos, yPos, name, type);
		this.width = width;
		this.height = height;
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
		g2d.drawString(String .format("%s(x= %s ,y= %s, width= %s, height= %s)", 
				getName(),  getxPos(), getyPos(),getWidth(),getHeight())
				,(int)getxPos()-4+playerX,(int)getyPos()-4+playerY);
		g2d.drawRect((int)getxPos()+playerX,  (int)getyPos()+playerY, (int)getWidth(),(int)getHeight());
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TiledRectangle [width=" + width + ", height=" + height + ", getHeight()=" + getHeight()
				+ ", getWidth()=" + getWidth() + ", getId()=" + getId() + ", getxPos()=" + getxPos() + ", getyPos()="
				+ getyPos() + ", getName()=" + getName() + ", getType()=" + getType() + "]";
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
		result = prime * result + Objects.hash(height, width);
		return result;
	}

	/**
	 * Gets the height.
	 *
	 * @return the height
	 */
	public float getHeight()
	{
		return height;
	}

	/**
	 * Sets the height.
	 *
	 * @param height the new height
	 */
	public void setHeight(float height)
	{
		this.height = height;
	}

	/**
	 * Gets the width.
	 *
	 * @return the width
	 */
	public float getWidth()
	{
		return width;
	}

	/**
	 * Sets the width.
	 *
	 * @param width the new width
	 */
	public void setWidth(float width)
	{
		this.width = width;
	}
}