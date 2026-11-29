package br.com.ajf.tiledmap.dom.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public final class TiledMapGenericWriter 
{
	public TiledMapGenericWriter()
	{
		
	}

	public <T> boolean writer(T object, String filePath)
	{
		try (final ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(new File(filePath))))
		{
			stream.writeObject(object);
			
			return true;
		}
		catch(IOException exception)
		{
			return false;
		}
	}
}