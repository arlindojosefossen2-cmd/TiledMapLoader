package br.com.ajf.tiledmap.parser;

import java.io.Serializable;
import java.util.Objects;

import br.com.ajf.tiledmap.dom.TiledImageLayer;

/**
 * The Class TiledImageLayerParser.
 *
 * <p>Class used to parse the all elements in the imagelayer tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledImageLayerParser implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 4883339246128465526L;
	
	/** The image. */
	private final TiledImageParser image;
	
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
	 * Instantiates a new tiled image layer parser.
	 *
	 * @param imageLayers the image layers
	 */
	public TiledImageLayerParser(TiledImageLayer imageLayers)
	{
		this.image = new TiledImageParser(imageLayers);
		
		String aux = imageLayers.getAttributeByName("id");
		
		this.id = Integer.parseInt(aux);
	
		aux = imageLayers.getAttributeByName("offsetx");
		
		this.offsetx = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("offsety");
		
		this.offsety = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("parallaxx");
		
		this.parallaxx = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("parallaxy");
		
		this.parallaxy = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("repeatx");
		
		this.repeatx = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("repeaty");
		
		this.repeaty = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("name");
		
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
		return "TiledImageLayerParser [image=" + image + ",\nid=" + id + ", offsetx=" + offsetx + ", offsety=" + offsety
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
		return Objects.hash(Integer.valueOf(id), image, name, Float.valueOf(offsetx), Float.valueOf(offsety),
				Float.valueOf(parallaxx), Float.valueOf(parallaxy), Float.valueOf(repeatx), Float.valueOf(repeaty));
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
	public TiledImageParser getImage()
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