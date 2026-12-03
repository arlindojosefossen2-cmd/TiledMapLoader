package br.com.ajf.tiledmap.tiles;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import br.com.ajf.tiledmap.dom.TiledImageLayer;
import br.com.ajf.tiledmap.dom.TiledLayer;
import br.com.ajf.tiledmap.dom.TiledMap;
import br.com.ajf.tiledmap.dom.TiledTileSet;

import br.com.ajf.tiledmap.parser.TiledImageLayerParser;
import br.com.ajf.tiledmap.parser.TiledLayerDataParser;
import br.com.ajf.tiledmap.parser.TiledTileSetParser;

/**
 * The Class ByteTileManager.
 * 
 * <p>Class that parse all TiledMap basic elements: 
 * <br>a list of ITile of all tile tag,
 * a map of all data tag,a list of all imagelayer</p>
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class ByteTileManager implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 5043363083039590749L;
	
	/** The tiles. */
	private final List<ITile> tiles;
	
	/** The datas. */
	private final List<byte[][]> datas;
	
	/** The image layers. */
	private final List<TiledImageLayerParser> imageLayers = new ArrayList<>();
	
	/**
	 * Instantiates a new byte tile manager.
	 *
	 * @param map the map
	 */
	public ByteTileManager(TiledMap map)
	{
		this(map.getTilesets(),map.getLayers(),map.getImagelayers());
	}
	
	/**
	 * Instantiates a new byte tile manager.
	 *
	 * @param map the map
	 * @param scale the scale factor for tileset
	 */
	public ByteTileManager(TiledMap map,float scale)
	{
		this(map.getTilesets(),map.getLayers(),map.getImagelayers(),scale);
	}
	
	/**
	 * Instantiates a new byte tile manager.
	 *
	 * @param tilesets the tilesets
	 * @param layers the layers
	 */
	public ByteTileManager(final List<TiledTileSet> tilesets,List<TiledLayer> layers)
	{
		this.tiles = new ArrayList<>();
		this.datas = new ArrayList<>();
		tilesets.stream().map(TiledTileSetParser::new).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TiledLayerDataParser tldp = new TiledLayerDataParser();
			final byte[][] data = tldp.parseDataToByteDoubleArray(layer);
			this.datas.add(data);
		});
	}
	/**
	 * Instantiates a new byte tile manager.
	 *
	 * @param tilesets the tilesets
	 * @param layers the layers
	 * @param scale the factor of scale for tilesets
	 */
	public ByteTileManager(final List<TiledTileSet> tilesets,List<TiledLayer> layers,float scale)
	{
		this.tiles = new ArrayList<>();
		this.datas = new ArrayList<>();
		tilesets.stream().map(ts -> new TiledTileSetParser(ts, scale)).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TiledLayerDataParser tldp = new TiledLayerDataParser();
			final byte[][] data = tldp.parseDataToByteDoubleArray(layer);
			this.datas.add(data);
		});
	}
	/**
	 * Instantiates a new byte tile manager.
	 *
	 * @param tilesets the tilesets
	 * @param layers the layers
	 * @param imageLayers the image layers
	 */
	public ByteTileManager(final List<TiledTileSet> tilesets,List<TiledLayer> layers,List<TiledImageLayer> imageLayers)
	{
		this.tiles = new ArrayList<>();
		this.datas = new ArrayList<>();
		tilesets.stream().map(TiledTileSetParser::new).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TiledLayerDataParser tldp = new TiledLayerDataParser();
			final byte[][] data = tldp.parseDataToByteDoubleArray(layer);
			this.datas.add(data);
		});
		
		imageLayers.stream().map(TiledImageLayerParser::new).forEach(tilp -> this.imageLayers.add(tilp));
	}
	
	/**
	 * Instantiates a new byte tile manager.
	 *
	 * @param tilesets the tilesets
	 * @param layers the layers
	 * @param imageLayers the image layers
	 * @param scale the scale factor for tilesets
	 */
	public ByteTileManager(final List<TiledTileSet> tilesets,List<TiledLayer> layers,List<TiledImageLayer> imageLayers,float scale)
	{
		this.tiles = new ArrayList<>();
		this.datas = new ArrayList<>();
		
		tilesets.stream().map(ts -> new TiledTileSetParser(ts, scale)).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TiledLayerDataParser tldp = new TiledLayerDataParser();
			final byte[][] data = tldp.parseDataToByteDoubleArray(layer);
			this.datas.add(data);
		});
		
		imageLayers.stream().map(TiledImageLayerParser::new).forEach(tilp -> this.imageLayers.add(tilp));
	}
	
	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "ByteTileManager [tiles=" + tiles + ",\ndatas=" + datas + ",\nimageLayers=" + imageLayers + "]\n";
	}

	/**
	 * Hash code.
	 *
	 * @return the int
	 */
	@Override
	public int hashCode()
	{
		return Objects.hash(datas, imageLayers, tiles);
	}

	/**
	 * Gets the image layers.
	 *
	 * @return the image layers
	 */
	public List<TiledImageLayerParser> getImageLayers()
	{
		return imageLayers;
	}

	/**
	 * Gets the tiles.
	 *
	 * @return the tiles
	 */
	public List<ITile> getTiles()
	{
		return tiles;
	}

	/**
	 * Gets the datas.
	 *
	 * @return the datas
	 */
	public List<byte[][]> getDatas()
	{
		return datas;
	}

	/**
	 * Creates the tiled map render.
	 *
	 * @return the byte tiled map render
	 */
	public ByteTiledMapRender createTiledMapRender()
	{
		return new ByteTiledMapRender(this);
	}
}