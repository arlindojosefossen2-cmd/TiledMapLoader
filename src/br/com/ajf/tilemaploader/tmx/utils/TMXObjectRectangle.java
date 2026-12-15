package br.com.ajf.tilemaploader.tmx.utils;

import java.awt.Graphics2D;
import java.io.Serializable;
import java.util.Objects;

/**
 * The Class TMXObjectRectangle.
 * 
 * <p>Class used to parse a object tag in the tmx file</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXObjectRectangle implements Serializable
{	
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -1455607647857488970L;
	
	/** The id. */
	private int id;
	
	/** The x pos. */
	private float xPos;
	
	/** The y pos. */
	private float yPos;
	
	/** The width. */
	private float width;
	
	/** The height. */
	private float height;
	
	/** The name. */
	private String name;
	
	/** The type. */
	private String type;
	
	/** The gid. */
	private int gid;
	
	/** The layer. */
	private byte layer;

	/**
	 * Instantiates a new TMX object rectangle.
	 */
	public TMXObjectRectangle()
	{
		
	}

	/**
	 * Instantiates a new TMX object rectangle.
	 *
	 * @param id the id
	 * @param xPos the x pos
	 * @param yPos the y pos
	 * @param width the width
	 * @param height the height
	 * @param name the name
	 * @param type the type
	 * @param gid the gid
	 * @param layer the layer
	 */
	public TMXObjectRectangle(int id, float xPos, float yPos, float width, float height, String name, String type,int gid, byte layer)
	{
		this.id = id;
		this.xPos = xPos;
		this.yPos = yPos;
		this.width = width;
		this.height = height;
		this.name = name;
		this.type = type;
		this.gid = gid;
		this.layer = layer;
	}
	
	/**
	 * Draw.
	 *
	 * @param g2d the g 2 d
	 * @param x the x
	 * @param y the y
	 */
	public void draw(Graphics2D g2d,float x,float y)
	{
		g2d.drawRect((int)(this.getxPos()+x), (int)(this.getyPos()+y), (int)this.getWidth(), (int)this.getHeight());
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TMXObjectRectangle [id=" + id + ", xPos=" + xPos + ", yPos=" + yPos + ", width=" + width + ", height="
				+ height + ", name=" + name + ", type=" + type + ", gid=" + gid + ", layer=" + layer + "]\n";
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(Integer.valueOf(gid), Float.valueOf(height), 
				Integer.valueOf(id), Byte.valueOf(layer), name,type,
				Float.valueOf(width), Float.valueOf(xPos), Float.valueOf(yPos));
	}

	/**
	 * Equals.
	 *
	 * @param obj the obj
	 * @return true, if successful
	 */
	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
		{
			return true;
		}
		if (obj == null)
		{
			return false;
		}
		if (getClass() != obj.getClass())
		{
			return false;
		}
		
		final TMXObjectRectangle other = (TMXObjectRectangle) obj;
		
		return gid == other.gid && 
				Float.floatToIntBits(height) == Float.floatToIntBits(other.height) && 
				id == other.id&& layer == other.layer && 
				Objects.equals(name, other.name) && Objects.equals(type, other.type) &&
				Float.floatToIntBits(width) == Float.floatToIntBits(other.width) && 
				Float.floatToIntBits(xPos) == Float.floatToIntBits(other.xPos) && 
				Float.floatToIntBits(yPos) == Float.floatToIntBits(other.yPos);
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

	/**
	 * Gets the layer.
	 *
	 * @return the layer
	 */
	public byte getLayer()
	{
		return layer;
	}

	/**
	 * Sets the layer.
	 *
	 * @param layer the new layer
	 */
	public void setLayer(byte layer)
	{
		this.layer = layer;
	}
}