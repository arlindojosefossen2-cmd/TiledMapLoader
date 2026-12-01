package br.com.ajf.tiledmap.parser;

import java.io.Serializable;
import java.util.Objects;

import br.com.ajf.tiledmap.dom.TiledImageLayer;

public final class TiledImageLayerParser implements Serializable
{
	private static final long serialVersionUID = 4883339246128465526L;
	
	private final TiledImageParser image;
	
	private final int id;
	private final float offsetx;

	private final float offsety;
	private final float parallaxx;

	private final float parallaxy;
	private final float repeatx;

	private final float repeaty;
	private final String name;

	private final String clazz;
	
	public TiledImageLayerParser(TiledImageLayer imageLayers)
	{
		this.image = new TiledImageParser(imageLayers);
		
		String aux = imageLayers.getAttributeByName("id");
		
		this.id = Integer.parseInt(aux);
	
		aux = imageLayers.getAttributeByName("offsetx");
		
		this.offsetx = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("offsety");
		
		this.offsety = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("parallaxx");
		
		this.parallaxx = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("parallaxy");
		
		this.parallaxy = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("repeatx");
		
		this.repeatx = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("repeaty");
		
		this.repeaty = aux == null ? 0f : Float.parseFloat(aux);
		
		aux = imageLayers.getAttributeByName("name");
		
		this.name = aux;
		
		aux = imageLayers.getAttributeByName("class");
		
		this.clazz = aux;
	}

	@Override
	public String toString()
	{
		return "TiledImageLayerParser [image=" + image + ",\nid=" + id + ", offsetx=" + offsetx + ", offsety=" + offsety
				+ ", parallaxx=" + parallaxx + ", parallaxy=" + parallaxy + ", repeatx=" + repeatx + ", repeaty="
				+ repeaty + ", name=" + name + ", clazz=" + clazz + "]\n";
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(clazz, Integer.valueOf(id), image, name, Float.valueOf(offsetx), Float.valueOf(offsety),
				Float.valueOf(parallaxx), Float.valueOf(parallaxy), Float.valueOf(repeatx), Float.valueOf(repeaty));
	}

	public TiledImageParser getImage()
	{
		return image;
	}

	public int getId()
	{
		return id;
	}

	public float getOffsetx()
	{
		return offsetx;
	}

	public float getOffsety()
	{
		return offsety;
	}

	public float getParallaxx()
	{
		return parallaxx;
	}

	public float getParallaxy()
	{
		return parallaxy;
	}

	public float getRepeatx()
	{
		return repeatx;
	}

	public float getRepeaty()
	{
		return repeaty;
	}

	public String getName()
	{
		return name;
	}

	public String getClazz()
	{
		return clazz;
	}
}