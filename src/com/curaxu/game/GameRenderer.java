package com.curaxu.game;

import com.curaxu.game.graphics.Screen;
import com.curaxu.game.graphics.text.CustomFont;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;

import java.awt.*;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

public class GameRenderer {
	private final GameWindow window;
	private final Screen screen;

	private final BufferedImage image;
	private final int[] pixels;

	public GameRenderer(GameWindow window) {
		CustomFont.init();

		this.window = window;
		this.screen = new Screen(Game.PIXEL_WIDTH, Game.PIXEL_HEIGHT);

		this.image = new BufferedImage(Game.PIXEL_WIDTH, Game.PIXEL_HEIGHT, BufferedImage.TYPE_INT_RGB);
		this.pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();

		window.getCanvas().createBufferStrategy(2);
	}

	public void update() {
		screen.update();
	}

	public void render(Level level, Camera camera) {
		screen.clear();
		level.render(screen, camera, Game.PIXEL_WIDTH, Game.PIXEL_HEIGHT);
		//hotbar.render(screen);
		//text.render(screen);
		//if (showInventory) inventory.render(screen);
		screen.renderAll();

		BufferStrategy bs = window.getCanvas().getBufferStrategy();
		Graphics g = bs.getDrawGraphics();
		int[] ps = screen.getPixels();
		System.arraycopy(ps, 0, pixels, 0, pixels.length);
		g.drawImage(image, 0, 0, Game.SCREEN_WIDTH, Game.SCREEN_HEIGHT, null);
		g.setColor(Color.WHITE);
		g.dispose();
		bs.show();
	}


}