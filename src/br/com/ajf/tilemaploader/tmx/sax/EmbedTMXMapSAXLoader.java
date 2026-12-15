package br.com.ajf.tilemaploader.tmx.sax;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.SAXException;

import br.com.ajf.tilemaploader.tmx.TMXMap;
import br.com.ajf.tilemaploader.tmx.TMXMapLoader;
import br.com.ajf.tilemaploader.tmx.utils.TMXNode;

/**
 * The Class EmbedTMXMapSAXLoader.
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link TMXMapLoader}
 */
public final class EmbedTMXMapSAXLoader implements TMXMapLoader
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 4182909164616964925L;

	/**
	 * Instantiates a new embed TMX map SAX loader.
	 */
	public EmbedTMXMapSAXLoader()
	{
		
	}
	
	/**
	 * Load.
	 *
	 * @param resourceFilePath the resource file path
	 * @return the TMX map
	 */
	@Override
	public TMXMap load(String resourceFilePath) 
	{
		try
		{
			final SAXParser parser = SAXParserFactory.newInstance().newSAXParser();
			final TMXMapSAXHandler tmxHandler = new TMXMapSAXHandler();
			parser.parse(getClass().getResource(resourceFilePath).getFile(), tmxHandler);
			return new TMXMap(tmxHandler.getTMXMapNode());
		} 
		catch (ParserConfigurationException | SAXException | IOException | 
			   SecurityException | IllegalArgumentException e)
		{
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * Load.
	 *
	 * @param mapClass the map class
	 * @param resourceFilePath the resource file path
	 * @return the TMX map
	 */
	@Override
	public TMXMap load(Class<TMXMap> mapClass, String resourceFilePath)
	{
		try
		{
			final SAXParser parser = SAXParserFactory.newInstance().newSAXParser();
			final TMXMapSAXHandler tmxHandler = new TMXMapSAXHandler();
			parser.parse(getClass().getResource(resourceFilePath).getFile(), tmxHandler);
			final Constructor<TMXMap> mapConstructor = mapClass.getDeclaredConstructor(TMXNode.class);
			return mapConstructor.newInstance(tmxHandler.getTMXMapNode());
		} 
		catch (ParserConfigurationException | SAXException | IOException | 
			   NoSuchMethodException | SecurityException | InstantiationException |
			   IllegalAccessException | IllegalArgumentException | InvocationTargetException e)
		{
			e.printStackTrace();
			return null;
		}
	}
}