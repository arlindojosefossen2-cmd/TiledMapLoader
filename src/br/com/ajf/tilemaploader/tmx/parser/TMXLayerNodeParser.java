package br.com.ajf.tilemaploader.tmx.parser;

import static br.com.ajf.tilemaploader.tmx.utils.TMXConstants.*;

import java.io.Serializable;

import br.com.ajf.tilemaploader.tmx.utils.TMXNode;

/**
 * The Class TMXLayerNodeParser.
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXLayerNodeParser implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 7690625138435584239L;
	
	/**
	 * Instantiates a new TMX layer node parser.
	 */
	public TMXLayerNodeParser()
	{
		
	}
	
	/**
	 * Parses the data to byte matrix.
	 * <P>Get the TMXNode that contains the later and use the TMXNode#get(String) method 
	 * to get the data and call the #TMXNode#getTextContent() method and convert this String to byte[][] matrix.</p>
	 *
	 * @param layer the layer.<p>this layer is a TMXNode {@link TMXNode} Object used to Parse the tmx File.</p>
	 * @return the byte[][]
	 */
	public byte[][] parseDataToByteMatrix(TMXNode layer)
	{
		final int columns = Integer.parseInt(layer.getAttribute(WIDTH));
		final int rows = Integer.parseInt(layer.getAttribute(HEIGHT));
		
		final String textContent = layer.getChild(DATA).get(0).getTextContent();
		
		if(textContent == null)
		{
			return null;
		}
		
		final String[] data = textContent.replace(TARGET_SPACE, REPLACEMENT).replace(TARGET_SPACE,REPLACEMENT).replace(TARGET, REPLACEMENT).split(REGEX_SPLIT_SEMI_COLUMN);
		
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
	
	/**
	 * Parses the data to short matrix.
	 *
	 * @param layer the layer
	 * @return the short[][]
	 */
	public short[][] parseDataToShortMatrix(TMXNode layer)
	{
		final int columns = Integer.parseInt(layer.getAttribute(WIDTH));
		final int rows = Integer.parseInt(layer.getAttribute(HEIGHT));
		
		final String textContent = layer.getChild(DATA).get(0).getTextContent();
		
		if(textContent == null)
		{
			return null;
		}
		
		final String[] data = textContent.replace(TARGET_SPACE, REPLACEMENT).replace(TARGET, REPLACEMENT).split(REGEX_SPLIT_SEMI_COLUMN);
		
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
	 * Parses the data to int matrix.
	 *
	 * @param layer the layer
	 * @return the int[][]
	 */
	public int[][] parseDataToIntMatrix(TMXNode layer)
	{
		final int columns = Integer.parseInt(layer.getAttribute(WIDTH));
		final int rows = Integer.parseInt(layer.getAttribute(HEIGHT));
		
		final String textContent = layer.getChild(DATA).get(0).getTextContent();
		
		if(textContent == null)
		{
			return null;
		}
		
		final String[] data = textContent.replace(TARGET_SPACE, REPLACEMENT).replace(TARGET, REPLACEMENT).split(REGEX_SPLIT_SEMI_COLUMN);
		
		final int[][] datadoubleArray = new int[rows][columns];
		
		int index = 0;
		
		for (int[] aDatadoubleArray : datadoubleArray)
		{
			for (int column = 0; column < aDatadoubleArray.length; column++)
			{
				System.out.print(data[index]);
				aDatadoubleArray[column] = Integer.parseInt(data[index++]);
			}
			System.out.println();
		}
		
		return datadoubleArray;
	}
}