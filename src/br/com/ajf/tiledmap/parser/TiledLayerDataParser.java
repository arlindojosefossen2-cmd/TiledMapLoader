package br.com.ajf.tiledmap.parser;

import java.io.Serializable;

import br.com.ajf.tiledmap.dom.TiledLayer;

public final class TiledLayerDataParser implements Serializable
{
	private static final long serialVersionUID = 191906464004726190L;

	public TiledLayerDataParser()
	{
		
	}
	
	public int[][] parseDataToIntDoubleArray(TiledLayer layer)
	{
		final int columns = Integer.parseInt(layer.getAttribute("width"));
		final int rows = Integer.parseInt(layer.getAttribute("height"));
		
		final String[] data = layer.getData().getData().replaceAll("\n", "").split(",");
		
		final int[][] datadoubleArray = new int[rows][columns];
		
		int index = 0;
		
		for (int[] aDatadoubleArray : datadoubleArray)
		{
			for (int column = 0; column < aDatadoubleArray.length; column++)
			{
				aDatadoubleArray[column] = Integer.parseInt(data[index++]);
			}
		}
		
		return datadoubleArray;
	}
	
	public short[][] parseDataToShortDoubleArray(TiledLayer layer)
	{
		final int columns = Integer.parseInt(layer.getAttribute("width"));
		final int rows = Integer.parseInt(layer.getAttribute("height"));
		
		final String[] data = layer.getData().getData().replaceAll("\n", "").split(",");
		
		final short[][] datadoubleArray = new short[rows][columns];
		
		int index = 0;
		
		for (short[] aDatadoubleArray : datadoubleArray)
		{
			for (int column = 0; column < aDatadoubleArray.length; column++)
			{
				aDatadoubleArray[column] = Short.parseShort(data[index++]);
			}
		}
		
		return datadoubleArray;
	}
	
	public byte[][] parseDataToByteDoubleArray(TiledLayer layer)
	{
		final int columns = Integer.parseInt(layer.getAttribute("width"));
		final int rows = Integer.parseInt(layer.getAttribute("height"));
		
		final String[] data = layer.getData().getData().replaceAll("\n", "").split(",");
		
		final byte[][] datadoubleArray = new byte[rows][columns];
		
		int index = 0;
		
		for (byte[] aDatadoubleArray : datadoubleArray)
		{
			for (int column = 0; column < aDatadoubleArray.length; column++)
			{
				aDatadoubleArray[column] = Byte.parseByte(data[index++]);
			}
		}
		
		return datadoubleArray;
	}
}