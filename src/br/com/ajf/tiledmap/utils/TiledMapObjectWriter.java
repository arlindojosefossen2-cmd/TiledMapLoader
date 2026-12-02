package br.com.ajf.tiledmap.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import br.com.ajf.tiledmap.dom.TiledMap;

/**
 * The Class TiledMapObjectWriter.
 * <p>Used to Write a TiledMap as a Object file</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledMapObjectWriter implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -1945384735843043853L;

	/**
	 * Instantiates a new tiled map object writer.
	 */
	public TiledMapObjectWriter()
	{
		
	}

	/**
	 * Writer.
	 *
	 * @param map the map
	 * @param filePath the file path
	 * @return true, if successful
	 */
	public boolean writer(TiledMap map, String filePath)
	{
		try (final ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(new File(filePath))))
		{
			stream.writeObject(map);
			
			return true;
		}
		catch(IOException exception)
		{
			return false;
		}
	}
}