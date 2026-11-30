package br.com.ajf.tiledmap.utils;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.Serializable;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public final class TiledImageUtils implements Serializable
{
	private static final long serialVersionUID = -4076213731173792768L;

	private TiledImageUtils()
	{
		
	}
	
	public static Image loadImage(String attributeByName)
	{
		return new ImageIcon(TiledImageUtils.class.getResource(attributeByName)).getImage();
	}
	
	public static Image scaleImage(Image img,float scale)
	{
		final ImageIcon scaledImg = new ImageIcon(img);
		return scaledImg.getImage().getScaledInstance((int)(scale*img.getWidth(null)), (int)(scale*img.getHeight(null)), Image.SCALE_DEFAULT);
	}
	
	
	public static Image[] cropImage(Image img,int rows,int cols)
	{
		final Image[] imgs = new BufferedImage[rows*cols];
		
		final int sizeW = img.getWidth(null)/cols;
		final int sizeH = img.getHeight(null)/rows;
		
		for (int i = 0; i < rows; i++)
		{
			for (int j = 0; j < cols; j++)
			{
				imgs[j + i*cols] = ((BufferedImage) img).getSubimage(j*sizeW, i*sizeH, sizeW, sizeH); 
			}
		}
	return imgs;
	}

	public static BufferedImage loadBufferedImage(String attributeByName)
	{
		try
		{
			return ImageIO.read(TiledImageUtils.class.getResourceAsStream(attributeByName));
		} 
		catch (IOException e)
		{
			e.printStackTrace();
			return null;
		}
	}
	
	public static BufferedImage scaleBufferedImage(BufferedImage imageToScale,float scale)
	{
		BufferedImage img = null;
		
		final int width = imageToScale.getWidth();
		final int height = imageToScale.getHeight();
		
		final int targetWidth = (int) (width*scale);
		final int targetHeight = (int) (height*scale);
		
		if(width < targetWidth || height < targetHeight)
		{
			img = scaledImageUp(imageToScale, targetWidth, targetHeight);
		}
		else
		{
			img = scaledImageDown(imageToScale, targetWidth, targetHeight,width, height);
		}
		
		return img;
	}
	
	public static BufferedImage scaleBufferedImage(BufferedImage imageToScale,int targetWidth,int targetHeight)
	{
		BufferedImage img = null;
		
		final int w = imageToScale.getWidth();
		final int h = imageToScale.getHeight();
		
		if(w < targetWidth || h < targetHeight)
		{
			img = scaledImageUp(imageToScale, targetWidth, targetHeight);
		}
		else
		{
			img = scaledImageDown(imageToScale, targetWidth, targetHeight, w, h);
		}
		
		return img;
	}
	
	private static BufferedImage scaledImageDown(BufferedImage imageToScale, int targetWidth, int targetHeight, int w,int h)
	{
		BufferedImage img;
		Graphics2D g;
		
		do 
		{
			w /= 2;
			
			if( w < targetWidth )
			{
				w = targetWidth;
			}
			
			h /= 2;
			
			if( h < targetHeight )
			{
				h = targetHeight;
			}
			
			img = new BufferedImage( w, h, BufferedImage.TYPE_INT_ARGB );	
			g = img.createGraphics();
			g.drawImage( imageToScale, 0, 0, w, h, null );
			g.dispose();
			imageToScale = img;
			
		} while( w != targetWidth || h != targetHeight );
		return img;
	}

	private static BufferedImage scaledImageUp(BufferedImage imageToScale, int targetWidth, int targetHeight)
	{
		final BufferedImage img = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);
		final Graphics2D g = img.createGraphics();
		g.drawImage(imageToScale, 0, 0, img.getWidth(), img.getHeight(), null);
		g.dispose();
		return img;
	}
	
	public static BufferedImage[] cropBufferedImage(BufferedImage img,int rows,int cols)
	{
		final BufferedImage[] imgs = new BufferedImage[rows*cols];
		
		final int sizeW = img.getWidth()/cols;
		final int sizeH = img.getHeight()/rows;
		
		for (int i = 0; i < rows; i++)
		{
			for (int j = 0; j < cols; j++)
			{
				imgs[j + i*cols] = img.getSubimage(j*sizeW, i*sizeH, sizeW, sizeH); 
			}
		}
	return imgs;
	}
}