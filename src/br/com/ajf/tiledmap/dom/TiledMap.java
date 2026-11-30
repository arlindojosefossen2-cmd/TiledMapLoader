package br.com.ajf.tiledmap.dom;

import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.ANIMATION;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.DATA;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.ENCODING;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.IMAGE;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.IMAGELAYER;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.ITEM;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.LAYER;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.NAME;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.OBJECT;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.OBJECTGROUP;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.PROPERTIES;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.PROPERTY;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.TILE;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.TILESET;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.TYPE;
import static br.com.ajf.tiledmap.dom.utils.TiledMapConstants.VALUE;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

public final class TiledMap implements Serializable
{
	private static final long serialVersionUID = -4665045726125178441L;

	private final Map<String, String> attributes = new HashMap<>();

	private final TiledProperties properties = new TiledProperties();

	private final List<TiledObjectGroup> groups = new ArrayList<>();

	private final List<TiledImageLayer> imagelayers = new ArrayList<>();
	
	private final List<TiledLayer> layers = new ArrayList<>();
	
	private final List<TiledTileSet> tilesets = new ArrayList<>();

	public TiledMap()
	{

	}

	public TiledMap(String tmxResorceFilePath)
	{
		try
		{
			load(tmxResorceFilePath);
		} 
		catch (SAXException | IOException | ParserConfigurationException e)
		{
			e.printStackTrace();
		}
	}

	public void load(String tmxResorceFilePath) throws SAXException, IOException, ParserConfigurationException
	{
		final Element root = getElementRoot(tmxResorceFilePath);

		getMapAttributes(root);

		final NodeList mapNodesList = root.getChildNodes();

		for (int k = 0; k < mapNodesList.getLength(); k++)
		{
			if (mapNodesList.item(k).getNodeType() == Node.ELEMENT_NODE)
			{
				if (PROPERTIES.equals(mapNodesList.item(k).getNodeName()))
				{
					getMapProperties(mapNodesList, k);
				}
				else if (OBJECTGROUP.equals(mapNodesList.item(k).getNodeName()))
				{
					getObjectGroups(mapNodesList, k);
				}
				else if (IMAGELAYER.equals(mapNodesList.item(k).getNodeName()))
				{
					getImageLayers(mapNodesList, k);
				}
				else if (LAYER.equals(mapNodesList.item(k).getNodeName()))
				{
					getLayers(mapNodesList,k);
				}
				else if (TILESET.equals(mapNodesList.item(k).getNodeName()))
				{
					getTileSets(mapNodesList, k);
				}
			}
		}
	}

	private void getTileSets(final NodeList mapNodesList, int k)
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
				if(TILE.equals(au.getNodeName()))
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

										final TiledProperty tiledProperty = new TiledProperty(e.getAttribute(NAME), e.getAttribute(
												TYPE), e.getAttribute(VALUE));

										final NodeList itensNodes = e.getElementsByTagName(ITEM);

										for (int jj = 0; jj < itensNodes.getLength(); jj++)
										{
											final Element item = (Element) itensNodes.item(jj);

											tiledProperty.addItem(getItem(item));
										}

										tile.addProperty(tiledProperty);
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
												e.getAttribute("tileid"),e.getAttribute("duration"));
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
		
		addTileSet(tileset);
	}

	public void addTileSet(final TiledTileSet tileset)
	{
		this.tilesets.add(tileset);
	}
	
	public void removeTileSet(final int tilesetIndex)
	{
		this.tilesets.remove(tilesetIndex);
	}
	
	public void removeTileSet(final TiledTileSet tileset)
	{
		this.tilesets.remove(tileset);
	}

	private void getLayers(NodeList mapNodesList, int k)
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

							final TiledProperty tiledProperty = new TiledProperty(e.getAttribute(NAME), e.getAttribute(
									TYPE), e.getAttribute(VALUE));

							final NodeList itensNodes = e.getElementsByTagName(ITEM);

							for (int j = 0; j < itensNodes.getLength(); j++)
							{
								final Element item = (Element) itensNodes.item(j);

								tiledProperty.addItem(getItem(item));
							}

							layer.addProperty(tiledProperty);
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
		
		addLayer(layer);
	}

	public void addLayer(final TiledLayer layer)
	{
		this.layers.add(layer);
	}
	
	public void removeLayer(final int layerIndex)
	{
		this.layers.remove(layerIndex);
	}
	
	public void removeLayer(final TiledLayer layer)
	{
		this.layers.remove(layer);
	}

	private void getImageLayers(final NodeList mapNodesList, int k)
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

							final TiledProperty tiledProperty = new TiledProperty(e.getAttribute(NAME), e.getAttribute(
									TYPE), e.getAttribute(VALUE));

							final NodeList itensNodes = e.getElementsByTagName(ITEM);

							for (int j = 0; j < itensNodes.getLength(); j++)
							{
								final Element item = (Element) itensNodes.item(j);

								tiledProperty.addItem(getItem(item));
							}

							imageLayer.addProperty(tiledProperty);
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

		addImageLayer(imageLayer);
	}

	private void getObjectGroups(final NodeList mapNodesList, int k)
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

						final TiledProperty tiledProperty = new TiledProperty(e.getAttribute(NAME), e.getAttribute(
								TYPE), e.getAttribute(VALUE));

						final NodeList itensNodes = e.getElementsByTagName(ITEM);

						for (int j = 0; j < itensNodes.getLength(); j++)
						{
							final Element item = (Element) itensNodes.item(j);

							tiledProperty.addItem(getItem(item));
						}

						g.addProperty(tiledProperty);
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

								final TiledProperty tiledProperty = new TiledProperty(e.getAttribute(NAME), e
										.getAttribute(TYPE), e.getAttribute(VALUE));

								final NodeList itensNodes = e.getElementsByTagName(ITEM);

								for (int j = 0; j < itensNodes.getLength(); j++)
								{
									final Element item = (Element) itensNodes.item(j);

									tiledProperty.addItem(getItem(item));
								}

								obj.addProperty(tiledProperty);
							}
						}
					}
				}

				g.addObject(obj);
			}
		}
		addObjectGroup(g);
	}

	private void getMapProperties(final NodeList mapNodesList, int k)
	{
		final NodeList property = (mapNodesList).item(k).getChildNodes();

		for (int i = 0; i < property.getLength(); i++)
		{
			final Node prop = property.item(i);

			if (prop.getNodeType() == Node.ELEMENT_NODE && PROPERTY.equals(prop.getNodeName()))
			{
				final Element e = (Element) prop;

				final TiledProperty tiledProperty = new TiledProperty(e.getAttribute(NAME), e.getAttribute(TYPE), e
						.getAttribute(VALUE));

				final NodeList itensNodes = e.getElementsByTagName(ITEM);

				for (int j = 0; j < itensNodes.getLength(); j++)
				{
					final Element item = (Element) itensNodes.item(j);

					tiledProperty.addItem(getItem(item));
				}
				addProperties(tiledProperty);
			}
		}
	}

	private void getMapAttributes(final Element root)
	{
		final NamedNodeMap nnm = root.getAttributes();

		for (int i = 0; i < nnm.getLength(); i++)
		{
			final Node node = nnm.item(i);

			if (node.getNodeType() == Node.ATTRIBUTE_NODE)
			{
				putAttribute(node);
			}
		}
	}

	public void addImageLayer(final TiledImageLayer imageLayer)
	{
		this.imagelayers.add(imageLayer);
	}
	
	public void removeImageLayer(final int imageLayerIndex)
	{
		this.imagelayers.remove(imageLayerIndex);
	}
	
	public void removeImageLayer(final TiledImageLayer imageLayer)
	{
		this.imagelayers.remove(imageLayer);
	}

	public void addObjectGroup(final TiledObjectGroup group)
	{
		this.groups.add(group);
	}
	
	public void removeObjectGroup(final int groupIndex)
	{
		this.groups.remove(groupIndex);
	}
	
	public void removeObjectGroup(final TiledObjectGroup group)
	{
		this.groups.remove(group);
	}

	public void addProperties(final TiledProperty tiledProperty)
	{
		this.properties.add(tiledProperty);
	}
	
	public void removeProperties(final int tiledPropertyIndex)
	{
		this.properties.remove(tiledPropertyIndex);
	}
	
	public void removeProperties(final TiledProperty tiledProperty)
	{
		this.properties.remove(tiledProperty);
	}

	private void putAttribute(final Node node)
	{
		this.putAttribute(node.getNodeName(), node.getNodeValue());
	}
	
	public void putAttribute(final String key,final String value)
	{
		this.attributes.put(key,value);
	}
	
	public void removeAttribute(final String key)
	{
		this.attributes.remove(key);
	}

	private Element getElementRoot(String tmxResorceFilePath) throws SAXException, IOException, ParserConfigurationException
	{
		final Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(this
				.getClass().getResourceAsStream(tmxResorceFilePath)));
		document.normalize();
		return document.getDocumentElement();
	}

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

	@Override
	public String toString()
	{
		final StringBuilder sb = new StringBuilder();

		sb.append("<map ");

		attributes.keySet().forEach(key -> sb.append(key).append("=").append(attributes.get(key)).append(" "));

		sb.append(">\n").append(properties.toString());

		for (int i = 0; i < this.tilesets.size(); i++)
		{
			sb.append(this.tilesets.get(i).toString());
		}
		
		for (int i = 0; i < this.groups.size(); i++)
		{
			sb.append(this.groups.get(i).toString());
		}

		for (int i = 0; i < this.imagelayers.size(); i++)
		{
			sb.append(this.imagelayers.get(i).toString());
		}
		
		for (int i = 0; i < this.layers.size(); i++)
		{
			sb.append(this.layers.get(i).toString());
		}

		sb.append("</map>\n");

		return sb.toString();
	}

	public Map<String, String> getAttributes()
	{
		return attributes;
	}

	public List<TiledImageLayer> getImagelayers()
	{
		return imagelayers;
	}

	public List<TiledLayer> getLayers()
	{
		return layers;
	}

	public List<TiledTileSet> getTilesets()
	{
		return tilesets;
	}
}