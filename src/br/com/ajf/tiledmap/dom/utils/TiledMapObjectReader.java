package br.com.ajf.tiledmap.dom.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

import br.com.ajf.tiledmap.dom.TiledMap;

public final class TiledMapObjectReader
{
	public TiledMapObjectReader()
	{
	
	}

	public TiledMap reader(String filePath)
	{
		try (final ObjectInputStream stream = new ObjectInputStream(new FileInputStream((filePath))))
		{
			return (TiledMap) stream.readObject();
		}
		catch(IOException | ClassNotFoundException exception)
		{
			return null;
		}
	}
}