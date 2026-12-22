package br.com.ajf.tilemaploader.tmx.sax;

import static br.com.ajf.tilemaploader.tmx.utils.TMXConstants.*;

import java.io.IOException;
import java.io.Serializable;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import br.com.ajf.tilemaploader.tmx.utils.TMXNode;

/**
 * The Class TMXMapSAXHandler.
 * 
 * <p>When Tileset not embed need change the file name to resource file path.</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v {@link DefaultHandler} {@link Serializable}
 */
public final class TMXMapSAXHandler extends DefaultHandler implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 8263047452891931139L;

	/** The builder. */
	private StringBuilder builder;

	/** The map root node. */
	private TMXNode mapRootNode;

	/** The item. */
	private TMXNode item;

	/** The properties. */
	private TMXNode properties;

	/** The property. */
	private TMXNode property;

	/** The data. */
	private TMXNode data;

	/** The image layer. */
	private TMXNode imageLayer;

	/** The layer. */
	private TMXNode layer;

	/** The object. */
	private TMXNode object;

	/** The objectgroup. */
	private TMXNode objectgroup;

	/** The tileset. */
	private TMXNode tileset;

	/** The tile. */
	private TMXNode tile;

	/** The animation. */
	private TMXNode animation;

	/** The frame. */
	private TMXNode frame;

	/** The image. */
	private TMXNode image;

	/** The open item. */
	private boolean openItem;

	/** The open property. */
	private boolean openProperty;

	/** The open properties. */
	private boolean openProperties;

	/** The open animation. */
	private boolean openAnimation;

	/** The open image. */
	private boolean openImage;

	/** The open object. */
	private boolean openObject;

	/** The open object group. */
	private boolean openObjectGroup;

	/** The open layer. */
	private boolean openLayer;

	/** The open image layer. */
	private boolean openImageLayer;

	/** The open tileset. */
	private boolean openTileset;

	/** The open tiles. */
	private boolean openTiles;

	/**
	 * Instantiates a new TMX map SAX handler.
	 */
	public TMXMapSAXHandler()
	{

	}

	/**
	 * Start document.
	 *
	 * @throws SAXException the SAX exception
	 */
	@Override
	public void startDocument() throws SAXException
	{
		mapRootNode = new TMXNode();
	}

	/**
	 * End document.
	 *
	 * @throws SAXException the SAX exception
	 */
	@Override
	public void endDocument() throws SAXException
	{
		System.gc();
	}

	/**
	 * Start element.
	 *
	 * @param uri        the uri
	 * @param localName  the local name
	 * @param qName      the q name
	 * @param attributes the attributes
	 * @throws SAXException the SAX exception
	 */
	@Override
	public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException
	{
		if (MAP.equalsIgnoreCase(qName))
		{
			setAttributes(mapRootNode, qName, attributes);
		}

		if (ITEM.equalsIgnoreCase(qName))
		{
			openItem = true;
			item = new TMXNode();
			setAttributes(item, qName, attributes);
		}

		if (PROPERTY.equalsIgnoreCase(qName))
		{
			openProperty = true;
			property = new TMXNode();
			setAttributes(property, qName, attributes);
		}

		if (PROPERTIES.equalsIgnoreCase(qName))
		{
			openProperties = true;
			properties = new TMXNode();
			setAttributes(properties, qName, attributes);
		}

		if (IMAGE.equalsIgnoreCase(qName))
		{
			image = new TMXNode();
			setAttributes(image, qName, attributes);
			openImage = true;
		}

		if (IMAGE_LAYER.equalsIgnoreCase(qName))
		{
			imageLayer = new TMXNode();
			setAttributes(imageLayer, qName, attributes);
			openImageLayer = true;
		}

		if (DATA.equalsIgnoreCase(qName))
		{
			data = new TMXNode();
			setAttributes(data, qName, attributes);
			builder = new StringBuilder();
		}

		if (LAYER.equalsIgnoreCase(qName))
		{
			layer = new TMXNode();
			setAttributes(layer, qName, attributes);
			openLayer = true;
		}

		if (OBJECT.equalsIgnoreCase(qName))
		{
			object = new TMXNode();
			setAttributes(object, qName, attributes);
			openObject = true;
		}

		if (OBJECT_GROUP.equalsIgnoreCase(qName))
		{
			objectgroup = new TMXNode();
			setAttributes(objectgroup, qName, attributes);
			openObjectGroup = true;
		}

		if (FRAME.equalsIgnoreCase(qName))
		{
			frame = new TMXNode();
			setAttributes(frame, qName, attributes);
		}

		if (ANIMATION.equalsIgnoreCase(qName))
		{
			animation = new TMXNode();
			setAttributes(animation, qName, attributes);
			openAnimation = true;
		}

		if (TILE.equalsIgnoreCase(qName))
		{
			tile = new TMXNode();
			setAttributes(tile, qName, attributes);
			openTiles = true;
		}

		if (!TILESET.equalsIgnoreCase(qName))
		{
			return;
		}

		tileset = new TMXNode();
		setAttributes(tileset, qName, attributes);
		final String source = tileset.getAttribute(SOURCE);

		if (source != null)
		{
			try
			{
				tileset = loadTileSet(source);
			} 
			catch (ParserConfigurationException | SAXException | IOException e)
			{
				e.printStackTrace();
			}
		}

		openTileset = true;
	}

	/**
	 * Load tile set.
	 *
	 * @param source the source
	 * @return the TMX node
	 * @throws ParserConfigurationException the parser configuration exception
	 * @throws SAXException the SAX exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	private TMXNode loadTileSet(String source) throws ParserConfigurationException, SAXException, IOException
	{
		final SAXParser parser = SAXParserFactory.newInstance().newSAXParser();
		final EmbedTMXMapSAXMapStackHandler handler = new EmbedTMXMapSAXMapStackHandler();
		parser.parse(getClass().getResourceAsStream(source), handler);
		return handler.getDocumentElement();
	}

	/**
	 * End element.
	 *
	 * @param uri       the uri
	 * @param localName the local name
	 * @param qName     the q name
	 * @throws SAXException the SAX exception
	 */
	@Override
	public void endElement(String uri, String localName, String qName) throws SAXException
	{
		if (openProperties && !openImageLayer && !openLayer && !openObject && !openObjectGroup && !openTiles
				&& !openTileset)
		{
			mapRootNode.addChild(properties);
			openProperties = false;
		}

		if (ITEM.equalsIgnoreCase(qName) && openItem)
		{
			property.addChild(item);
			openItem = false;
		}

		if (PROPERTY.equalsIgnoreCase(qName) && openProperty)
		{
			properties.addChild(property);
			openProperty = false;
		}

		if (IMAGE_LAYER.equalsIgnoreCase(qName))
		{
			if (openImage)
			{
				imageLayer.addChild(image);
				openImage = false;
			}

			if (openProperties)
			{
				imageLayer.addChild(properties);
				openProperties = false;
			}
			mapRootNode.addChild(imageLayer);
			openImageLayer = false;
		}

		if (DATA.equalsIgnoreCase(qName))
		{
			setTextContent(data, builder);
		}

		if (LAYER.equalsIgnoreCase(qName))
		{
			if (openProperties)
			{
				layer.addChild(properties);
				openProperties = false;
			}

			layer.addChild(data);
			mapRootNode.addChild(layer);
			openLayer = false;
		}

		if (OBJECT.equalsIgnoreCase(qName))
		{
			if (openProperties)
			{
				object.addChild(properties);
				openProperties = false;
			}

			objectgroup.addChild(object);
			openObject = false;
		}

		if (OBJECT_GROUP.equalsIgnoreCase(qName))
		{
			if (openProperties)
			{
				objectgroup.addChild(properties);
				openProperties = false;
			}

			mapRootNode.addChild(objectgroup);
			openObjectGroup = true;
		}

		if (FRAME.equalsIgnoreCase(qName))
		{
			animation.addChild(frame);
		}

		if (ANIMATION.equalsIgnoreCase(qName) && openAnimation)
		{
			tile.addChild(animation);
			openAnimation = false;
		}

		if (TILE.equalsIgnoreCase(qName))
		{
			if (openProperties)
			{
				tile.addChild(properties);
				openProperties = false;
			}

			tileset.addChild(tile);
			openTiles = true;
		}

		if (!TILESET.equalsIgnoreCase(qName))
		{
			return;
		}

		if (openImage)
		{
			tileset.addChild(image);
			openImage = false;
		}

		mapRootNode.addChild(tileset);
		openTileset = false;
	}

	/**
	 * Sets the text content.
	 *
	 * @param node    the node
	 * @param builder the builder
	 */
	private static void setTextContent(TMXNode node, StringBuilder builder)
	{
		if (builder != null && !(builder.length() == 0))
		{
			node.setTextContent(builder.toString());
		}
	}

	/**
	 * Sets the attributes.
	 *
	 * @param node       the node
	 * @param qName      the q name
	 * @param attributes the attributes
	 */
	private static void setAttributes(TMXNode node, String qName, Attributes attributes)
	{
		node.setName(qName);

		for (int i = 0; i < attributes.getLength(); i++)
		{
			node.putAttribute(attributes.getQName(i), attributes.getValue(i));
		}
	}

	/**
	 * Characters.
	 *
	 * @param ch     the ch
	 * @param start  the start
	 * @param length the length
	 * @throws SAXException the SAX exception
	 */
	@Override
	public void characters(char[] ch, int start, int length) throws SAXException
	{
		if (builder == null)
		{
			return;
		}

		builder.append(new String(ch, start, length));
	}

	/**
	 * Gets the TMX map node.
	 *
	 * @return the TMX map node
	 */
	public TMXNode getTMXMapNode()
	{
		return mapRootNode;
	}
}