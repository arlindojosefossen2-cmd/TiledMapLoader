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

public final class IntTileManager implements Serializable
{
	private static final long serialVersionUID = -3907579373896732153L;

	private final List<ITile> tiles;
	private final Map<Integer, int[][]> datas;
	private final List<TiledImageLayerParser> imageLayers = new ArrayList<>();
	
	public IntTileManager(TiledMap map)
	{
		this(map.getTilesets(),map.getLayers(),map.getImagelayers());
	}
	
	public IntTileManager(final List<TiledTileSet> tilesets,List<TiledLayer> layers)
	{
		this.tiles = new ArrayList<>();
		this.datas = new HashMap<>();
		tilesets.stream().map(TiledTileSetParser::new).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TiledLayerDataParser tldp = new TiledLayerDataParser();
			final int[][] data = tldp.parseDataToIntDoubleArray(layer);
			this.datas.put(Integer.parseInt(layer.getAttribute("id")), data);
		});
	}
	
	public IntTileManager(final List<TiledTileSet> tilesets,List<TiledLayer> layers,List<TiledImageLayer> imageLayers)
	{
		this.tiles = new ArrayList<>();
		this.datas = new HashMap<>();
		
		tilesets.stream().map(TiledTileSetParser::new).forEach(tsp -> this.tiles.addAll(tsp.getTiles()));
		
		layers.forEach(layer -> 
		{
			final TiledLayerDataParser tldp = new TiledLayerDataParser();
			final int[][] data = tldp.parseDataToIntDoubleArray(layer);
			this.datas.put(Integer.parseInt(layer.getAttribute("id")), data);
		});
		
		imageLayers.stream().map(TiledImageLayerParser::new).forEach(tilp -> this.imageLayers.add(tilp));
	}
	
	public void update(float delta)
	{
		for (int i = 0; i < this.tiles.size(); i++)
		{
			if(this.tiles.get(i) instanceof TileAnimated)
			{
				((TileAnimated)this.tiles.get(i)).update(delta);
			}
		}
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
	
	public List<TiledImageLayerParser> getImagelayer()
	{
		return this.imageLayers;
	}

	public List<ITile> getTiles()
	{
		return tiles;
	}

	public Map<Integer, int[][]> getDatas()
	{
		return datas;
	}
}