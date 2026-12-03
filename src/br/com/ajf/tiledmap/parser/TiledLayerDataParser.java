package br.com.ajf.tiledmap.parser;

import java.io.Serializable;

import br.com.ajf.tiledmap.dom.TiledLayer;

import static br.com.ajf.tiledmap.utils.TiledMapConstants.WIDTH;
import static br.com.ajf.tiledmap.utils.TiledMapConstants.HEIGHT;

/**
 * The Class TiledLayerDataParser.
 * 
 * <p>Class used to parse the all elements in the data tag</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TiledLayerDataParser implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 191906464004726190L;

	/**
	 * Instantiates a new tiled layer data parser.
	 */
	public TiledLayerDataParser()
	{
		
	}
	
	/**
	 * Parses the data to int double array.
	 *
	 * @param layer the layer
	 * @return the int[][]
	 */
	public int[][] parseDataToIntDoubleArray(TiledLayer layer)
	{
		final int columns = Integer.parseInt(layer.getAttribute(WIDTH));
		final int rows = Integer.parseInt(layer.getAttribute(HEIGHT));
		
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
	
	/**
	 * Parses the data to short double array.
	 *
	 * @param layer the layer
	 * @return the short[][]
	 */
	public short[][] parseDataToShortDoubleArray(TiledLayer layer)
	{
		final int columns = Integer.parseInt(layer.getAttribute(WIDTH));
		final int rows = Integer.parseInt(layer.getAttribute(HEIGHT));
		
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
	
	/**
	 * Parses the data to byte double array.
	 *
	 * @param layer the layer
	 * @return the byte[][]
	 */
	public byte[][] parseDataToByteDoubleArray(TiledLayer layer)
	{
		final int columns = Integer.parseInt(layer.getAttribute(WIDTH));
		final int rows = Integer.parseInt(layer.getAttribute(HEIGHT));
		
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