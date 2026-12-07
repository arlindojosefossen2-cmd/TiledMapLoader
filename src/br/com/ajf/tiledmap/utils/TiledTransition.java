package br.com.ajf.tiledmap.utils;

import java.awt.*;
import java.util.Objects;

/**
 * The Class TiledTransition.
 *
 * @author Arlindo Jose Fossem . Date: Dec 3, 2026.
 * @version 1.0v.
 * @since 1.5v.
 * {@link TiledRectangle}
 */
public final class TiledTransition extends TiledRectangle
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -8510209042395811014L;

	/** The layer. */
	private int layer;
	
	/**
	 * Instantiates a new tiled transition.
	 */
	public TiledTransition()
	{
		
	}

	/**
	 * Instantiates a new tiled transition.
	 *
	 * @param id the id
	 * @param xPos the x pos
	 * @param yPos the y pos
	 * @param width the width
	 * @param height the height
	 * @param name the name
	 * @param type the type
	 * @param layer the layer
	 */
	public TiledTransition(int id, float xPos, float yPos, float width, float height, String name, String type,int layer)
	{
		super(id, xPos, yPos, width, height, name, type);
		this.layer = layer;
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
		g2d.drawString(String .format("%s(x= %s ,y= %s, width= %s, height= %s,layer= %s)", 
				getName(),  getxPos(), getyPos(),getWidth(),getHeight(),getLayer())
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
		return "TiledTransition [layer=" + layer + ", getLayer()=" + getLayer() + ", getHeight()=" + getHeight()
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
		result = prime * result + Objects.hash(layer);
		return result;
	}

	/**
	 * Gets the layer.
	 *
	 * @return the layer
	 */
	public int getLayer()
	{
		return layer;
	}

	/**
	 * Sets the layer.
	 *
	 * @param layer the new layer
	 */
	public void setLayer(int layer)
	{
		this.layer = layer;
	}
}