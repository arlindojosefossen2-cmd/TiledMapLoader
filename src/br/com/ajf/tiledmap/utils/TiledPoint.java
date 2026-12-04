package br.com.ajf.tiledmap.utils;

import java.awt.Graphics2D;
import java.io.Serializable;
import java.util.Objects;

/**
 * The Class TiledPoint.
 *
 * @author Arlindo Jose Fossem . Date: Dec 3, 2026.
 * @version 1.0v.
 * @since 1.5v.
 * {@link Serializable}
 */
public class TiledPoint implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -222322545162381731L;

	/** The id. */
	private int id;
	
	/** The x pos. */
	private float xPos;
	
	/** The y pos. */
	private float yPos;
	
	/** The name. */
	private String name;
	
	/** The type. */
	private String type;
	
	/**
	 * Instantiates a new tiled point.
	 */
	public TiledPoint()
	{
		
	}

	/**
	 * Instantiates a new tiled point.
	 *
	 * @param id the id
	 * @param xPos the x pos
	 * @param yPos the y pos
	 * @param name the name
	 * @param type the type
	 */
	public TiledPoint(int id, float xPos, float yPos, String name, String type)
	{
		this.id = id;
		this.xPos = xPos;
		this.yPos = yPos;
		this.name = name;
		this.type = type;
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
		g2d.setFont(g2d.getFont().deriveFont(16));
		g2d.drawString(String .format("%s(x= %s ,y= %s)", name,  xPos, yPos),(int)getxPos()-4+playerX,(int)getyPos()-4+playerY);
		g2d.drawRect((int)getxPos()+playerX,  (int)getyPos()+playerY, 4,4);
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TiledPoint [id=" + id + ", xPos=" + xPos + ", yPos=" + yPos + ", name=" + name + ", type=" + type + "]";
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(Integer.valueOf(id), name, type, Float.valueOf(xPos), Float.valueOf(yPos));
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public int getId()
	{
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(int id)
	{
		this.id = id;
	}

	/**
	 * Gets the x pos.
	 *
	 * @return the x pos
	 */
	public float getxPos()
	{
		return xPos;
	}

	/**
	 * Sets the x pos.
	 *
	 * @param xPos the new x pos
	 */
	public void setxPos(float xPos)
	{
		this.xPos = xPos;
	}

	/**
	 * Gets the y pos.
	 *
	 * @return the y pos
	 */
	public float getyPos()
	{
		return yPos;
	}

	/**
	 * Sets the y pos.
	 *
	 * @param yPos the new y pos
	 */
	public void setyPos(float yPos)
	{
		this.yPos = yPos;
	}

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName()
	{
		return name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name the new name
	 */
	public void setName(String name)
	{
		this.name = name;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public String getType()
	{
		return type;
	}

	/**
	 * Sets the type.
	 *
	 * @param type the new type
	 */
	public void setType(String type)
	{
		this.type = type;
	}
}