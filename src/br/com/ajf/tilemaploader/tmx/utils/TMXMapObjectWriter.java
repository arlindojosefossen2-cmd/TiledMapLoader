package br.com.ajf.tilemaploader.tmx.utils;

import java.io.File;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;

import br.com.ajf.tilemaploader.tmx.TMXMap;

/**
 * The Class TMXMapObjectWriter.
 * 
 * <p>Used to Write a TMXMap as an Object file</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXMapObjectWriter implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -1945384735843043853L;

	/**
	 * Instantiates a new tmx map object writer.
	 */
	public TMXMapObjectWriter()
	{
		
	}

	/**
	 * Writer.
	 *
	 * @param map the map
	 * @param filePath the file path
	 * @return true, if successful
	 */
	public boolean writer(TMXMap map, String filePath)
	{
		try (final ObjectOutputStream stream = new ObjectOutputStream(Files.newOutputStream(new File(filePath).toPath())))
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