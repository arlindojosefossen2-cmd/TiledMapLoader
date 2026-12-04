package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The Class TiledImageLayer.
 * <p>Used to Create a new TiledImagelayer from tmx file
 * <br>and contains all attributes and properties of the imagelayer tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledImageLayer implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -1568703171339482977L;

	/** The image. */
	private TiledImage image;
	
	/** The attributes. */
	private final Map<String, String> attributes = new HashMap<>();
	
	/** The properties. */
	private final TiledProperties properties = new TiledProperties();
	
	/**
	 * Instantiates a new tiled image layer.
	 */
	public TiledImageLayer()
	{
		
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

		sb.append("<imagelayer ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));
		sb.append(">\n").append("\t").append(properties.toString());		
		sb.append("\t").append(image.toString());

		sb.append("</imagelayer>\n");

		return sb.toString();
	}
	
	/**
	 * Gets the attribute by name.
	 *
	 * @param attributeName the attribute name
	 * @return the attribute by name
	 */
	public String getAttributeByName(String attributeName)
	{
		return this.attributes.get(attributeName);
	}
	
	/**
	 * Gets the properties.
	 *
	 * @param name the name
	 * @return the properties
	 */
	public List<TiledProperty> getProperties(String name)
	{
		return this.properties.getProperties(name);
	}
	
	/**
	 * Gets the properties by type.
	 *
	 * @param type the type
	 * @return the properties by type
	 */
	public List<TiledProperty> getPropertiesByType(String type)
	{
		return this.properties.getPropertiesByType(type);
	}
	
	/**
	 * Gets the properties by value.
	 *
	 * @param value the value
	 * @return the properties by value
	 */
	public List<TiledProperty> getPropertiesByValue(String value)
	{
		return this.properties.getPropertiesByValue(value);
	}
	
	/**
	 * Gets the property.
	 *
	 * @param name the name
	 * @return the property
	 */
	public TiledProperty getProperty(String name)
	{
		return this.properties.getProperty(name);
	}
	
	/**
	 * Gets the property by type.
	 *
	 * @param type the type
	 * @return the property by type
	 */
	public TiledProperty getPropertyByType(String type)
	{
		return this.properties.getPropertyByType(type);
	}
	
	/**
	 * Gets the property by value.
	 *
	 * @param value the value
	 * @return the property by value
	 */
	public TiledProperty getPropertyByValue(String value)
	{
		return this.properties.getPropertyByValue(value);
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
	 * Adds the tiled image.
	 *
	 * @param image the image
	 */
	public void addTiledImage(TiledImage image)
	{
		this.image = image;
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
	 * Gets the image.
	 *
	 * @return the image
	 */
	public TiledImage getImage()
	{
		return image;
	}
}