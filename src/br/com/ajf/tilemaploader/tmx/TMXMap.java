package br.com.ajf.tilemaploader.tmx;

import static br.com.ajf.tilemaploader.tmx.utils.TMXConstants.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import br.com.ajf.tilemaploader.tmx.parser.TMXObjectParser;
import br.com.ajf.tilemaploader.tmx.utils.TMXNode;
import br.com.ajf.tilemaploader.tmx.utils.TMXObjectRectangle;

/**
 * The Class TMXMap.
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXMap implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -6073276662643128466L;

	/** The root. */
	private final TMXNode root;

	/**
	 * Instantiates a new TMX map.
	 *
	 * @param map the map
	 */
	public TMXMap(TMXNode map)
	{
		this.root = map;
	}
	
	/**
	 * Gets the tile sets.
	 *
	 * @return the tile sets
	 */
	public List<TMXNode> getTileSets()
	{
		return root.getChild(TILESET);
	}
	
	/**
	 * Gets the layers.
	 *
	 * @return the layers
	 */
	public List<TMXNode> getLayers()
	{
		return root.getChild(LAYER);
	}
	
	/**
	 * Gets the image layers.
	 *
	 * @return the image layers
	 */
	public List<TMXNode> getImageLayers()
	{
		return root.getChild(IMAGE_LAYER);
	}
	
	/**
	 * Gets the map properties.
	 *
	 * @return the map properties
	 */
	public List<TMXNode> getMapProperties()
	{
		return root.getChild(PROPERTIES);
	}
	
	/**
	 * Gets the object groups.
	 *
	 * @return the object groups
	 */
	public List<TMXNode> getObjectGroups()
	{
		return root.getChild(OBJECT_GROUP);
	}
	
	/**
	 * Gets the objects as rectangles.
	 *
	 * @param name the name
	 * @param scale the scale
	 * @return the objects as rectangles
	 */
	public List<TMXObjectRectangle> getObjectsAsRectangles(String name, float scale)
	{
		return new TMXObjectParser().parseToTiledObjectTileRect(getObjects(name), scale);
	}
	
	/**
	 * Gets the objects.
	 *
	 * @param name the name
	 * @return the objects
	 */
	public List<TMXNode> getObjects(String name)
	{
		final List<TMXNode> objects = new ArrayList<>();
		
		root.getChild(OBJECT_GROUP).stream().map(group -> group.getChild(OBJECT))
		.flatMap(List::stream).forEach(obj -> 
		{
			final String attribute = obj.getAttribute(NAME);
			if (attribute != null && attribute.equalsIgnoreCase(name))
			{
				objects.add(obj);
			}
		});
		
		return objects;
	}
	
	/**
	 * Gets the object group.
	 *
	 * @param name the name
	 * @return the object group
	 */
	public List<TMXNode> getObjectGroup(String name)
	{
		final List<TMXNode> objectgroups = new ArrayList<>();
		root.getChild(OBJECT_GROUP).stream().filter(group -> 
		{
			final String attribute = group.getAttribute(NAME);
			return attribute != null && attribute.equalsIgnoreCase(name);
		}).forEach(objectgroups::add);
		return objectgroups;
	}
	
	/**
	 * Gets the TMX node child.
	 *
	 * @param name the name
	 * @return the TMX node child
	 */
	public List<TMXNode> getTMXNodeChild(String name)
	{
		return root.getChild(name);
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(root);
	}

	/**
	 * Equals.
	 *
	 * @param obj the obj
	 * @return true, if successful
	 */
	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
		{
			return true;
		}
		if (obj == null)
		{
			return false;
		}
		if (getClass() != obj.getClass())
		{
			return false;
		}
		
		final TMXMap other = (TMXMap) obj;
		return Objects.equals(root, other.root);
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return root.toString();
	}
}