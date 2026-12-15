package br.com.ajf.tilemaploader.tmx.utils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The Class TMXNode.
 * 
 * <p>Basic TMXNode to get the tags nodes of a tmx file</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class TMXNode implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -2664375093321310435L;
	
	/** The name. */
	private String name;
	
	/** The text content. */
	private String textContent;
	
	/** The attributes. */
	private final Map<String, String> attributes = new HashMap<>();
	
	/** The children. */
	private final List<TMXNode> children = new ArrayList<>();

	/**
	 * Instantiates a new TMX node.
	 */
	public TMXNode()
	{
		
	}

	/**
	 * Instantiates a new TMX node.
	 *
	 * @param name the name
	 */
	public TMXNode(String name)
	{
		
		this.name = name;
	}
	
	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		final StringBuilder builder = new StringBuilder();
		
		builder.append(String.format("<%s ", name));
		
		this.attributes.keySet()
			.forEach(key -> builder.append(key).append("=").append(this.attributes.get(key)).append(" "));
		
		builder.append(" >");
		
		if(textContent != null)
		{
			builder.append("\n").append(textContent).append("\n");
		}
	
		if(!children.isEmpty())
		{
			builder.append("\n");
			this.children.forEach(child -> builder.append(child.toString()));
			builder.append("\n");
		}
		
		builder.append(String.format("</%s>%n", name));
		
		return builder.toString();
	}
	
	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(attributes, children, name, textContent);
	}

	/**
	 * Equals.
	 *
	 * @param obj the obj
	 * @return true, if successful
	 */
	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
		{
			return true;
		}
		if (obj == null)
		{
			return false;
		}
		if (getClass() != obj.getClass())
		{
			return false;
		}
		
		final TMXNode other = (TMXNode) obj;
		
		return Objects.equals(attributes, other.attributes) && 
				Objects.equals(children, other.children) && 
				Objects.equals(name, other.name) && 
				Objects.equals(textContent, other.textContent);
	}

	/**
	 * Put attribute.
	 *
	 * @param key the key
	 * @param value the value
	 */
	public void putAttribute(String key,String value)
	{
		this.attributes.put(key, value);
	}
	
	/**
	 * Adds the child.
	 *
	 * @param child the child
	 */
	public void addChild(TMXNode child)
	{
		this.children.add(child);
	}
	
	/**
	 * Gets the child.
	 *
	 * @param name the name
	 * @return the child
	 */
	public List<TMXNode> getChild(String name)
	{
		final List<TMXNode> childrenNodes = new ArrayList<>();
		
		this.children
			.stream()
			.filter(node -> node.getName() != null && 
							node.getName().equalsIgnoreCase(name))
			.forEach(childrenNodes::add);
		
		return childrenNodes;
	}
	
	/**
	 * Gets the attribute.
	 *
	 * @param name the name
	 * @return the attribute
	 */
	public String getAttribute(String name)
	{
		return this.attributes.get(name);
	}

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName()
	{
		return this.name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name the new name
	 */
	public void setName(String name)
	{
		this.name = name;
	}

	/**
	 * Gets the text content.
	 *
	 * @return the text content
	 */
	public String getTextContent()
	{
		return this.textContent;
	}

	/**
	 * Sets the text content.
	 *
	 * @param textContent the new text content
	 */
	public void setTextContent(String textContent)
	{
		this.textContent = textContent;
	}

	/**
	 * Gets the children.
	 *
	 * @return the children
	 */
	public List<TMXNode> getChildren()
	{
		return this.children;
	}

	/**
	 * Gets the attributes.
	 *
	 * @return the attributes
	 */
	public Map<String, String> getAttributes()
	{
		return attributes;
	}
}