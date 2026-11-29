package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class TiledProperty implements Serializable
{
	private static final long serialVersionUID = 8921949285144498086L;
	
	private String name;
	private String type;
	private String value;
	
	private final List<TiledItem> itens = new ArrayList<>();

	public TiledProperty()
	{
		
	}

	public TiledProperty(String name, String type, String value)
	{
		this.name = name;
		this.type = type;
		this.value = value;
	}

	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();
		
		if(this.itens.isEmpty())
		{
			sb.append(String.format("<property name=%s type=%s value=%s />%n", name, type, value));
		}
		else
		{
			sb.append(String.format("<property name=%s type=%s value=%s >%n", name, type, value));
			
			for (int i = 0; i < this.itens.size(); i++)
			{
				sb.append(this.itens.get(i).toString());
			}
			sb.append("</property>\n");
		}
		
		return sb.toString();
	}
	
	public TiledItem getItemByIndex(int itemIndex)
	{
		return this.itens.get(itemIndex);
	}
	
	public List<TiledItem> getItensByTypeAndValue(String type,String value)
	{
		final List<TiledItem> itens = new ArrayList<>();
		
		for (int i = 0; i < this.itens.size(); i++)
		{
			final TiledItem it = this.itens.get(i);
			
			if(it.equals(type,value))
			{
				itens.add(it);
			}
		}
		
		return itens;
	}
	
	public List<TiledItem> getItensByValue(String value)
	{
		final List<TiledItem> itens = new ArrayList<>();
		
		for (int i = 0; i < this.itens.size(); i++)
		{
			final TiledItem it = this.itens.get(i);
			
			if(it.equalsValue(value))
			{
				itens.add(it);
			}
		}
		
		return itens;
	}
	
	public List<TiledItem> getItensByType(String type)
	{
		final List<TiledItem> itens = new ArrayList<>();
		
		for (int i = 0; i < this.itens.size(); i++)
		{
			final TiledItem it = this.itens.get(i);
			
			if(it.equalsType(type))
			{
				itens.add(it);
			}
		}
		
		return itens;
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(itens, name, type, value);
	}

	public void addItem(TiledItem item)
	{
		this.itens.add(item);
	}
	
	public void removeItem(int itemIndex)
	{
		this.itens.remove(itemIndex);
	}
	
	public void removeItem(TiledItem item)
	{
		this.itens.remove(item);
	}
	
	public List<TiledItem> getItens()
	{
		return itens;
	}

	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public String getType()
	{
		return type;
	}

	public void setType(String type)
	{
		this.type = type;
	}

	public String getValue()
	{
		return value;
	}

	public void setValue(String value)
	{
		this.value = value;
	}	
}