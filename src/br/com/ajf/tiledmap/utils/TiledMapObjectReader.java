package br.com.ajf.tiledmap.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

import br.com.ajf.tiledmap.dom.TiledMap;

public final class TiledMapObjectReader implements Serializable
{
	private static final long serialVersionUID = -8074672039617690537L;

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