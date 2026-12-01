package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class TiledTile implements Serializable
{
	private static final long serialVersionUID = -1060074107493689361L;
	
	private final Map<String, String> attributes = new HashMap<>();

	private final TiledProperties properties = new TiledProperties();
	
	private TiledAnimation animation;

	public TiledTile()
	{
		
	}
	
	public TiledTile(TiledAnimation animation)
	{
		this.animation = animation;
	}
	
	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<tile ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));
		
		if(!properties.getProperties().isEmpty())
		{
			sb.append(">\n").append(properties.toString());		
		}
		if(animation != null)
		{
			sb.append(animation.toString());
		}
		
		sb.append("</tile>\n");

		return sb.toString();
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(animation, attributes, properties);
	}
	
	public String getAttribute(String name)
	{
		return this.attributes.get(name);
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
	
	public void addAnimation(TiledAnimation animation)
	{
		this.animation = animation;
	}

	public Map<String, String> getAttributes()
	{
		return attributes;
	}

	public TiledProperties getProperties()
	{
		return properties;
	}

	public TiledAnimation getAnimation()
	{
		return animation;
	}
}