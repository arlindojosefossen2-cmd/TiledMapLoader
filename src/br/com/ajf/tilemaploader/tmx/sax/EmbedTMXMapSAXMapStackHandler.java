package br.com.ajf.tilemaploader.tmx.sax;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import br.com.ajf.tilemaploader.tmx.utils.TMXNode;

/**
 * The Class EmbedTMXMapSAXMapStackHandler.
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link DefaultHandler}
 * {@link Serializable}
 */
public final class EmbedTMXMapSAXMapStackHandler extends DefaultHandler implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 568071280584456318L;

	/** The nodes. */
	private Map<String, TMXNode> nodes;
	
	/** The names. */
	private Stack<String> names;
	
	/** The builder. */
	private StringBuilder builder;

	/**
	 * Instantiates a new Embed TMX map SAX map stack handler.
	 */
	public EmbedTMXMapSAXMapStackHandler()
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
		nodes = new HashMap<>();
		names = new Stack<>();
		builder = new StringBuilder();
	}

	/**
	 * Start element.
	 *
	 * @param uri the uri
	 * @param localName the local name
	 * @param qName the q name
	 * @param attributes the attributes
	 * @throws SAXException the SAX exception
	 */
	@Override
	public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException
	{
		TMXNode node = nodes.get(qName);
		
		if (node != null)
		{
			return;
		}
		
		node = new TMXNode();
		node.setName(qName);
		
		for (int i = 0; i < attributes.getLength(); i++)
		{
			node.putAttribute(attributes.getQName(i), attributes.getValue(i));
		}
		
		names.add(qName);
		nodes.put(qName, node);
	}

	/**
	 * End element.
	 *
	 * @param uri the uri
	 * @param localName the local name
	 * @param qName the q name
	 * @throws SAXException the SAX exception
	 */
	@Override
	public void endElement(String uri, String localName, String qName) throws SAXException
	{
		final TMXNode node = nodes.get(qName);
		
		if (!(node != null && names.size() > 1 && nodes.size() > 1))
		{
			return;
		}
		
		final String name = names.pop();
		final String textContent = getTextContent();
		
		if(!(textContent.isEmpty() || textContent.isEmpty()) && node.getChildren().isEmpty())
		{
			node.setTextContent(textContent);
		}
		
		final TMXNode ant = nodes.get(names.peek());
		ant.addChild(node);
		nodes.remove(name);
	}

	/**
	 * Gets the text content.
	 *
	 * @return the text content
	 */
	private String getTextContent()
	{
		final String textContent = builder.toString();
		builder.delete(0, builder.length());
		builder.setLength(0);
		return textContent;
	}

	/**
	 * Characters.
	 *
	 * @param ch the ch
	 * @param start the start
	 * @param length the length
	 * @throws SAXException the SAX exception
	 */
	@Override
	public void characters(char[] ch, int start, int length) throws SAXException
	{	
		builder.append(new String(ch,start,length));
	}

	/**
	 * Gets the document element.
	 *
	 * @return the document element
	 */
	public TMXNode getDocumentElement()
	{
		if(names.size() == 1 && nodes.size() == 1)
		{
			return nodes.get(names.pop());
		}
		
		final TMXNode empty = new TMXNode();
		empty.setName("empty");
		empty.setTextContent("Empty TMXNode: check your code or your tmx file.");
		return empty;
	}
}