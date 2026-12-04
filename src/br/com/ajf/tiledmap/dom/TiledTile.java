package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The Class TiledTile.
 * The Class TiledTileSetParser.
 * <p>Class that contains all elements of the tile tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledTile implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -1060074107493689361L;
	
	/** The attributes. */
	private final Map<String, String> attributes = new HashMap<>();

	/** The properties. */
	private final TiledProperties properties = new TiledProperties();
	
	/** The animation. */
	private TiledAnimation animation;

	/**
	 * Instantiates a new tiled tile.
	 */
	public TiledTile()
	{
		
	}
	
	/**
	 * Instantiates a new tiled tile.
	 *
	 * @param animation the animation
	 */
	public TiledTile(TiledAnimation animation)
	{
		this.animation = animation;
	}
	
	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<tile ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));
		
		if(!properties.getProperties().isEmpty())
		{
			sb.append(">\n").append("\t").append(properties.toString());		
		}
		if(animation != null)
		{
			sb.append("\t").append(animation.toString());
		}
		
		sb.append("</tile>\n");

		return sb.toString();
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(animation, attributes, properties);
	}
	
	/**
	 * Gets the attribute.
	 *
	 * @param name the name
	 * @return the attribute
	 */
	public String getAttribute(String name)
	{
		return this.attributes.get(name);
	}

	/**
	 * Removes the property.
	 *
	 * @param propIndex the prop index
	 */
	public void removeProperty(int propIndex)
	{
		this.properties.remove(propIndex);
	}
	
	/**
	 * Removes the property.
	 *
	 * @param prop the prop
	 */
	public void removeProperty(TiledProperty prop)
	{
		this.properties.remove(prop);
	}
	
	/**
	 * Removes the attribute.
	 *
	 * @param key the key
	 */
	public void removeAttribute(String key)
	{
		this.attributes.remove(key);
	}
	
	/**
	 * Adds the property.
	 *
	 * @param prop the prop
	 */
	public void addProperty(TiledProperty prop)
	{
		this.properties.add(prop);
	}
	
	/**
	 * Put attribute.
	 *
	 * @param key the key
	 * @param value the value
	 */
	public void putAttribute(String key,String value)
	{
		this.attributes.put(key, value);
	}
	
	/**
	 * Adds the animation.
	 *
	 * @param animation the animation
	 */
	public void addAnimation(TiledAnimation animation)
	{
		this.animation = animation;
	}

	/**
	 * Gets the attributes.
	 *
	 * @return the attributes
	 */
	public Map<String, String> getAttributes()
	{
		return attributes;
	}

	/**
	 * Gets the properties.
	 *
	 * @return the properties
	 */
	public TiledProperties getProperties()
	{
		return properties;
	}

	/**
	 * Gets the animation.
	 *
	 * @return the animation
	 */
	public TiledAnimation getAnimation()
	{
		return animation;
	}
}