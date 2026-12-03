package br.com.ajf.tiledmap.dom;

import static br.com.ajf.tiledmap.utils.TiledMapConstants.*;

import java.io.IOException;
import java.io.Serializable;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/**
 * The Class EmbebedTiledMapLoader.
 * 
 * <p>Used to Load a new TiledMap from tmx file</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class EmbebedTiledMapLoader implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 3631471104557314073L;

	/**
	 * Instantiates a new embebed tiled map loader.
	 */
	public EmbebedTiledMapLoader()
	{
		
	}
	
	/**
	 * Gets the element root.
	 *
	 * @param tmxResorceFilePath the tmx resorce file path
	 * @return the element root
	 * @throws SAXException the SAX exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ParserConfigurationException the parser configuration exception
	 */
	private Element getElementRoot(String tmxResorceFilePath) throws SAXException, IOException, ParserConfigurationException
	{
		final Document document = DocumentBuilderFactory.newInstance()
				.newDocumentBuilder().parse(new InputSource(this.getClass()
				.getResourceAsStream(tmxResorceFilePath)));
		document.normalize();
		return document.getDocumentElement();
	}
	
	/**
	 * Load.
	 *
	 * @param tmxResorceFilePath the tmx resorce file path
	 * @return the tiled map
	 * @throws SAXException the SAX exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ParserConfigurationException the parser configuration exception
	 */
	public TiledMap load(String tmxResorceFilePath) throws SAXException, IOException, ParserConfigurationException
	{
		final TiledMap map = new TiledMap();
		final Element root = getElementRoot(tmxResorceFilePath);

		getMapAttributes(map,root);

		final NodeList mapNodesList = root.getChildNodes();

		for (int k = 0; k < mapNodesList.getLength(); k++)
		{
			if (mapNodesList.item(k).getNodeType() == Node.ELEMENT_NODE)
			{
				if (PROPERTIES.equals(mapNodesList.item(k).getNodeName()))
				{
					getMapProperties(map,mapNodesList, k);
				}
				else if (OBJECTGROUP.equals(mapNodesList.item(k).getNodeName()))
				{
					getObjectGroups(map,mapNodesList, k);
				}
				else if (IMAGELAYER.equals(mapNodesList.item(k).getNodeName()))
				{
					getImageLayers(map,mapNodesList, k);
				}
				else if (LAYER.equals(mapNodesList.item(k).getNodeName()))
				{
					getLayers(map,mapNodesList,k);
				}
				else if (TILESET.equals(mapNodesList.item(k).getNodeName()))
				{
					getTileSets(map,mapNodesList, k);
				}
			}
		}
		
		return map;
	}
	
	/**
	 * Load.
	 *
	 * @param clazz the class of the TiledMap
	 * @param tmxResorceFilePath the tmx resorce file path
	 * @return the tiled map
	 * @throws SAXException the SAX exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ParserConfigurationException the parser configuration exception
	 * @throws InstantiationException the instantiation exception
	 * @throws IllegalAccessException the illegal access exception
	 */
	public TiledMap load(Class<TiledMap> clazz,String tmxResorceFilePath) throws SAXException, IOException, ParserConfigurationException, InstantiationException, IllegalAccessException
	{
		final TiledMap map = clazz.newInstance();
		
		final Element root = getElementRoot(tmxResorceFilePath);

		getMapAttributes(map,root);

		final NodeList mapNodesList = root.getChildNodes();

		for (int k = 0; k < mapNodesList.getLength(); k++)
		{
			if (mapNodesList.item(k).getNodeType() == Node.ELEMENT_NODE)
			{
				if (PROPERTIES.equals(mapNodesList.item(k).getNodeName()))
				{
					getMapProperties(map,mapNodesList, k);
				}
				else if (OBJECTGROUP.equals(mapNodesList.item(k).getNodeName()))
				{
					getObjectGroups(map,mapNodesList, k);
				}
				else if (IMAGELAYER.equals(mapNodesList.item(k).getNodeName()))
				{
					getImageLayers(map,mapNodesList, k);
				}
				else if (LAYER.equals(mapNodesList.item(k).getNodeName()))
				{
					getLayers(map,mapNodesList,k);
				}
				else if (TILESET.equals(mapNodesList.item(k).getNodeName()))
				{
					getTileSets(map,mapNodesList, k);
				}
			}
		}
		
		return map;
	}
	
	/**
	 * Gets the tile sets.
	 *
	 * @param map the map
	 * @param mapNodesList the map nodes list
	 * @param k the k
	 */
	private void getTileSets(TiledMap map,final NodeList mapNodesList, int k)
	{
		final TiledTileSet tileset = new TiledTileSet();
		
		final Node node = mapNodesList.item(k);
		
		final NamedNodeMap nmi = node.getAttributes();

		for (int i = 0; i < nmi.getLength(); i++)
		{
			final Node nv = nmi.item(i);
			tileset.putAttribute(nv.getNodeName(), nv.getNodeValue());
		}
		
		final NodeList childs = node.getChildNodes();
		
		for (int i = 0; i < childs.getLength(); i++)
		{
			final Node au = childs.item(i);
			
			if (au.getNodeType() == Node.ELEMENT_NODE)
			{
				if(PROPERTIES.equals(au.getNodeName()))
				{
					final NodeList p = au.getChildNodes();

					for (int ii = 0; ii < p.getLength(); ii++)
					{
						final Node pn = p.item(ii);

						if (pn.getNodeType() == Node.ELEMENT_NODE && PROPERTY.equals(pn.getNodeName()))
						{
							final Element e = (Element) pn;
							tileset.addProperty(getProperty(e));
						}
					}
				}
				else if(TILE.equals(au.getNodeName()))
				{
					final NodeList child = au.getChildNodes();	
					final TiledTile tile = new TiledTile();
					
					final NamedNodeMap nmt = au.getAttributes();
					
					for (int t = 0; t < nmt.getLength(); t++)
					{
						tile.putAttribute(nmt.item(t).getNodeName(),
								nmt.item(t).getNodeValue());
					}
					
					for (int j = 0; j < child.getLength(); j++)
					{
						final Node no = child.item(j);

						if (no.getNodeType() == Node.ELEMENT_NODE)
						{
							if (PROPERTIES.equals(no.getNodeName()))
							{
								final NodeList p = no.getChildNodes();

								for (int ii = 0; ii < p.getLength(); ii++)
								{
									final Node pn = p.item(ii);

									if (pn.getNodeType() == Node.ELEMENT_NODE && PROPERTY.equals(pn.getNodeName()))
									{
										final Element e = (Element) pn;
										tile.addProperty(getProperty(e));
									}
								}
							}
							else if(ANIMATION.equals(no.getNodeName()))
							{
								final TiledAnimation animation = new TiledAnimation();
								final NodeList frameNodes = no.getChildNodes(); 
								
								for (int l = 0; l < frameNodes.getLength(); l++)
								{
									final Node n = frameNodes.item(l);
									
									if(n.getNodeType() == Node.ELEMENT_NODE)
									{
										final Element e = (Element)n;
										
										final TiledFrame frame = new TiledFrame(
												e.getAttribute(TILE_FRAME_ID),e.getAttribute(DURATION));
										animation.addFrame(frame);
									}
								}
								
								tile.addAnimation(animation);
							}
						}
					}
					tileset.addTile(tile);
				}
				else if(IMAGE.equals(au.getNodeName()))
				{
					final TiledImage image = new TiledImage();
					final NamedNodeMap nmm = au.getAttributes();

					for (int j = 0; j < nmm.getLength(); j++)
					{
						image.putAttribute(nmm.item(j).getNodeName(), nmm.item(j).getNodeValue());
					}

					tileset.addTiledImage(image);
				}
			}
		}
		
		map.addTileSet(tileset);
	}

	/**
	 * Gets the property.
	 *
	 * @param e the e
	 * @return the property
	 */
	private TiledProperty getProperty(final Element e)
	{
		final TiledProperty property = new TiledProperty(e.getAttribute(NAME), e.getAttribute(
				TYPE), e.getAttribute(VALUE));

		final NodeList itensNodes = e.getElementsByTagName(ITEM);

		for (int j = 0; j < itensNodes.getLength(); j++)
		{
			final Element item = (Element) itensNodes.item(j);

			property.addItem(getItem(item));
		}
		return property;
	}

	/**
	 * Gets the layers.
	 *
	 * @param map the map
	 * @param mapNodesList the map nodes list
	 * @param k the k
	 */
	private void getLayers(TiledMap map,NodeList mapNodesList, int k)
	{
		final TiledLayer layer = new TiledLayer();
		final Node node = mapNodesList.item(k);
		
		final NamedNodeMap nmi = node.getAttributes();

		for (int i = 0; i < nmi.getLength(); i++)
		{
			final Node nv = nmi.item(i);
			layer.putAttribute(nv.getNodeName(), nv.getNodeValue());
		}
		
		final NodeList childs = node.getChildNodes();
		
		for (int i = 0; i < childs.getLength(); i++)
		{
			final Node au = childs.item(i);

			if (au.getNodeType() == Node.ELEMENT_NODE)
			{
				if (PROPERTIES.equals(au.getNodeName()))
				{
					final NodeList p = au.getChildNodes();

					for (int ii = 0; ii < p.getLength(); ii++)
					{
						final Node pn = p.item(ii);

						if (pn.getNodeType() == Node.ELEMENT_NODE && PROPERTY.equals(pn.getNodeName()))
						{
							final Element e = (Element) pn;
							layer.addProperty(getProperty(e));
						}
					}
				}
				else if(DATA.equals(au.getNodeName()))
				{
					final TiledLayerData data = new TiledLayerData();
					final Element element = (Element)au;
					data.setEncoding(element.getAttribute(ENCODING));
					data.setData(element.getTextContent());
					layer.addData(data);
				}
			}
		}
		
		map.addLayer(layer);
	}

	/**
	 * Gets the image layers.
	 *
	 * @param map the map
	 * @param mapNodesList the map nodes list
	 * @param k the k
	 */
	private void getImageLayers(TiledMap map,final NodeList mapNodesList, int k)
	{
		final TiledImageLayer imageLayer = new TiledImageLayer();

		final Node node = mapNodesList.item(k);

		final NamedNodeMap nmi = node.getAttributes();

		for (int i = 0; i < nmi.getLength(); i++)
		{
			final Node nv = nmi.item(i);
			imageLayer.putAttribute(nv.getNodeName(), nv.getNodeValue());
		}

		final NodeList childs = node.getChildNodes();

		for (int i = 0; i < childs.getLength(); i++)
		{
			final Node au = childs.item(i);

			if (au.getNodeType() == Node.ELEMENT_NODE)
			{
				if (PROPERTIES.equals(au.getNodeName()))
				{
					final NodeList p = au.getChildNodes();

					for (int ii = 0; ii < p.getLength(); ii++)
					{
						final Node pn = p.item(ii);

						if (pn.getNodeType() == Node.ELEMENT_NODE && PROPERTY.equals(pn.getNodeName()))
						{
							final Element e = (Element) pn;
							imageLayer.addProperty(getProperty(e));
						}
					}
				}
				else if (IMAGE.equals(au.getNodeName()))
				{
					final TiledImage image = new TiledImage();
					final NamedNodeMap nmm = au.getAttributes();

					for (int j = 0; j < nmm.getLength(); j++)
					{
						image.putAttribute(nmm.item(j).getNodeName(), nmm.item(j).getNodeValue());
					}

					imageLayer.addTiledImage(image);
				}

			}
		}

		map.addImageLayer(imageLayer);
	}

	/**
	 * Gets the object groups.
	 *
	 * @param map the map
	 * @param mapNodesList the map nodes list
	 * @param k the k
	 */
	private void getObjectGroups(TiledMap map,final NodeList mapNodesList, int k)
	{
		final TiledObjectGroup g = new TiledObjectGroup();
		final Node og = mapNodesList.item(k);
		final NamedNodeMap nm = og.getAttributes();

		for (int i = 0; i < nm.getLength(); i++)
		{
			g.putAttribute(nm.item(i).getNodeName(), nm.item(i).getNodeValue());
		}

		final NodeList props = og.getChildNodes();

		for (int n = 0; n < props.getLength(); n++)
		{
			final Node prop = props.item(n);

			if (prop.getNodeType() == Node.ELEMENT_NODE && PROPERTIES.equals(prop.getNodeName()))
			{
				final NodeList p = prop.getChildNodes();

				for (int i = 0; i < p.getLength(); i++)
				{
					final Node pn = p.item(i);

					if (pn.getNodeType() == Node.ELEMENT_NODE && PROPERTY.equals(pn.getNodeName()))
					{
						final Element e = (Element) pn;
						g.addProperty(getProperty(e));
					}
				}
			} 
			else if (prop.getNodeType() == Node.ELEMENT_NODE && OBJECT.equals(prop.getNodeName()))
			{
				final NamedNodeMap nmo = prop.getAttributes();
				final TiledObject obj = new TiledObject();

				for (int i = 0; i < nmo.getLength(); i++)
				{
					obj.putAttribute(nmo.item(i).getNodeName(), nmo.item(i).getNodeValue());
				}

				final NodeList properties = prop.getChildNodes();

				for (int i = 0; i < properties.getLength(); i++)
				{
					final Node propso = properties.item(i);

					if (propso.getNodeType() == Node.ELEMENT_NODE && PROPERTIES.equals(propso.getNodeName()))
					{
						final NodeList p = propso.getChildNodes();

						for (int ii = 0; ii < p.getLength(); ii++)
						{
							final Node pn = p.item(ii);

							if (pn.getNodeType() == Node.ELEMENT_NODE && PROPERTY.equals(pn.getNodeName()))
							{
								final Element e = (Element) pn;
								obj.addProperty(getProperty(e));
							}
						}
					}
				}

				g.addObject(obj);
			}
		}
		map.addObjectGroup(g);
	}

	/**
	 * Gets the map properties.
	 *
	 * @param map the map
	 * @param mapNodesList the map nodes list
	 * @param k the k
	 */
	private void getMapProperties(TiledMap map,final NodeList mapNodesList, int k)
	{
		final NodeList property = (mapNodesList).item(k).getChildNodes();

		for (int i = 0; i < property.getLength(); i++)
		{
			final Node prop = property.item(i);

			if (prop.getNodeType() == Node.ELEMENT_NODE && PROPERTY.equals(prop.getNodeName()))
			{
				final Element e = (Element) prop;
				map.addProperties(getProperty(e));
			}
		}
	}

	/**
	 * Gets the map attributes.
	 *
	 * @param map the map
	 * @param root the root
	 */
	private void getMapAttributes(TiledMap map,final Element root)
	{
		final NamedNodeMap nnm = root.getAttributes();

		for (int i = 0; i < nnm.getLength(); i++)
		{
			final Node node = nnm.item(i);

			if (node.getNodeType() == Node.ATTRIBUTE_NODE)
			{
				map.putAttribute(node.getNodeName(),node.getNodeValue());
			}
		}
	}
	
	/**
	 * Gets the item.
	 *
	 * @param item the item
	 * @return the item
	 */
	private TiledItem getItem(final Element item)
	{
		if (item == null || item.getNodeType() != Node.ELEMENT_NODE)
		{
			return null;
		}

		final TiledItem item2 = new TiledItem(item.getAttribute(TYPE), item.getAttribute(VALUE));

		final NodeList l = item.getChildNodes();

		for (int i = 0; i < l.getLength(); i++)
		{
			final Node item3 = l.item(i);
			if (item3.getNodeType() == Node.ELEMENT_NODE && item3.getNodeName() != null && item3.getNodeValue() != null)
			{
				item2.addItem(getItem((Element) l));
			}
		}
		return item2;
	}
}