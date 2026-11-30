package br.com.ajf.tiledmap.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import br.com.ajf.tiledmap.dom.TiledMap;

public final class TiledMapObjectWriter implements Serializable
{
	private static final long serialVersionUID = -1945384735843043853L;

	public TiledMapObjectWriter()
	{
		
	}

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