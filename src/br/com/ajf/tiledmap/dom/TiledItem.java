package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The Class TiledItem.
 * <p>Used to Create a new TiledItem from tmx file
 * <br>and contains all attributes and a list of the sub-itens of the item tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledItem implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 4378996250469473326L;
	
	/** The type. */
	private String type;
	
	/** The value. */
	private String value;
	
	/** The itens. */
	private final List<TiledItem> itens = new ArrayList<>();
	
	/**
	 * Instantiates a new tiled item.
	 */
	public TiledItem()
	{
		
	}

	/**
	 * Instantiates a new tiled item.
	 *
	 * @param type the type
	 * @param value the value
	 */
	public TiledItem(String type, String value)
	{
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
		
		sb.append(String.format("<item type=%s value=%s >%n", type, value));

		if(!this.itens.isEmpty())
		{
            for (TiledItem iten : this.itens)
            {
                sb.append("\t").append(iten.toString());
            }
		}
		sb.append("</item>%n");
		return sb.toString();
	}
	
	/**
	 * Gets the item.
	 *
	 * @param itemIndex the item index
	 * @return the item
	 */
	public TiledItem getItem(int itemIndex)
	{
		return this.itens.get(itemIndex);
	}
	
	/**
	 * Equals.
	 *
	 * @param type the type
	 * @param value the value
	 * @return true, if successful
	 */
	public boolean equals(String type,String value)
	{
		return this.getType().equals(type) && this.getValue().equals(value);
	}
	
	/**
	 * Equals value.
	 *
	 * @param value the value
	 * @return true, if successful
	 */
	public boolean equalsValue(String value)
	{
		return this.getValue().equals(value);
	}
	
	/**
	 * Equals type.
	 *
	 * @param type the type
	 * @return true, if successful
	 */
	public boolean equalsType(String type)
	{
		return this.getType().equals(type);
	}
	
	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(itens,type, value);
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