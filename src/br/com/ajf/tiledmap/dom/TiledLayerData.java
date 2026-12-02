package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.Objects;

/**
 * The Class TiledLayerData.
 * <p>Used to Create a new TiledLayerData from tmx file.
 * <br>Contains all data and attributes of the data tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledLayerData implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -8007146842061770206L;
	
	/** The encoding. */
	private String encoding;
	
	/** The data. */
	private String data;

	/**
	 * Instantiates a new tiled layer data.
	 */
	public TiledLayerData()
	{
	
	}

	/**
	 * Instantiates a new tiled layer data.
	 *
	 * @param encoding the encoding
	 * @param data the data
	 */
	public TiledLayerData(String encoding, String data)
	{
		this.encoding = encoding;
		this.data = data;
	}
	
	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(data, encoding);
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "TiledLayerData [encoding=" + encoding + ",\ndata=" + data + "]\n";
	}

	/**
	 * Gets the encoding.
	 *
	 * @return the encoding
	 */
	public String getEncoding()
	{
		return encoding;
	}

	/**
	 * Sets the encoding.
	 *
	 * @param encoding the new encoding
	 */
	public void setEncoding(String encoding)
	{
		this.encoding = encoding;
	}

	/**
	 * Gets the data.
	 *
	 * @return the data
	 */
	public String getData()
	{
		return data;
	}

	/**
	 * Sets the data.
	 *
	 * @param data the new data
	 */
	public void setData(String data)
	{
		this.data = data;
	}
}