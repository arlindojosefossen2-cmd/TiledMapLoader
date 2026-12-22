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
 * The Class EmbedTMXMapSAXMapStackLoader.
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link TMXMapLoader}
 */
public final class EmbedTMXMapSAXMapStackLoader implements TMXMapLoader
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -2929530793910233126L;

	/**
	 * Instantiates a new embed TMX map SAX map stack loader.
	 */
	public EmbedTMXMapSAXMapStackLoader()
	{

	}

	/**
	 * Load.
	 *
	 * @param fileName the file name
	 * @return the TMX map
	 */
	@Override
	public TMXMap load(String fileName)
	{
		try
		{
			final SAXParser parser = SAXParserFactory.newInstance().newSAXParser();
			final EmbedTMXMapSAXMapStackHandler tmxHandler = new EmbedTMXMapSAXMapStackHandler();
			parser.parse(getClass().getResource(fileName).getFile(), tmxHandler);
			return new TMXMap(tmxHandler.getDocumentElement());
		}
		catch (SAXException | ParserConfigurationException | IOException exception)
		{
			exception.printStackTrace();
			return null;
		}
	}

	/**
	 * Load.
	 *
	 * @param mapClass the map class
	 * @param fileName the file name
	 * @return the TMX map
	 */
	@Override
	public TMXMap load(Class<TMXMap> mapClass, String fileName)
	{
		try
		{
			final SAXParser parser = SAXParserFactory.newInstance().newSAXParser();
			final EmbedTMXMapSAXMapStackHandler tmxHandler = new EmbedTMXMapSAXMapStackHandler();
			parser.parse(getClass().getResource(fileName).getFile(), tmxHandler);
			final Constructor<TMXMap> mapConstructor = mapClass.getDeclaredConstructor(TMXNode.class);
			return mapConstructor.newInstance(tmxHandler.getDocumentElement());
		} 
		catch (SAXException | ParserConfigurationException | IOException | NoSuchMethodException | SecurityException | InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException exception)
		{
			exception.printStackTrace();
			return null;
		}
	}
}