package br.com.ajf.tilemaploader.tmx.parser;

import static br.com.ajf.tilemaploader.tmx.utils.TMXConstants.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.com.ajf.tilemaploader.tmx.utils.TMXNode;
import br.com.ajf.tilemaploader.tmx.utils.TMXObjectRectangle;

/**
 * The Class TMXObjectParser.
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXObjectParser implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -7627110149064163059L;

	/**
	 * Instantiates a new TMX object parser.
	 */
	public TMXObjectParser()
	{

	}

	/**
	 * Parses the to tiled object tile rect.
	 *
	 * @param objects the objects
	 * @param scale the scale
	 * @return the list
	 */
	public List<TMXObjectRectangle> parseToTiledObjectTileRect(List<TMXNode> objects, float scale)
	{
		final List<TMXObjectRectangle> objectTileRects = new ArrayList<>();

		objects.forEach(obj ->
		{
			final String objName = obj.getAttribute(NAME);

			final int id = Integer.parseInt(obj.getAttribute(OBJECT_ID));
			final float xPos = Float.parseFloat(obj.getAttribute(X_POS)) * scale;
			final float yPos = Float.parseFloat(obj.getAttribute(Y_POS)) * scale;
			final String type = obj.getAttribute(TYPE);
			final String strWidth = obj.getAttribute(WIDTH);
			final float width = strWidth == null ? 8f : Float.parseFloat(strWidth) * scale;
			final String strHeight = obj.getAttribute(HEIGHT);
			final float height = strHeight == null ? 8f : Float.parseFloat(strHeight) * scale;
			
			final String attributeByName = obj.getAttribute(G_ID);
			final int gid = attributeByName == null ? -1 : Integer.parseInt(attributeByName);
		
			final List<TMXNode> children = obj.getChild(PROPERTIES);
			
			if(children.isEmpty())
			{
				final TMXObjectRectangle point = new TMXObjectRectangle(id, xPos, yPos, width, height, objName, type, gid,(byte)0);
				objectTileRects.add(point);
			}
			else if(children != null && !children.isEmpty())
			{
				final List<TMXNode> props = children.get(0).getChild(PROPERTY);

				if(props != null && !props.isEmpty())
				{
					final String layer = props.stream().filter(prop -> prop.getAttribute(NAME).equalsIgnoreCase(LAYER2)).findFirst().map(prop -> prop.getAttribute(VALUE)).orElse(null);
	
					final byte byteLayer = layer == null ? 0 : Byte.parseByte(layer);
	
					final TMXObjectRectangle point = new TMXObjectRectangle(id, xPos, yPos, width, height, objName, type, gid,byteLayer);
					objectTileRects.add(point);
				}
				else
				{
					final TMXObjectRectangle point = new TMXObjectRectangle(id, xPos, yPos, width, height, objName, type, gid,(byte)0);
					objectTileRects.add(point);
				}
			}
		});

		return objectTileRects;
	}
}