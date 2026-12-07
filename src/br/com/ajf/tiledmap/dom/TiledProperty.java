package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The Class TiledProperty.
 * The Class TiledTileSetParser.
 * <p>Class that contains all elements of the property tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledProperty implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 8921949285144498086L;
	
	/** The name. */
	private String name;
	
	/** The type. */
	private String type;
	
	/** The value. */
	private String value;
	
	/** The itens. */
	private final List<TiledItem> itens = new ArrayList<>();

	/**
	 * Instantiates a new tiled property.
	 */
	public TiledProperty()
	{
		
	}

	/**
	 * Instantiates a new tiled property.
	 *
	 * @param name the name
	 * @param type the type
	 * @param value the value
	 */
	public TiledProperty(String name, String type, String value)
	{
		this.name = name;
		this.type = type;
		this.value = value;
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
		
		if(this.itens.isEmpty())
		{
			sb.append(String.format("<property name=%s type=%s value=%s />%n", name, type, value));
		}
		else
		{
			sb.append(String.format("<property name=%s type=%s value=%s >%n", name, type, value));
            
            for (TiledItem iten : this.itens)
            {
                sb.append("\t").append(iten.toString());
            }
			sb.append("</property>\n");
		}
		
		return sb.toString();
	}
	
	/**
	 * Gets the item by index.
	 *
	 * @param itemIndex the item index
	 * @return the item by index
	 */
	public TiledItem getItemByIndex(int itemIndex)
	{
		return this.itens.get(itemIndex);
	}
	
	/**
	 * Gets the itens by type and value.
	 *
	 * @param type the type
	 * @param value the value
	 * @return the itens by type and value
	 */
	public List<TiledItem> getItensByTypeAndValue(String type,String value)
	{
		final List<TiledItem> itens = new ArrayList<>();
        
        for (final TiledItem it : this.itens)
        {
            if (it.equals(type, value))
            {
                itens.add(it);
            }
        }
		
		return itens;
	}
	
	/**
	 * Gets the itens by value.
	 *
	 * @param value the value
	 * @return the itens by value
	 */
	public List<TiledItem> getItensByValue(String value)
	{
		final List<TiledItem> itens = new ArrayList<>();
        
        for (final TiledItem it : this.itens)
        {
            if (it.equalsValue(value))
            {
                itens.add(it);
            }
        }
		
		return itens;
	}
	
	/**
	 * Gets the itens by type.
	 *
	 * @param type the type
	 * @return the itens by type
	 */
	public List<TiledItem> getItensByType(String type)
	{
		final List<TiledItem> itens = new ArrayList<>();
        
        for (final TiledItem it : this.itens)
        {
            if (it.equalsType(type))
            {
                itens.add(it);
            }
        }
		
		return itens;
	}
	
	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(itens, name, type, value);
	}

	/**
	 * Adds the item.
	 *
	 * @param item the item
	 */
	public void addItem(TiledItem item)
	{
		this.itens.add(item);
	}
	
	/**
	 * Removes the item.
	 *
	 * @param itemIndex the item index
	 */
	public void removeItem(int itemIndex)
	{
		this.itens.remove(itemIndex);
	}
	
	/**
	 * Removes the item.
	 *
	 * @param item the item
	 */
	public void removeItem(TiledItem item)
	{
		this.itens.remove(item);
	}
	
	/**
	 * Gets the itens.
	 *
	 * @return the itens
	 */
	public List<TiledItem> getItens()
	{
		return itens;
	}

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName()
	{
		return name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name the new name
	 */
	public void setName(String name)
	{
		this.name = name;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public String getType()
	{
		return type;
	}

	/**
	 * Sets the type.
	 *
	 * @param type the new type
	 */
	public void setType(String type)
	{
		this.type = type;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue()
	{
		return value;
	}

	/**
	 * Sets the value.
	 *
	 * @param value the new value
	 */
	public void setValue(String value)
	{
		this.value = value;
	}	
}