package br.com.ajf.tilemaploader.tmx;

import java.io.Serializable;

/**
 * The Interface TMXMapLoader.
 * 
 * @author Arlindo Jose Fossem
 * @version 1.2v
 * @since 1.5v
 * {@link Serializable}
 */
public interface TMXMapLoader extends Serializable
{
	/**
	 * Load.
	 *
	 * @param resourceFilePath the resource file path
	 * @return the TMX map
	 */
	TMXMap load(String resourceFilePath);
	
	/**
	 * Load.
	 *
	 * @param mapClass the map class
	 * @param resourceFilePath the resource file path
	 * @return the TMX map
	 */
	TMXMap load(Class<TMXMap> mapClass,String resourceFilePath);
}