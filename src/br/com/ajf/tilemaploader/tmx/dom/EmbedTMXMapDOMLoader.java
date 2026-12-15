package br.com.ajf.tilemaploader.tmx.dom;

import static br.com.ajf.tilemaploader.tmx.utils.TMXConstants.DATA;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import br.com.ajf.tilemaploader.tmx.TMXMap;
import br.com.ajf.tilemaploader.tmx.TMXMapLoader;
import br.com.ajf.tilemaploader.tmx.utils.TMXNode;

/**
 * The Class EmbedTMXMapDOMLoader.
 * 
 * <p>
 * Used to parse a tmx file to new TiledMap
 * </p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v 
 * {@link TMXMapLoader}
 */
public final class EmbedTMXMapDOMLoader implements TMXMapLoader
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 3631471104557314073L;

	/**
	 * Instantiates a new embed tmx map dom loader.
	 */
	public EmbedTMXMapDOMLoader()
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
			final Element root = new DocumentElementLoader().getElementRoot(resourceFilePath);

			final TMXNode mapNodeRoot = new TMXNode();

			mapNodeRoot.setName(root.getNodeName());

			final NamedNodeMap nm = root.getAttributes();

			for (int i = 0; i < nm.getLength(); i++)
			{
				mapNodeRoot.putAttribute(nm.item(i).getNodeName(), nm.item(i).getNodeValue());
			}

			if (root.hasChildNodes())
			{
				final NodeList mapChildren = root.getChildNodes();

				for (int i = 0; i < mapChildren.getLength(); i++)
				{
					if (mapChildren.item(i).getNodeType() == Node.ELEMENT_NODE)
					{
						mapNodeRoot.addChild(getChild((Element) mapChildren.item(i)));
					}
				}
			}

			return new TMXMap(mapNodeRoot);
		} 
		catch (SAXException | IOException | ParserConfigurationException e)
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
			final Element root = new DocumentElementLoader().getElementRoot(resourceFilePath);

			final TMXNode mapNodeRoot = new TMXNode();

			mapNodeRoot.setName(root.getNodeName());

			final NamedNodeMap nm = root.getAttributes();

			for (int i = 0; i < nm.getLength(); i++)
			{
				mapNodeRoot.putAttribute(nm.item(i).getNodeName(), nm.item(i).getNodeValue());
			}

			if (root.hasChildNodes())
			{
				final NodeList mapChildren = root.getChildNodes();

				for (int i = 0; i < mapChildren.getLength(); i++)
				{
					if (mapChildren.item(i).getNodeType() == Node.ELEMENT_NODE)
					{
						mapNodeRoot.addChild(getChild((Element) mapChildren.item(i)));
					}
				}
			}

			return mapClass.getDeclaredConstructor(TMXNode.class).newInstance(mapNodeRoot);
		} 
		catch (SAXException | IOException | ParserConfigurationException | InstantiationException
				| IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException
				| SecurityException e)
		{
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * Gets the child.
	 *
	 * @param item the item
	 * @return the child
	 */
	private TMXNode getChild(Element item)
	{
		final TMXNode child = new TMXNode();

		child.setName(item.getNodeName());

		final NamedNodeMap nm = item.getAttributes();

		for (int i = 0; i < nm.getLength(); i++)
		{
			child.putAttribute(nm.item(i).getNodeName(), nm.item(i).getNodeValue());
		}
		
		if(child.getName().equalsIgnoreCase(DATA))
		{
			child.setTextContent(item.getTextContent());
		}
		
		if(item.hasChildNodes())
		{
			final NodeList mapChildren = item.getChildNodes();
	
			for (int i = 0; i < mapChildren.getLength(); i++)
			{
				if (mapChildren.item(i).getNodeType() == Node.ELEMENT_NODE)
				{
					child.addChild(getChild((Element) mapChildren.item(i)));
				}
			}
		}
		
		return child;
	}
}