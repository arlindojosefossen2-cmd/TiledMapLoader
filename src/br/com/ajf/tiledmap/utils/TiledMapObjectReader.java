package br.com.ajf.tiledmap.utils;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Paths;

import br.com.ajf.tiledmap.dom.TiledMap;

/**
 * The Class TiledMapObjectReader.
 * <p>Used to Read a TileMap from an Object file</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledMapObjectReader implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -8074672039617690537L;

	/**
	 * Instantiates a new tiled map object reader.
	 */
	public TiledMapObjectReader()
	{
	
	}

	/**
	 * Reader.
	 *
	 * @param filePath the file path
	 * @return the tiled map
	 */
	public TiledMap reader(String filePath)
	{
		try (final ObjectInputStream stream = new ObjectInputStream(Files.newInputStream(Paths.get(filePath))))
		{
			return (TiledMap) stream.readObject();
		}
		catch(IOException | ClassNotFoundException exception)
		{
			return null;
		}
	}
}