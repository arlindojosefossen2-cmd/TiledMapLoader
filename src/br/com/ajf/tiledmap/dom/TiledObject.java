package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
*@author Arlindo Jose Fossem . Date: Nov 27, 2026.
*@version 1.0v.
*@since 1.5v.
**/
public final class TiledObject implements Serializable
{
	private static final long serialVersionUID = 1281259349721104471L;

	private final Map<String, String> attributes = new HashMap<>();
	
	private final TiledProperties properties = new TiledProperties();
	
	public TiledObject()
	{
		
	}

	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<object ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append(">\n").append(properties.toString());

		sb.append("</object>\n");

		return sb.toString();
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(attributes, properties);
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

	public String getAttributeByName(String attributeName)
	{
		return this.attributes.get(attributeName);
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
}