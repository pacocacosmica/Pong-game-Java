package pong;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

public class Ball {
	
	public double x,y;
	public int width,height;
	
	public double dx,dy;
	public double speed = 2.5;
	
	public Ball(int x,int y) {
		this.x = x;
		this.y = y;
		this.width = 5;
		this.height = 5;
		
		dx = new Random().nextGaussian();
		dy = new Random().nextGaussian();
	}

	public void tick() {
		
		
		x+=dx*speed;
		y+=dy*speed;
		
		
		
		if(x+(dx*speed) + width >= Game.WIDTH ){
			dx*=-1;
		}else if (x+(dx*speed)<0) {
			dx*=-1;
			
		}
		
		if(y >= Game.HEIGHT)
		{
			System.out.println("Enemy Point");
			new Game();
			return;
			//Enemy Point
		}else if(y < 0) {
			System.out.println("Player Point");
			new Game();
			return;
			//Player Point
		}
		
		
		
		Rectangle bounds = new Rectangle((int)(x+(dx*speed)),(int)(y+(dy*speed)),width,height);
		
		Rectangle boundsPlayer = new Rectangle(Game.player.x,Game.player.y,Game.player.width,Game.player.height);
		Rectangle boundsOpponent = new Rectangle((int)Game.enemy.x,(int)Game.enemy.y,Game.enemy.width,Game.player.height);
		
		if(bounds.intersects(boundsPlayer)) {
			dy*=-1;
		}else if(bounds.intersects(boundsOpponent)) {
			dy*=-1;
		
		}
		
		
		
		
	}

	public void render(Graphics g) {
		g.setColor(Color.white);
		g.fillRect((int)x,(int)y,width,height);
	}
		
	}


