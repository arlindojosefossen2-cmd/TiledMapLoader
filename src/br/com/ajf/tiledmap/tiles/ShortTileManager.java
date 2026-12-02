package br.com.ajf.tiledmap.tiles;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import br.com.ajf.tiledmap.dom.TiledImageLayer;
import br.com.ajf.tiledmap.dom.TiledLayer;
import br.com.ajf.tiledmap.dom.TiledMap;
import br.com.ajf.tiledmap.dom.TiledTileSet;

import br.com.ajf.tiledmap.parser.TiledImageLayerParser;
import br.com.ajf.tiledmap.parser.TiledLayerDataParser;
import br.com.ajf.tiledmap.parser.TiledTileSetParser;

public final class ShortTileManager implements Serializable
{
	private static final long serialVersionUID = -2273767249602655694L;
	
	private final List<ITile> tiles;
	private final Map<Integer, short[][]> datas;
	private final List<TiledImageLayerParser> imageLayers = new ArrayList<>();
	
	public ShortTileManager(TiledMap map)
	{
		this(map.getTilesets(),map.getLayers(),map.getImagelayers());
	}
	
	public ShortTileManager(final List<TiledTileSet> tilesets,List<TiledLayer> layers)
	{
		this.tiles = new ArrayList<>();
		this.datas = new HashMap<>();
		tilesets.stream().map(TiledTileSetParser::new).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TiledLayerDataParser tldp = new TiledLayerDataParser();
			final short[][] data = tldp.parseDataToShortDoubleArray(layer);
			this.datas.put(Integer.parseInt(layer.getAttribute("id")), data);
		});
	}
	
	public ShortTileManager(final List<TiledTileSet> tilesets,List<TiledLayer> layers,List<TiledImageLayer> imageLayers)
	{
		this.tiles = new ArrayList<>();
		this.datas = new HashMap<>();
		tilesets.stream().map(TiledTileSetParser::new).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TiledLayerDataParser tldp = new TiledLayerDataParser();
			final short[][] data = tldp.parseDataToShortDoubleArray(layer);
			this.datas.put(Integer.parseInt(layer.getAttribute("id")), data);
		});
		
		imageLayers.stream().map(TiledImageLayerParser::new).forEach(tilp -> this.imageLayers.add(tilp));
	}

	@Override
	public String toString()
	{
		return "IntTileManager [tiles=" + tiles + ",\ndatas=" + datas + ",\nimageLayers=" + imageLayers + "]\n";
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(datas, imageLayers, tiles);
	}

	public List<TiledImageLayerParser> getImageLayers()
	{
		return imageLayers;
	}

	public List<ITile> getTiles()
	{
		return tiles;
	}

	public Map<Integer, short[][]> getDatas()
	{
		return datas;
	}
}