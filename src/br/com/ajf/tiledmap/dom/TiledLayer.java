package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The Class TiledLayer.
 * <p>Used to Create a new TiledLayer Object from tmx file.
 * <br>Contains all attributes and properties and data of the layer tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledLayer implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1841992771669371590L;
	
	/** The attributes. */
	private final Map<String, String> attributes = new HashMap<>();
	
	/** The data. */
	private TiledLayerData data;
	
	/** The properties. */
	private final TiledProperties properties = new TiledProperties();

	/**
	 * Instantiates a new tiled layer.
	 */
	public TiledLayer()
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

		sb.append("<layer ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append(">\n").append("\t").append(properties.toString());
		
		sb.append("\n\t").append(data.toString());

		sb.append("</layer>\n");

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
		return Objects.hash(attributes, data, properties);
	}

	/**
	 * Adds the data.
	 *
	 * @param data the data
	 */
	public void addData(TiledLayerData data)
	{
		this.data = data;
	}
	
	/**
	 * Adds the property.
	 *
	 * @param property the property
	 */
	public void addProperty(TiledProperty property)
	{
		this.properties.add(property);
	}
	
	/**
	 * Removeproperty.
	 *
	 * @param propertyIndex the property index
	 */
	public void removeproperty(int propertyIndex)
	{
		this.properties.remove(propertyIndex);
	}
	
	/**
	 * Removeproperty.
	 *
	 * @param property the property
	 */
	public void removeproperty(TiledProperty property)
	{
		this.properties.remove(property);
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
	 * Removes the attribute.
	 *
	 * @param key the key
	 */
	public void removeAttribute(String key)
	{
		this.attributes.remove(key);
	}

	/**
	 * Gets the data.
	 *
	 * @return the data
	 */
	public TiledLayerData getData()
	{
		return data;
	}
	
	/**
	 * Gets the attribute.
	 *
	 * @param nameAttribute the name attribute
	 * @return the attribute
	 */
	public String getAttribute(String nameAttribute)
	{
		return attributes.get(nameAttribute);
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