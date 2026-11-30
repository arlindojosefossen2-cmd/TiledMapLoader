package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class TiledLayer implements Serializable
{
	private static final long serialVersionUID = 1841992771669371590L;
	
	private final Map<String, String> attributes = new HashMap<>();
	
	private TiledLayerData data;
	
	private final TiledProperties properties = new TiledProperties();

	public TiledLayer()
	{
		
	}
	
	@Override
	public String toString()
	{
		return "TiledLayer [attributes=" + attributes + ",\ndata=" + data + ",\nproperties=" + properties + "]\n";
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(attributes, data, properties);
	}

	public void addData(TiledLayerData data)
	{
		this.data = data;
	}
	
	public void addProperty(TiledProperty property)
	{
		this.properties.add(property);
	}
	
	public void removeproperty(int propertyIndex)
	{
		this.properties.remove(propertyIndex);
	}
	
	public void removeproperty(TiledProperty property)
	{
		this.properties.remove(property);
	}
	
	public void putAttribute(String key,String value)
	{
		this.attributes.put(key, value);
	}

	public void removeAttribute(String key)
	{
		this.attributes.remove(key);
	}

	public TiledLayerData getData()
	{
		return data;
	}
	
	public String getAttribute(String nameAttribute)
	{
		return attributes.get(nameAttribute);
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