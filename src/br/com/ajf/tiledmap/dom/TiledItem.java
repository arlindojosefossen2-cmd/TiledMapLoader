package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static br.com.ajf.tiledmap.dom.utils.ConsoleColors.yellow;
import static br.com.ajf.tiledmap.dom.utils.ConsoleColors.RESET;
import static br.com.ajf.tiledmap.dom.utils.ConsoleColors.cyan;

public final class TiledItem implements Serializable
{
	private static final long serialVersionUID = 4378996250469473326L;
	
	private String type;
	private String value;
	
	private final List<TiledItem> itens = new ArrayList<>();
	
	public TiledItem()
	{
		
	}

	public TiledItem(String type, String value)
	{
		this.type = type;
		this.value = value;
	}

	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();
		
		sb.append(String.format("<%sitem%s type=%s value=%s >%n", yellow,RESET,
				cyan+type+RESET, cyan+value+RESET));

		if(!this.itens.isEmpty())
		{
			for (int i = 0; i < this.itens.size(); i++)
			{
				sb.append(this.itens.get(i).toString());
			}
		}
		sb.append(String.format("</%sitem%s>%n",yellow,RESET));
		return sb.toString();
	}
	
	public TiledItem getItem(int itemIndex)
	{
		return this.itens.get(itemIndex);
	}
	
	public boolean equals(String type,String value)
	{
		return this.getType().equals(type) && this.getValue().equals(value);
	}
	
	public boolean equalsValue(String value)
	{
		return this.getValue().equals(value);
	}
	
	public boolean equalsType(String type)
	{
		return this.getType().equals(type);
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(itens,type, value);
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