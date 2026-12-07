package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * The Class TiledProperties.
 *  * The Class TiledTileSetParser.
 * <p>Class that contains a list with all elements of the property tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledProperties implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -3905901774915669494L;
	
	/** The properties. */
	private final List<TiledProperty> properties = new ArrayList<>();

	/**
	 * Instantiates a new tiled properties.
	 */
	public TiledProperties()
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

		sb.append("<properties>\n");
		
		if(!this.properties.isEmpty())
		{
            for (TiledProperty property : this.properties)
            {
                sb.append("\t").append(property.toString());
            }
		}
		
		sb.append("</properties>\n");
		
		return sb.toString();
	}
	
	/**
	 * Adds the.
	 *
	 * @param property the property
	 */
	public void add(TiledProperty property)
	{
		this.properties.add(property);
	}
	
	/**
	 * Removes the.
	 *
	 * @param property the property
	 */
	public void remove(TiledProperty property)
	{
		this.properties.remove(property);
	}

	/**
	 * Removes the.
	 *
	 * @param propertyIndex the property index
	 */
	public void remove(int propertyIndex)
	{
		this.properties.remove(propertyIndex);
	}
	
	/**
	 * Gets the property.
	 *
	 * @param propertyName the property name
	 * @return the property
	 */
	public TiledProperty getProperty(String propertyName)
	{
        for (final TiledProperty prop : this.properties)
        {
            if (prop.getName().equals(propertyName))
            {
                return prop;
            }
        }
		
		return null;
	}
	
	/**
	 * Gets the properties.
	 *
	 * @param propertyName the property name
	 * @return the properties
	 */
	public List<TiledProperty> getProperties(String propertyName)
	{
		final List<TiledProperty> props = new ArrayList<>();
        
        for (final TiledProperty prop : this.properties)
        {
            if (prop.getName().equals(propertyName))
            {
                props.add(prop);
            }
        }
		
		return props;
	}
	
	/**
	 * Gets the property by type.
	 *
	 * @param propertyType the property type
	 * @return the property by type
	 */
	public TiledProperty getPropertyByType(String propertyType)
	{
        for (final TiledProperty prop : this.properties)
        {
            if (prop.getType().equals(propertyType))
            {
                return prop;
            }
        }
		
		return null;
	}
	
	/**
	 * Gets the properties by type.
	 *
	 * @param propertyType the property type
	 * @return the properties by type
	 */
	public List<TiledProperty> getPropertiesByType(String propertyType)
	{
		final List<TiledProperty> props = new ArrayList<>();
        
        for (final TiledProperty prop : this.properties)
        {
            if (prop.getType().equals(propertyType))
            {
                props.add(prop);
            }
        }
		
		return props;
	}
	
	/**
	 * Gets the property by value.
	 *
	 * @param propertyValue the property value
	 * @return the property by value
	 */
	public TiledProperty getPropertyByValue(String propertyValue)
	{
        for (final TiledProperty prop : this.properties)
        {
            if (prop.getValue().equals(propertyValue))
            {
                return prop;
            }
        }
		
		return null;
	}
	
	/**
	 * Gets the properties by value.
	 *
	 * @param propertyValue the property value
	 * @return the properties by value
	 */
	public List<TiledProperty> getPropertiesByValue(String propertyValue)
	{
		final List<TiledProperty> props = new ArrayList<>();
        
        for (final TiledProperty prop : this.properties)
        {
            if (prop.getValue().equals(propertyValue))
            {
                props.add(prop);
            }
        }
		
		return props;
	}

	/**
	 * Gets the properties.
	 *
	 * @return the properties
	 */
	public List<TiledProperty> getProperties()
	{
		return properties;
	}
	
	/**
	 * Gets the property.
	 *
	 * @param propIndex the prop index
	 * @return the property
	 */
	public TiledProperty getProperty(int propIndex)
	{
		return this.properties.get(propIndex);
	}
}