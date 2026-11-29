package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class TiledImage implements Serializable
{
	private static final long serialVersionUID = -3466116459143445195L;
	
	private final Map<String, String> attributes = new HashMap<>();
	
	public TiledImage()
	{
		
	}

	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<image ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append("</image>\n");

		return sb.toString();
	}
	
	public String getAttributeByName(String attributeName)
	{
		return this.attributes.get(attributeName);
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(attributes);
	}

	public void putAttribute(String key,String value)
	{
		this.attributes.put(key, value);
	}
	
	public void removeAttribute(String key)
	{
		this.attributes.remove(key);
	}

	public Map<String, String> getAttributes()
	{
		return attributes;
	}
}