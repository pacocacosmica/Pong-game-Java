package pong;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

public class Game extends Canvas implements Runnable,KeyListener{

	
		
		public static int WIDTH = 150; /* Window size Width */
		public static int HEIGHT = 150; /* Window size Height */
		public static int SCALE = 3;
		
		public BufferedImage background = new BufferedImage(WIDTH,HEIGHT,BufferedImage.TYPE_INT_RGB);
		
		public static player player;
		public static Opponent enemy; 
		public static Ball ball;
		
		public Game() {
			this.setPreferredSize(new Dimension(WIDTH,HEIGHT));
			this.addKeyListener(this);
			player = new player(140,140);
			enemy = new Opponent(140,0);
			ball = new Ball(100,100);
		}
		public static void main(String[] args) {
		Game game = new Game();
		JFrame frame = new JFrame("Pong by Leo");
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(game);
		frame.pack();
		frame.setVisible(true);
		frame.setLocationRelativeTo(null);
		
		new Thread(game).start();
	}
		
		public void tick() {
			player.tick();
			enemy.tick();
			ball.tick();
			
		}
	public void render() {
		BufferStrategy bs = this.getBufferStrategy();
		if(bs == null) {
			this.createBufferStrategy(3);
			return;
		}
		Graphics g = background.getGraphics();
		g.setColor(Color.black);
		g.fillRect(0,0, WIDTH, HEIGHT);
		player.render(g);
		enemy.render(g);
		ball.render(g);
		
		g = bs.getDrawGraphics();
		g.drawImage(background, 0, 0, WIDTH, HEIGHT, null);
		
		bs.show();
	}
	
	@Override
	public void run() {
		while(true) {
			tick();
			render();
			try {
				Thread.sleep(1000/60);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	
		
	}
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_RIGHT) {
			player.right = true;
		}
		else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
			player.left = true;
		}
		
	}
	@Override
	public void keyReleased(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_RIGHT) {
			player.right = false;
		}
	else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
		player.left = false;
	}
	}

	
}
