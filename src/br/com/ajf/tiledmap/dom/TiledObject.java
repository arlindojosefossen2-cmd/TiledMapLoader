package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The Class TiledObject.
 * 
 * <p>Class that contains all data of a object of tmx file</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledObject implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1281259349721104471L;

	/** The attributes. */
	private final Map<String, String> attributes = new HashMap<>();
	
	/** The properties. */
	private final TiledProperties properties = new TiledProperties();
	
	/**
	 * Instantiates a new tiled object.
	 */
	public TiledObject()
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

		sb.append("<object ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append(">\n").append("\t").append(properties.toString());

		sb.append("</object>\n");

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
		return Objects.hash(attributes, properties);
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
}