package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
*@author Arlindo Jose Fossem . Date: Nov 27, 2026.
*@version 1.0v.
*@since 1.5v.
**/
public final class TiledObjectGroup implements Serializable
{
	private static final long serialVersionUID = 1422716084302891545L;

	private final Map<String, String> attributes = new HashMap<>();
	
	private final TiledProperties properties = new TiledProperties();
	
	private final List<TiledObject> objects = new ArrayList<>();

	public TiledObjectGroup()
	{

	}
	
	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<objectgroup ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append(">\n").append(properties.toString());
		
		for (int i = 0; i < this.objects.size(); i++)
		{
			sb.append(this.objects.get(i).toString());
		}

		sb.append("</objectgroup>\n");

		return sb.toString();
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(attributes, objects, properties);
	}
	
	public TiledObject getObject(int objectIndex)
	{
		return this.objects.get(objectIndex);
	}
	
	public TiledProperty getProperty(int propertyIndex)
	{
		return this.properties.getProperty(propertyIndex);
	}
	
	public TiledProperty getObjectPropertyByValue(String propertyValue)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getPropertyByValue(propertyValue);
		}
		return null;
	}
	
	public List<TiledProperty> getObjectPropertiesByValue(String propertyValue)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getPropertiesByValue(propertyValue);
		}
		return null;
	}
	
	public List<TiledObject> getObjectByPropertyValue(String propertyValue)
	{
		final List<TiledObject> objs = new ArrayList<>();
		
		this.objects.stream().filter(obj -> obj.getPropertyByValue(propertyValue) != null).forEach(objs::add);
		return objs;
	}
	
	public TiledProperty getObjectPropertyByType(String propertyType)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getPropertyByType(propertyType);
		}
		return null;
	}
	
	public List<TiledProperty> getObjectPropertiesByType(String propertyType)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getPropertiesByType(propertyType);
		}
		return null;
	}
	
	public List<TiledObject> getObjectByPropertyType(String propertyType)
	{
		final List<TiledObject> objs = new ArrayList<>();
		
		this.objects.stream().filter(obj -> obj.getPropertyByType(propertyType) != null).forEach(objs::add);
		return objs;
	}
	
	public TiledProperty getObjectProperty(String propertyName)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getProperty(propertyName);
		}
		return null;
	}
	
	public List<TiledProperty> getObjectProperties(String propertyName)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getProperties(propertyName);
		}
		return null;
	}
	
	public List<TiledObject> getObjectBy(String propertyName)
	{
		final List<TiledObject> objs = new ArrayList<>();
		
		this.objects.stream().filter(obj -> obj.getProperty(propertyName) != null).forEach(objs::add);
		return objs;
	}
	
	public List<TiledProperty> getProperties(String propertyName)
	{
		return this.properties.getProperties(propertyName);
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
	
	public void addProperty(TiledProperty prop)
	{
		this.properties.add(prop);
	}

	public void addObject(TiledObject obj)
	{
		this.objects.add(obj);
	}
	
	public void removeObject(int objIndex)
	{
		this.objects.remove(objIndex);
	}
	
	public void removeObject(TiledObject obj)
	{
		this.objects.remove(obj);
	}
	
	public void putAttribute(String key,String value)
	{
		this.attributes.put(key, value);
	}
	
	public void removeAttribute(String key)
	{
		this.attributes.remove(key);
	}
	
	public void removeProperty(int propIndex)
	{
		this.properties.remove(propIndex);
	}
	
	public void removeProperty(TiledProperty prop)
	{
		this.properties.remove(prop);
	}
	
	public Map<String, String> getAttributes()
	{
		return attributes;
	}

	public List<TiledObject> getObjects()
	{
		return objects;
	}

	public TiledProperties getProperties()
	{
		return properties;
	}
}