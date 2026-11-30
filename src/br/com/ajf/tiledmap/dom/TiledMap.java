package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TiledMap implements Serializable
{
	private static final long serialVersionUID = -4665045726125178441L;

	private final Map<String, String> attributes = new HashMap<>();

	private final TiledProperties properties = new TiledProperties();

	private final List<TiledObjectGroup> groups = new ArrayList<>();

	private final List<TiledImageLayer> imagelayers = new ArrayList<>();
	
	private final List<TiledLayer> layers = new ArrayList<>();
	
	private final List<TiledTileSet> tilesets = new ArrayList<>();

	public TiledMap()
	{

	}

	public void addTileSet(final TiledTileSet tileset)
	{
		this.tilesets.add(tileset);
	}
	
	public void removeTileSet(final int tilesetIndex)
	{
		this.tilesets.remove(tilesetIndex);
	}
	
	public void removeTileSet(final TiledTileSet tileset)
	{
		this.tilesets.remove(tileset);
	}

	public void addLayer(final TiledLayer layer)
	{
		this.layers.add(layer);
	}
	
	public void removeLayer(final int layerIndex)
	{
		this.layers.remove(layerIndex);
	}
	
	public void removeLayer(final TiledLayer layer)
	{
		this.layers.remove(layer);
	}

	public void addImageLayer(final TiledImageLayer imageLayer)
	{
		this.imagelayers.add(imageLayer);
	}
	
	public void removeImageLayer(final int imageLayerIndex)
	{
		this.imagelayers.remove(imageLayerIndex);
	}
	
	public void removeImageLayer(final TiledImageLayer imageLayer)
	{
		this.imagelayers.remove(imageLayer);
	}

	public void addObjectGroup(final TiledObjectGroup group)
	{
		this.groups.add(group);
	}
	
	public void removeObjectGroup(final int groupIndex)
	{
		this.groups.remove(groupIndex);
	}
	
	public void removeObjectGroup(final TiledObjectGroup group)
	{
		this.groups.remove(group);
	}

	public void addProperties(final TiledProperty tiledProperty)
	{
		this.properties.add(tiledProperty);
	}
	
	public void removeProperties(final int tiledPropertyIndex)
	{
		this.properties.remove(tiledPropertyIndex);
	}
	
	public void removeProperties(final TiledProperty tiledProperty)
	{
		this.properties.remove(tiledProperty);
	}
	
	public void putAttribute(final String key,final String value)
	{
		this.attributes.put(key,value);
	}
	
	public void removeAttribute(final String key)
	{
		this.attributes.remove(key);
	}

	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<map ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append(">\n").append(properties.toString());

		for (int i = 0; i < this.tilesets.size(); i++)
		{
			sb.append(this.tilesets.get(i).toString());
		}
		
		for (int i = 0; i < this.groups.size(); i++)
		{
			sb.append(this.groups.get(i).toString());
		}

		for (int i = 0; i < this.imagelayers.size(); i++)
		{
			sb.append(this.imagelayers.get(i).toString());
		}
		
		for (int i = 0; i < this.layers.size(); i++)
		{
			sb.append(this.layers.get(i).toString());
		}

		sb.append("</map>\n");

		return sb.toString();
	}

	public Map<String, String> getAttributes()
	{
		return attributes;
	}

	public List<TiledImageLayer> getImagelayers()
	{
		return imagelayers;
	}

	public List<TiledLayer> getLayers()
	{
		return layers;
	}

	public List<TiledTileSet> getTilesets()
	{
		return tilesets;
	}
}