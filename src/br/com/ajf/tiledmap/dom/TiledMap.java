package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.com.ajf.tiledmap.utils.TiledObjectTileRect;
import br.com.ajf.tiledmap.utils.TiledPoint;
import br.com.ajf.tiledmap.utils.TiledRectangle;
import br.com.ajf.tiledmap.utils.TiledTransition;

/**
 * The Class TiledMap.
 * 
 * <p>Class that contains all data of an object in the tmx file</p>
 * <p>Can't be created by call one constructor:
 * <br>you need load a tmx file using the TiledMapLoader Object</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledMap implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -4665045726125178441L;

	/** The attributes. */
	private final Map<String, String> attributes = new HashMap<>();

	/** The properties. */
	private final TiledProperties properties = new TiledProperties();

	/** The groups. */
	private final List<TiledObjectGroup> groups = new ArrayList<>();

	/** The imageLayers. */
	private final List<TiledImageLayer> imageLayers = new ArrayList<>();
	
	/** The layers. */
	private final List<TiledLayer> layers = new ArrayList<>();
	
	/** The tilesets. */
	private final List<TiledTileSet> tilesets = new ArrayList<>();

	/**
	 * Instantiates a new tiled map.
	 */
	TiledMap()
	{

	}
	
	/**
	 * Gets the object tile rects.
	 *
	 * @param name the name
	 * @param scale the scale
	 * @return the transitions
	 */
	public List<TiledObjectTileRect> getObjectTileRects(String name,float scale)
	{
		final List<TiledObjectTileRect> points = new ArrayList<>();
		
		this.groups.stream().map(group -> group.getObjectTileRects(name, scale)).filter(ps -> !ps.isEmpty()).forEach(points::addAll);
		return points;
	}
	
	/**
	 * Gets the transitions.
	 *
	 * @param name the name
	 * @param scale the scale
	 * @return the transitions
	 */
	public List<TiledTransition> getTransitions(String name,float scale)
	{
		final List<TiledTransition> points = new ArrayList<>();
		
		this.groups.stream().map(group -> group.getTransitions(name, scale)).filter(ps -> !ps.isEmpty()).forEach(points::addAll);
		return points;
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
		final List<TiledRectangle> points = new ArrayList<>();
		
		this.groups.stream().map(group -> group.getRects(name, scale)).filter(ps -> !ps.isEmpty()).forEach(points::addAll);
		return points;
	}
	
	/**
	 * Gets the points.
	 *
	 * @param name the name
	 * @param scale the scale
	 * @return the points
	 */
	public List<TiledPoint> getPoints(String name,float scale)
	{
		final List<TiledPoint> points = new ArrayList<>();
		
		this.groups.stream().map(group -> group.getPoints(name, scale)).filter(ps -> !ps.isEmpty()).forEach(points::addAll);
		return points;
	}

	/**
	 * Adds the tile set.
	 *
	 * @param tileset the tileset
	 */
	public void addTileSet(final TiledTileSet tileset)
	{
		this.tilesets.add(tileset);
	}
	
	/**
	 * Removes the tile set.
	 *
	 * @param tilesetIndex the tileset index
	 */
	public void removeTileSet(final int tilesetIndex)
	{
		this.tilesets.remove(tilesetIndex);
	}
	
	/**
	 * Removes the tile set.
	 *
	 * @param tileset the tileset
	 */
	public void removeTileSet(final TiledTileSet tileset)
	{
		this.tilesets.remove(tileset);
	}

	/**
	 * Adds the layer.
	 *
	 * @param layer the layer
	 */
	public void addLayer(final TiledLayer layer)
	{
		this.layers.add(layer);
	}
	
	/**
	 * Removes the layer.
	 *
	 * @param layerIndex the layer index
	 */
	public void removeLayer(final int layerIndex)
	{
		this.layers.remove(layerIndex);
	}
	
	/**
	 * Removes the layer.
	 *
	 * @param layer the layer
	 */
	public void removeLayer(final TiledLayer layer)
	{
		this.layers.remove(layer);
	}

	/**
	 * Adds the image layer.
	 *
	 * @param imageLayer the image layer
	 */
	public void addImageLayer(final TiledImageLayer imageLayer)
	{
		this.imageLayers.add(imageLayer);
	}
	
	/**
	 * Removes the image layer.
	 *
	 * @param imageLayerIndex the image layer index
	 */
	public void removeImageLayer(final int imageLayerIndex)
	{
		this.imageLayers.remove(imageLayerIndex);
	}
	
	/**
	 * Removes the image layer.
	 *
	 * @param imageLayer the image layer
	 */
	public void removeImageLayer(final TiledImageLayer imageLayer)
	{
		this.imageLayers.remove(imageLayer);
	}

	/**
	 * Adds the object group.
	 *
	 * @param group the group
	 */
	public void addObjectGroup(final TiledObjectGroup group)
	{
		this.groups.add(group);
	}
	
	/**
	 * Removes the object group.
	 *
	 * @param groupIndex the group index
	 */
	public void removeObjectGroup(final int groupIndex)
	{
		this.groups.remove(groupIndex);
	}
	
	/**
	 * Removes the object group.
	 *
	 * @param group the group
	 */
	public void removeObjectGroup(final TiledObjectGroup group)
	{
		this.groups.remove(group);
	}

	/**
	 * Adds the properties.
	 *
	 * @param tiledProperty the tiled property
	 */
	public void addProperties(final TiledProperty tiledProperty)
	{
		this.properties.add(tiledProperty);
	}
	
	/**
	 * Removes the properties.
	 *
	 * @param tiledPropertyIndex the tiled property index
	 */
	public void removeProperties(final int tiledPropertyIndex)
	{
		this.properties.remove(tiledPropertyIndex);
	}
	
	/**
	 * Removes the properties.
	 *
	 * @param tiledProperty the tiled property
	 */
	public void removeProperties(final TiledProperty tiledProperty)
	{
		this.properties.remove(tiledProperty);
	}
	
	/**
	 * Put attribute.
	 *
	 * @param key the key
	 * @param value the value
	 */
	public void putAttribute(final String key,final String value)
	{
		this.attributes.put(key,value);
	}
	
	/**
	 * Removes the attribute.
	 *
	 * @param key the key
	 */
	public void removeAttribute(final String key)
	{
		this.attributes.remove(key);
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

		sb.append("<map ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append(">\n").append(properties);
        
        for (TiledTileSet tileset : this.tilesets)
        {
            sb.append(tileset.toString());
        }
        
        for (TiledObjectGroup group : this.groups)
        {
            sb.append(group.toString());
        }
        
        for (TiledImageLayer imageLayer : this.imageLayers)
        {
            sb.append(imageLayer.toString());
        }
        
        for (TiledLayer layer : this.layers)
        {
            sb.append(layer.toString());
        }

		sb.append("</map>\n");

		return sb.toString();
	}
	
	/**
	 * Gets the attribute.
	 *
	 * @param attributeName the attribute name
	 * @return the attribute
	 */
	public String getAttribute(String attributeName)
	{
		return attributes.get(attributeName);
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
	 * Gets the imageLayers.
	 *
	 * @return the imageLayers
	 */
	public List<TiledImageLayer> getImageLayers()
	{
		return imageLayers;
	}

	/**
	 * Gets the layers.
	 *
	 * @return the layers
	 */
	public List<TiledLayer> getLayers()
	{
		return layers;
	}

	/**
	 * Gets the tilesets.
	 *
	 * @return the tilesets
	 */
	public List<TiledTileSet> getTilesets()
	{
		return tilesets;
	}
}