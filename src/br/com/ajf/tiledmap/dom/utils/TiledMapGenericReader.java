package br.com.ajf.tiledmap.dom.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public final class TiledMapGenericReader
{
	public TiledMapGenericReader()
	{
	
	}

	@SuppressWarnings("unchecked")
	public <T> T reader(String filePath)
	{
		try (final ObjectInputStream stream = new ObjectInputStream(new FileInputStream((filePath))))
		{
			return (T) stream.readObject();
		}
		catch(IOException | ClassNotFoundException exception)
		{
			return null;
		}
	}
}
