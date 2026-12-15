package br.com.ajf.tilemaploader.tmx.parser;

import static br.com.ajf.tilemaploader.tmx.utils.TMXConstants.*;

import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.Objects;

import br.com.ajf.tilemaploader.tmx.utils.TMXNode;

/**
 * The Class TMXImageLayerNodeParser.
 *
 * @author Arlindo Jose Fossem . Date: Dec 11, 2026.
 * @version 1.0v.
 * @since 1.5v.
 * {@link Serializable}
 */
public final class TMXImageLayerNodeParser implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 4883339246128465526L;
	
	/** The image. */
	private final BufferedImage image;
	
	/** The id. */
	private final int id;
	
	/** The offsetx. */
	private float offsetx;

	/** The offsety. */
	private float offsety;
	
	/** The parallaxx. */
	private float parallaxx;

	/** The parallaxy. */
	private float parallaxy;
	
	/** The repeatx. */
	private float repeatx;

	/** The repeaty. */
	private float repeaty;
	
	/** The name. */
	private String name;
	
	/**
	 * Instantiates a new TMX image layer node parser.
	 *
	 * @param imageLayer the image layer
	 */
	public TMXImageLayerNodeParser(TMXNode imageLayer)
	{
		this.image = new TMXImageNodeParser().parseToBufferedImage(
				imageLayer.getChild(IMAGE).get(0));
		
		String aux = imageLayer.getAttribute("id");
		
		this.id = Integer.parseInt(aux);
	
		aux = imageLayer.getAttribute("offsetx");
		
		this.offsetx = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayer.getAttribute("offsety");
		
		this.offsety = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayer.getAttribute("parallaxx");
		
		this.parallaxx = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayer.getAttribute("parallaxy");
		
		this.parallaxy = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayer.getAttribute("repeatx");
		
		this.repeatx = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayer.getAttribute("repeaty");
		
		this.repeaty = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayer.getAttribute("name");
		
		this.name = aux;
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TMXImageLayerNodeParser [image=" + image + ",\nid=" + id + ", offsetx=" + offsetx + ", offsety=" + offsety
				+ ", parallaxx=" + parallaxx + ", parallaxy=" + parallaxy + ", repeatx=" + repeatx + ", repeaty="
				+ repeaty + ", name=" + name + "]\n";
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(id, image, name, offsetx, offsety, parallaxx, parallaxy, repeatx, repeaty);
	}

	/**
	 * Sets the offsetx.
	 *
	 * @param offsetx the new offsetx
	 */
	public void setOffsetx(float offsetx)
	{
		this.offsetx = offsetx;
	}

	/**
	 * Sets the offsety.
	 *
	 * @param offsety the new offsety
	 */
	public void setOffsety(float offsety)
	{
		this.offsety = offsety;
	}

	/**
	 * Sets the parallaxx.
	 *
	 * @param parallaxx the new parallaxx
	 */
	public void setParallaxx(float parallaxx)
	{
		this.parallaxx = parallaxx;
	}

	/**
	 * Sets the parallaxy.
	 *
	 * @param parallaxy the new parallaxy
	 */
	public void setParallaxy(float parallaxy)
	{
		this.parallaxy = parallaxy;
	}

	/**
	 * Sets the repeatx.
	 *
	 * @param repeatx the new repeatx
	 */
	public void setRepeatx(float repeatx)
	{
		this.repeatx = repeatx;
	}

	/**
	 * Sets the repeaty.
	 *
	 * @param repeaty the new repeaty
	 */
	public void setRepeaty(float repeaty)
	{
		this.repeaty = repeaty;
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
	 * Gets the image.
	 *
	 * @return the image
	 */
	public BufferedImage getImage()
	{
		return image;
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public int getId()
	{
		return id;
	}

	/**
	 * Gets the offsetx.
	 *
	 * @return the offsetx
	 */
	public float getOffsetx()
	{
		return offsetx;
	}

	/**
	 * Gets the offsety.
	 *
	 * @return the offsety
	 */
	public float getOffsety()
	{
		return offsety;
	}

	/**
	 * Gets the parallaxx.
	 *
	 * @return the parallaxx
	 */
	public float getParallaxx()
	{
		return parallaxx;
	}

	/**
	 * Gets the parallaxy.
	 *
	 * @return the parallaxy
	 */
	public float getParallaxy()
	{
		return parallaxy;
	}

	/**
	 * Gets the repeatx.
	 *
	 * @return the repeatx
	 */
	public float getRepeatx()
	{
		return repeatx;
	}

	/**
	 * Gets the repeaty.
	 *
	 * @return the repeaty
	 */
	public float getRepeaty()
	{
		return repeaty;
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
}