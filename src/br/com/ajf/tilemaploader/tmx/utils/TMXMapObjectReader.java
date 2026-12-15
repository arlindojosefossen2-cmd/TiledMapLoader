package br.com.ajf.tilemaploader.tmx.utils;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Paths;

import br.com.ajf.tilemaploader.tmx.TMXMap;


/**
 * The Class TMXMapObjectReader.
 * 
 * <p>Used to Read a TMXMap from an Object file</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXMapObjectReader implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -8074672039617690537L;

	/**
	 * Instantiates a new tmx map object reader.
	 */
	public TMXMapObjectReader()
	{
	
	}

	/**
	 * Reader.
	 *
	 * @param filePath the file path
	 * @return the tiled map
	 */
	public TMXMap reader(String filePath)
	{
		try (final ObjectInputStream stream = new ObjectInputStream(Files.newInputStream(Paths.get(filePath))))
		{
			return (TMXMap) stream.readObject();
		}
		catch(IOException | ClassNotFoundException exception)
		{
			return null;
		}
	}
}