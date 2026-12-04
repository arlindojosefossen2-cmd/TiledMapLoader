package br.com.ajf.tiledmap.parser;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.com.ajf.tiledmap.dom.TiledObject;
import br.com.ajf.tiledmap.utils.TiledObjectTileRect;
import br.com.ajf.tiledmap.utils.TiledPoint;
import br.com.ajf.tiledmap.utils.TiledRectangle;
import br.com.ajf.tiledmap.utils.TiledTransition;

import static br.com.ajf.tiledmap.utils.TiledMapConstants.NAME;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.TYPE;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.TILE_ID;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.X_POS;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.Y_POS;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.WIDTH;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.HEIGHT;

/**
 * The Class TiledObjectParser.
 *
 * @author Arlindo Jose Fossem . Date: Dec 4, 2026.
 * @version 1.0v.
 * @since 1.5v.
 * {@link Serializable}
 */
public final class TiledObjectParser implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -7627110149064163059L;

	/**
	 * Instantiates a new tiled object parser.
	 */
	public TiledObjectParser()
	{
		
	}
	
	/**
	 * Parse to tiled object tile rect.
	 *
	 * @param objects the objects
	 * @param name the name
	 * @param scale the scale
	 * @return the list
	 */
	public List<TiledObjectTileRect> parseToTiledObjectTileRect(List<TiledObject> objects,String name,float scale)
	{
		final List<TiledObjectTileRect> objectTileRects = new ArrayList<>();
		
		objects.forEach(obj -> 
		{
			final String objName = obj.getAttributeByName(NAME);
			
			if(name.equals(objName))
			{
				final int id = Integer.parseInt(obj.getAttributeByName(TILE_ID));
				final float xPos = Float.parseFloat(obj.getAttributeByName(X_POS))*scale;
				final float yPos = Float.parseFloat(obj.getAttributeByName(Y_POS))*scale;
				final String  type = obj.getAttributeByName(TYPE);
				final float width = Float.parseFloat(obj.getAttributeByName(WIDTH))*scale;
				final float height = Float.parseFloat(obj.getAttributeByName(HEIGHT))*scale;
			
				final String attributeByName = obj.getAttributeByName("gid");
				final int gid = attributeByName == null ? -1 : Integer.parseInt(attributeByName);
				
				final TiledObjectTileRect point = new TiledObjectTileRect(id, xPos, yPos,width,height, objName, type,gid);
				objectTileRects.add(point);
			}
		});
		
		return objectTileRects;
	}
	
	/**
	 * Parse to tiled transition.
	 *
	 * @param objects the objects
	 * @param name the name
	 * @param scale the scale
	 * @return the list
	 */
	public List<TiledTransition> parseToTiledTransition(List<TiledObject> objects,String name,float scale)
	{
		final List<TiledTransition> transitions = new ArrayList<>();
		
		objects.forEach(obj -> 
		{
			final String objName = obj.getAttributeByName(NAME);
			
			if(name.equals(objName))
			{
				final int id = Integer.parseInt(obj.getAttributeByName(TILE_ID));
				final float xPos = Float.parseFloat(obj.getAttributeByName(X_POS))*scale;
				final float yPos = Float.parseFloat(obj.getAttributeByName(Y_POS))*scale;
				final String  type = obj.getAttributeByName(TYPE);
				final float width = Float.parseFloat(obj.getAttributeByName(WIDTH))*scale;
				final float height = Float.parseFloat(obj.getAttributeByName(HEIGHT))*scale;
			
				final String value = obj.getProperty("layer").getValue();
				final int layer = value == null ? 0 : Integer.parseInt(value);
				
				final TiledTransition point = new TiledTransition(id, xPos, yPos,width,height, objName, type,layer);
				transitions.add(point);
			}
		});
		
		return transitions;
	}
	
	/**
	 * Parse to tiled rectangle.
	 *
	 * @param objects the objects
	 * @param name the name
	 * @param scale the scale
	 * @return the list
	 */
	public List<TiledRectangle> parseToTiledRectangle(List<TiledObject> objects,String name,float scale)
	{
		final List<TiledRectangle> rects = new ArrayList<>();
		
		objects.forEach(obj -> 
		{
			final String objName = obj.getAttributeByName(NAME);
			
			if(name.equals(objName))
			{
				final int id = Integer.parseInt(obj.getAttributeByName(TILE_ID));
				final float xPos = Float.parseFloat(obj.getAttributeByName(X_POS))*scale;
				final float yPos = Float.parseFloat(obj.getAttributeByName(Y_POS))*scale;
				final String  type = obj.getAttributeByName(TYPE);
				final float width = Float.parseFloat(obj.getAttributeByName(WIDTH))*scale;
				final float height = Float.parseFloat(obj.getAttributeByName(HEIGHT))*scale;
			
				final TiledRectangle point = new TiledRectangle(id, xPos, yPos,width,height, objName, type);
				rects.add(point);
			}
		});
		
		return rects;
	}

	/**
	 * Parse to tiled point.
	 *
	 * @param objects the objects
	 * @param name the name
	 * @param scale the scale
	 * @return the list
	 */
	public List<TiledPoint> parseToTiledPoint(List<TiledObject> objects,String name,float scale)
	{
		final List<TiledPoint> points = new ArrayList<>();
		
		objects.forEach(obj -> 
		{
			final String objName = obj.getAttributeByName(NAME);
			
			if(name.equals(objName))
			{
				final int id = Integer.parseInt(obj.getAttributeByName(TILE_ID));
				final float xPos = Float.parseFloat(obj.getAttributeByName(X_POS))*scale;
				final float yPos = Float.parseFloat(obj.getAttributeByName(Y_POS))*scale;
				final String  type = obj.getAttributeByName(TYPE);
				
				final TiledPoint point = new TiledPoint(id, xPos, yPos, objName, type);
				points.add(point);
			}
		});
		
		return points;
	}
}