package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import br.com.ajf.tiledmap.parser.TiledObjectParser;
import br.com.ajf.tiledmap.utils.TiledObjectTileRect;
import br.com.ajf.tiledmap.utils.TiledPoint;
import br.com.ajf.tiledmap.utils.TiledRectangle;
import br.com.ajf.tiledmap.utils.TiledTransition;

/**
 * The Class TiledObjectGroup.
 * 
 * <p>Class that contains all data of an object group of tmx file</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledObjectGroup implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1422716084302891545L;

	/** The attributes. */
	private final Map<String, String> attributes = new HashMap<>();
	
	/** The properties. */
	private final TiledProperties properties = new TiledProperties();
	
	/** The objects. */
	private final List<TiledObject> objects = new ArrayList<>();

	/**
	 * Instantiates a new tiled object group.
	 */
	public TiledObjectGroup()
	{

	}
	
	/**
	 * Gets the object tile rects.
	 *
	 * @param name the name
	 * @param scale the scale
	 * @return the rects
	 */
	public List<TiledObjectTileRect> getObjectTileRects(String name,float scale)
	{
		return new TiledObjectParser().parseToTiledObjectTileRect(objects, name, scale);
	}
	
	/**
	 * Gets the transitions.
	 *
	 * @param name the name
	 * @param scale the scale
	 * @return the rects
	 */
	public List<TiledTransition> getTransitions(String name,float scale)
	{
		return new TiledObjectParser().parseToTiledTransition(objects, name, scale);
	}
	
	/**
	 * Gets the rects.
	 *
	 * @param name the name
	 * @param scale the scale
	 * @return the rects
	 */
	public List<TiledRectangle> getRects(String name,float scale)
	{
		return new TiledObjectParser().parseToTiledRectangle(objects, name, scale);
	}
	
	/**
	 * Gets the points.
	 *
	 * @param name the name
	 * @param scale the scale
	 * @return the points
	 */
	public List<TiledPoint> getPoints(String name, float scale)
	{
		return new TiledObjectParser().parseToTiledPoint(objects, name, scale);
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

		sb.append("<objectgroup ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append(">\n").append("\t").append(properties);
        
        for (TiledObject object : this.objects)
        {
            sb.append("\t").append(object.toString());
        }

		sb.append("</objectgroup>\n");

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
		return Objects.hash(attributes, objects, properties);
	}
	
	/**
	 * Gets the object.
	 *
	 * @param objectIndex the object index
	 * @return the object
	 */
	public TiledObject getObject(int objectIndex)
	{
		return this.objects.get(objectIndex);
	}
	
	/**
	 * Gets the property.
	 *
	 * @param propertyIndex the property index
	 * @return the property
	 */
	public TiledProperty getProperty(int propertyIndex)
	{
		return this.properties.getProperty(propertyIndex);
	}
	
	/**
	 * Gets the object property by value.
	 *
	 * @param propertyValue the property value
	 * @return the object property by value
	 */
	public TiledProperty getObjectPropertyByValue(String propertyValue)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getPropertyByValue(propertyValue);
		}
		return null;
	}
	
	/**
	 * Gets the object properties by value.
	 *
	 * @param propertyValue the property value
	 * @return the object properties by value
	 */
	public List<TiledProperty> getObjectPropertiesByValue(String propertyValue)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getPropertiesByValue(propertyValue);
		}
		return null;
	}
	
	/**
	 * Gets the object by property value.
	 *
	 * @param propertyValue the property value
	 * @return the object by property value
	 */
	public List<TiledObject> getObjectByPropertyValue(String propertyValue)
	{
		final List<TiledObject> objs = new ArrayList<>();
		
		this.objects.stream().filter(obj -> obj.getPropertyByValue(propertyValue) != null).forEach(objs::add);
		return objs;
	}
	
	/**
	 * Gets the object property by type.
	 *
	 * @param propertyType the property type
	 * @return the object property by type
	 */
	public TiledProperty getObjectPropertyByType(String propertyType)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getPropertyByType(propertyType);
		}
		return null;
	}
	
	/**
	 * Gets the object properties by type.
	 *
	 * @param propertyType the property type
	 * @return the object properties by type
	 */
	public List<TiledProperty> getObjectPropertiesByType(String propertyType)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getPropertiesByType(propertyType);
		}
		return null;
	}
	
	/**
	 * Gets the object by property type.
	 *
	 * @param propertyType the property type
	 * @return the object by property type
	 */
	public List<TiledObject> getObjectByPropertyType(String propertyType)
	{
		final List<TiledObject> objs = new ArrayList<>();
		
		this.objects.stream().filter(obj -> obj.getPropertyByType(propertyType) != null).forEach(objs::add);
		return objs;
	}
	
	/**
	 * Gets the object property.
	 *
	 * @param propertyName the property name
	 * @return the object property
	 */
	public TiledProperty getObjectProperty(String propertyName)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getProperty(propertyName);
		}
		return null;
	}
	
	/**
	 * Gets the object properties.
	 *
	 * @param propertyName the property name
	 * @return the object properties
	 */
	public List<TiledProperty> getObjectProperties(String propertyName)
	{
		for (TiledObject obj : this.objects)
		{
			return obj.getProperties(propertyName);
		}
		return null;
	}
	
	/**
	 * Gets the object by.
	 *
	 * @param propertyName the property name
	 * @return the object by
	 */
	public List<TiledObject> getObjectBy(String propertyName)
	{
		final List<TiledObject> objs = new ArrayList<>();
		
		this.objects.stream().filter(obj -> obj.getProperty(propertyName) != null).forEach(objs::add);
		return objs;
	}
	
	/**
	 * Gets the properties.
	 *
	 * @param propertyName the property name
	 * @return the properties
	 */
	public List<TiledProperty> getProperties(String propertyName)
	{
		return this.properties.getProperties(propertyName);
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
	 * Adds the property.
	 *
	 * @param prop the prop
	 */
	public void addProperty(TiledProperty prop)
	{
		this.properties.add(prop);
	}

	/**
	 * Adds the object.
	 *
	 * @param obj the obj
	 */
	public void addObject(TiledObject obj)
	{
		this.objects.add(obj);
	}
	
	/**
	 * Removes the object.
	 *
	 * @param objIndex the obj index
	 */
	public void removeObject(int objIndex)
	{
		this.objects.remove(objIndex);
	}
	
	/**
	 * Removes the object.
	 *
	 * @param obj the obj
	 */
	public void removeObject(TiledObject obj)
	{
		this.objects.remove(obj);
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
	 * Gets the attributes.
	 *
	 * @return the attributes
	 */
	public Map<String, String> getAttributes()
	{
		return attributes;
	}

	/**
	 * Gets the objects.
	 *
	 * @return the objects
	 */
	public List<TiledObject> getObjects()
	{
		return objects;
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