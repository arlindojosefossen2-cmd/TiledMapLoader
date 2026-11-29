package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TiledImageLayer implements Serializable
{
	private static final long serialVersionUID = -1568703171339482977L;

	private TiledImage image;
	
	private final Map<String, String> attributes = new HashMap<>();
	
	private final TiledProperties properties = new TiledProperties();
	
	public TiledImageLayer()
	{
		
	}
	
	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<imagelayer ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));
		sb.append(">\n").append(properties.toString());		
		sb.append(image.toString());

		sb.append("</imagelayer>\n");

		return sb.toString();
	}
	
	public String getAttributeByName(String attributeName)
	{
		return this.attributes.get(attributeName);
	}
	
	public List<TiledProperty> getProperties(String name)
	{
		return this.properties.getProperties(name);
	}
	
	public List<TiledProperty> getPropertiesByType(String type)
	{
		return this.properties.getPropertiesByType(type);
	}
	
	public List<TiledProperty> getPropertiesByValue(String value)
	{
		return this.properties.getPropertiesByValue(value);
	}
	
	public TiledProperty getProperty(String name)
	{
		return this.properties.getProperty(name);
	}
	
	public TiledProperty getPropertyByType(String type)
	{
		return this.properties.getPropertyByType(type);
	}
	
	public TiledProperty getPropertyByValue(String value)
	{
		return this.properties.getPropertyByValue(value);
	}

	public void removeProperty(int propIndex)
	{
		this.properties.remove(propIndex);
	}
	
	public void removeProperty(TiledProperty prop)
	{
		this.properties.remove(prop);
	}
	
	public void removeAttribute(String key)
	{
		this.attributes.remove(key);
	}
	
	public void addTiledImage(TiledImage image)
	{
		this.image = image;
	}
	
	public void addProperty(TiledProperty prop)
	{
		this.properties.add(prop);
	}
	
	public void putAttribute(String key,String value)
	{
		this.attributes.put(key, value);
	}

	public Map<String, String> getAttributes()
	{
		return attributes;
	}
	public TiledProperties getProperties()
	{
		return properties;
	}
	public TiledImage getImage()
	{
		return image;
	}
}