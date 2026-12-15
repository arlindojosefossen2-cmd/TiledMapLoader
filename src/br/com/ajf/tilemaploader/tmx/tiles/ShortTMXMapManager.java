package br.com.ajf.tilemaploader.tmx.tiles;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import br.com.ajf.tilemaploader.tmx.TMXMap;
import br.com.ajf.tilemaploader.tmx.parser.TMXImageLayerNodeParser;
import br.com.ajf.tilemaploader.tmx.parser.TMXLayerNodeParser;
import br.com.ajf.tilemaploader.tmx.parser.TMXTileSetParser;
import br.com.ajf.tilemaploader.tmx.utils.TMXNode;

/**
 * The Class ShortTMXMapManager.
 * 
 * <p>Class that parse all TiledMap basic elements: 
 * <br>a list of ITile of all tile tag,
 * a map of all data tag,a list of all imagelayer</p>
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public final class ShortTMXMapManager implements Serializable
{
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -3907579373896732153L;

	/** The tiles. */
	private final List<ITile> tiles;
	
	/** The datas. */
	private final List<short[][]> datas;
	
	/** The image layers. */
	private final List<TMXImageLayerNodeParser> imageLayers = new ArrayList<>();
	
	/**
	 * Instantiates a new int tile manager.
	 *
	 * @param tmxMap the map
	 */
	public ShortTMXMapManager(TMXMap tmxMap)
	{
		this(tmxMap.getTileSets(),tmxMap.getLayers(),tmxMap.getImageLayers());
	}
	
	/**
	 * Instantiates a new int tile manager.
	 *
	 * @param tmxMap the map
	 * @param scale the scale factor for tileset images
	 */
	public ShortTMXMapManager(TMXMap tmxMap,float scale)
	{
		this(tmxMap.getTileSets(),tmxMap.getLayers(),tmxMap.getImageLayers(),scale);
	}
	
	/**
	 * Instantiates a new int tile manager.
	 *
	 * @param tilesets the tilesets
	 * @param layers the layers
	 */
	public ShortTMXMapManager(final List<TMXNode> tilesets,List<TMXNode> layers)
	{
		this.tiles = new ArrayList<>();
		this.datas = new ArrayList<>();
		tilesets.stream().map(TMXTileSetParser::new).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TMXLayerNodeParser tldp = new TMXLayerNodeParser();
			final short[][] data = tldp.parseDataToShortMatrix(layer);
			this.datas.add(data);
		});
	}
	/**
	 * Instantiates a new int tile manager.
	 *
	 * @param tilesets the tilesets
	 * @param layers the layers
	 * @param scale the factor of scale for tilesets
	 */
	public ShortTMXMapManager(final List<TMXNode> tilesets,List<TMXNode> layers,float scale)
	{
		this.tiles = new ArrayList<>();
		this.datas = new ArrayList<>();
		tilesets.stream().map(ts -> new TMXTileSetParser(ts, scale)).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TMXLayerNodeParser tldp = new TMXLayerNodeParser();
			final short[][] data = tldp.parseDataToShortMatrix(layer);
			this.datas.add(data);
		});
	}
	/**
	 * Instantiates a new int tile manager.
	 *
	 * @param tilesets the tilesets
	 * @param layers the layers
	 * @param imageLayers the image layers
	 */
	public ShortTMXMapManager(final List<TMXNode> tilesets,List<TMXNode> layers,List<TMXNode> imageLayers)
	{
		this.tiles = new ArrayList<>();
		this.datas = new ArrayList<>();
		tilesets.stream().map(TMXTileSetParser::new).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TMXLayerNodeParser tldp = new TMXLayerNodeParser();
			final short[][] data = tldp.parseDataToShortMatrix(layer);
			this.datas.add(data);
		});
		
		imageLayers.stream().map(TMXImageLayerNodeParser::new).forEach(this.imageLayers::add);
	}
	
	/**
	 * Instantiates a new int tile manager.
	 *
	 * @param tilesets the tilesets
	 * @param layers the layers
	 * @param imageLayers the image layers
	 * @param scale the scale factor for tilesets
	 */
	public ShortTMXMapManager(final List<TMXNode> tilesets,List<TMXNode> layers,List<TMXNode> imageLayers,float scale)
	{
		this.tiles = new ArrayList<>();
		this.datas = new ArrayList<>();
		
		tilesets.stream().map(ts -> new TMXTileSetParser(ts, scale)).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TMXLayerNodeParser tldp = new TMXLayerNodeParser();
			final short[][] data = tldp.parseDataToShortMatrix(layer);
			this.datas.add(data);
		});
		
		imageLayers.stream().map(TMXImageLayerNodeParser::new).forEach(tli ->
		{
			tli.setRepeatx(scale);
			tli.setRepeaty(scale);
			this.imageLayers.add(tli);
		});
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString()
	{
		return "IntTMXMapManager [tiles=" + tiles + ",\ndatas=" + datas + ",\nimageLayers=" + imageLayers + "]\n";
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
	 * Gets the imagelayers.
	 *
	 * @return the imageLayers
	 */
	public List<TMXImageLayerNodeParser> getImageLayers()
	{
		return this.imageLayers;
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
	public List<short[][]> getDatas()
	{
		return datas;
	}
	
	/**
	 * Creates the tiled map render.
	 *
	 * @return the int tiled map render
	 */
	public ShortTMXMapRender createTiledMapRender()
	{
		return new ShortTMXMapRender(this);
	}
}