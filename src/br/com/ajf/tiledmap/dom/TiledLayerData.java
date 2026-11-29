package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.Objects;

public final class TiledLayerData implements Serializable
{
	private static final long serialVersionUID = -8007146842061770206L;
	
	private String encoding;
	
	private String data;

	public TiledLayerData()
	{
	
	}

	public TiledLayerData(String encoding, String data)
	{
		this.encoding = encoding;
		this.data = data;
	}
	
	@Override
	public int hashCode()
	{
		return Objects.hash(data, encoding);
	}

	@Override
	public String toString()
	{
		return "TiledLayerData [encoding=" + encoding + ",\ndata=" + data + "]\n";
	}

	public String getEncoding()
	{
		return encoding;
	}

	public void setEncoding(String encoding)
	{
		this.encoding = encoding;
	}

	public String getData()
	{
		return data;
	}

	public void setData(String data)
	{
		this.data = data;
	}
}