package br.com.ajf.tiledmap.parser;

import java.io.Serializable;
import java.util.Objects;

import br.com.ajf.tiledmap.dom.TiledImageLayer;

/**
 * The Class TiledImageLayerParser.
 * The Class TiledTileSetParser.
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
	private final float offsetx;

	/** The offsety. */
	private final float offsety;
	
	/** The parallaxx. */
	private final float parallaxx;

	/** The parallaxy. */
	private final float parallaxy;
	
	/** The repeatx. */
	private final float repeatx;

	/** The repeaty. */
	private final float repeaty;
	
	/** The name. */
	private final String name;

	/** The clazz. */
	private final String clazz;
	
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
		
		aux = imageLayers.getAttributeByName("class");
		
		this.clazz = aux;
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
				+ repeaty + ", name=" + name + ", clazz=" + clazz + "]\n";
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(clazz, Integer.valueOf(id), image, name, Float.valueOf(offsetx), Float.valueOf(offsety),
				Float.valueOf(parallaxx), Float.valueOf(parallaxy), Float.valueOf(repeatx), Float.valueOf(repeaty));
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

	/**
	 * Gets the clazz.
	 *
	 * @return the clazz
	 */
	public String getClazz()
	{
		return clazz;
	}
}