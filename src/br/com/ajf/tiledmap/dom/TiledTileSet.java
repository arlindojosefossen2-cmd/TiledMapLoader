package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class TiledTileSet implements Serializable
{
	private static final long serialVersionUID = -652457360749646115L;

	private final Map<String, String> attributes = new HashMap<>();
	
	private final TiledProperties properties = new TiledProperties();

	private TiledImage image;
	
	private final List<TiledTile> tiles = new ArrayList<>();

	public TiledTileSet()
	{
		
	}
	
	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<tileset ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));	
		
		sb.append("\n").append(image.toString());
		
		if(!properties.getProperties().isEmpty())
		{
			sb.append(properties.toString());
		}
		
		tiles.forEach(tile -> sb.append(tile.toString()));

		sb.append("</tileset>\n");

		return sb.toString();
	}
	
	public String getAttribute(String name)
	{
		return this.attributes.get(name);
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(attributes, image, tiles);
	}
	
	public void addProperty(TiledProperty property)
	{
		this.properties.add(property);
	}
	
	public void removeProperty(int propertyIndex)
	{
		this.properties.remove(propertyIndex);
	}
	
	public void removeProperty(TiledProperty property)
	{
		this.properties.remove(property);
	}

	public void removeTile(int tileIndex)
	{
		this.tiles.remove(tileIndex);
	}
	
	public void removeTile(TiledTile tile)
	{
		this.tiles.remove(tile);
	}
	
	public void addTile(TiledTile tile)
	{
		this.tiles.add(tile);
	}
	
	public void removeAttribute(String key)
	{
		this.attributes.remove(key);
	}
	
	public void addTiledImage(TiledImage image)
	{
		this.image = image;
	}
	
	public void putAttribute(String key,String value)
	{
		this.attributes.put(key, value);
	}

	public Map<String, String> getAttributes()
	{
		return attributes;
	}

	public TiledImage getImage()
	{
		return image;
	}

	public List<TiledTile> getTiles()
	{
		return tiles;
	}

	public TiledProperties getProperties()
	{
		return properties;
	}	
}