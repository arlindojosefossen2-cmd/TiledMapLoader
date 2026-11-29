package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public final class TiledProperties implements Serializable
{
	private static final long serialVersionUID = -3905901774915669494L;
	
	private final List<TiledProperty> properties = new ArrayList<>();

	public TiledProperties()
	{
		
	}
	
	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<properties>\n");
		
		if(!this.properties.isEmpty())
		{	
			for (int i = 0; i < this.properties.size(); i++)
			{
				sb.append(this.properties.get(i).toString());
			}
		}
		
		sb.append("</properties>\n");
		
		return sb.toString();
	}
	
	public void add(TiledProperty property)
	{
		this.properties.add(property);
	}
	
	public void remove(TiledProperty property)
	{
		this.properties.remove(property);
	}

	public void remove(int propertyIndex)
	{
		this.properties.remove(propertyIndex);
	}
	
	public TiledProperty getProperty(String propertyName)
	{	
		for (int i = 0; i < this.properties.size(); i++)
		{
			final TiledProperty prop = this.properties.get(i);
			
			if(prop.getName().equals(propertyName))
			{
				return prop;
			}
		}
		
		return null;
	}
	
	public List<TiledProperty> getProperties(String propertyName)
	{
		final List<TiledProperty> props = new ArrayList<>();
		
		for (int i = 0; i < this.properties.size(); i++)
		{
			final TiledProperty prop = this.properties.get(i);
			
			if(prop.getName().equals(propertyName))
			{
				props.add(prop);
			}
		}
		
		return props;
	}
	
	public TiledProperty getPropertyByType(String propertyType)
	{	
		for (int i = 0; i < this.properties.size(); i++)
		{
			final TiledProperty prop = this.properties.get(i);
			
			if(prop.getType().equals(propertyType))
			{
				return prop;
			}
		}
		
		return null;
	}
	
	public List<TiledProperty> getPropertiesByType(String propertyType)
	{
		final List<TiledProperty> props = new ArrayList<>();
		
		for (int i = 0; i < this.properties.size(); i++)
		{
			final TiledProperty prop = this.properties.get(i);
			
			if(prop.getType().equals(propertyType))
			{
				props.add(prop);
			}
		}
		
		return props;
	}
	
	public TiledProperty getPropertyByValue(String propertyValue)
	{	
		for (int i = 0; i < this.properties.size(); i++)
		{
			final TiledProperty prop = this.properties.get(i);
			
			if(prop.getValue().equals(propertyValue))
			{
				return prop;
			}
		}
		
		return null;
	}
	
	public List<TiledProperty> getPropertiesByValue(String propertyValue)
	{
		final List<TiledProperty> props = new ArrayList<>();
		
		for (int i = 0; i < this.properties.size(); i++)
		{
			final TiledProperty prop = this.properties.get(i);
			
			if(prop.getValue().equals(propertyValue))
			{
				props.add(prop);
			}
		}
		
		return props;
	}

	public List<TiledProperty> getProperties()
	{
		return properties;
	}
	
	public TiledProperty getProperty(int propIndex)
	{
		return this.properties.get(propIndex);
	}
}