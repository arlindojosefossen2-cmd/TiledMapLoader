package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The Class TiledTileSet.
 * The Class TiledTileSetParser.
 * <p>Class that contains all elements of the tileset tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledTileSet implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -652457360749646115L;

	/** The attributes. */
	private final Map<String, String> attributes = new HashMap<>();
	
	/** The properties. */
	private final TiledProperties properties = new TiledProperties();

	/** The image. */
	private TiledImage image;
	
	/** The tiles. */
	private final List<TiledTile> tiles = new ArrayList<>();

	/**
	 * Instantiates a new tiled tile set.
	 */
	public TiledTileSet()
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

		sb.append("<tileset ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));	
		
		sb.append("\n").append("\t").append(image.toString());
		
		if(!properties.getProperties().isEmpty())
		{
			sb.append("\t").append(properties.toString());
		}
		
		tiles.forEach(tile -> sb.append("\t").append(tile.toString()));

		sb.append("</tileset>\n");

		return sb.toString();
	}
	
	/**
	 * Gets the attribute.
	 *
	 * @param name the name
	 * @return the attribute
	 */
	public String getAttribute(String name)
	{
		return this.attributes.get(name);
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(attributes, image, tiles);
	}
	
	/**
	 * Adds the property.
	 *
	 * @param property the property
	 */
	public void addProperty(TiledProperty property)
	{
		this.properties.add(property);
	}
	
	/**
	 * Removes the property.
	 *
	 * @param propertyIndex the property index
	 */
	public void removeProperty(int propertyIndex)
	{
		this.properties.remove(propertyIndex);
	}
	
	/**
	 * Removes the property.
	 *
	 * @param property the property
	 */
	public void removeProperty(TiledProperty property)
	{
		this.properties.remove(property);
	}

	/**
	 * Removes the tile.
	 *
	 * @param tileIndex the tile index
	 */
	public void removeTile(int tileIndex)
	{
		this.tiles.remove(tileIndex);
	}
	
	/**
	 * Removes the tile.
	 *
	 * @param tile the tile
	 */
	public void removeTile(TiledTile tile)
	{
		this.tiles.remove(tile);
	}
	
	/**
	 * Adds the tile.
	 *
	 * @param tile the tile
	 */
	public void addTile(TiledTile tile)
	{
		this.tiles.add(tile);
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
	 * Adds the tiled image.
	 *
	 * @param image the image
	 */
	public void addTiledImage(TiledImage image)
	{
		this.image = image;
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
	 * Gets the attributes.
	 *
	 * @return the attributes
	 */
	public Map<String, String> getAttributes()
	{
		return attributes;
	}

	/**
	 * Gets the image.
	 *
	 * @return the image
	 */
	public TiledImage getImage()
	{
		return image;
	}

	/**
	 * Gets the tiles.
	 *
	 * @return the tiles
	 */
	public List<TiledTile> getTiles()
	{
		return tiles;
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