package br.com.ajf.tiledmap.dom;

import java.io.Serializable;
import java.util.Objects;

public final class TiledFrame implements Serializable
{
	private static final long serialVersionUID = -386904265110719411L;
	
	private String tileid;
	private String duration;
	
	public TiledFrame()
	{
		
	}

	public TiledFrame(String tileid, String duration)
	{
		
		this.setTileid(tileid);
		this.setDuration(duration);
	}
	
	@Override
	public String toString()
	{
		return "TiledAnimation [tileid=" + tileid + ", duration=" + duration + "]\n";
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(duration, tileid);
	}

	public String getTileid()
	{
		return tileid;
	}

	public void setTileid(String tileid)
	{
		this.tileid = tileid;
	}

	public String getDuration()
	{
		return duration;
	}

	public void setDuration(String duration)
	{
		this.duration = duration;
	}
}