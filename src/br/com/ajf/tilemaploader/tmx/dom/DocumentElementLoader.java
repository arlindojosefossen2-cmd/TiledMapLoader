package br.com.ajf.tilemaploader.tmx.dom;

import java.io.IOException;
import java.io.Serializable;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/**
 * The Class EmbedTMXMapDOMLoader.
 * 
 * <p>Used to Load a xml or a tmx file</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class DocumentElementLoader implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 3631471104557314073L;

	/**
	 * Instantiates a new embed tiled map loader.
	 */
	public DocumentElementLoader()
	{
		
	}
	
	/**
	 * Gets the element root.
	 *
	 * @param tmxResourceFilePath the tmx resource file path
	 * @return the element root
	 * @throws SAXException the SAX exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ParserConfigurationException the parser configuration exception
	 */
	public Element getElementRoot(String tmxResourceFilePath) throws SAXException, IOException, ParserConfigurationException
	{
		final Document document = DocumentBuilderFactory.newInstance()
				.newDocumentBuilder().parse(new InputSource(this.getClass()
				.getResourceAsStream(tmxResourceFilePath)));
		document.normalize();
		return document.getDocumentElement();
	}
}