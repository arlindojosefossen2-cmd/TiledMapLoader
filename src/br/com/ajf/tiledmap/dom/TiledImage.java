package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The Class TiledImage.
 * <p>Used to Create a new TiledImage from the tmx file
 * <br>with all attributes of the image tag.</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledImage implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -3466116459143445195L;
	
	/** The attributes. */
	private final Map<String, String> attributes = new HashMap<>();
	
	/**
	 * Instantiates a new tiled image.
	 */
	public TiledImage()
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

		sb.append("<image ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append("</image>\n");

		return sb.toString();
	}
	
	/**
	 * Gets the attribute by name.
	 *
	 * @param attributeName the attribute name
	 * @return the attribute by name
	 */
	public String getAttributeByName(String attributeName)
	{
		return this.attributes.get(attributeName);
	}
	
	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(attributes);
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
	 * Removes the attribute.
	 *
	 * @param key the key
	 */
	public void removeAttribute(String key)
	{
		this.attributes.remove(key);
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
}