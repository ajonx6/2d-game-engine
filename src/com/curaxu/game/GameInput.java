package com.curaxu.game;

import java.awt.*;

public class GameInput {
	private final KeyInput keyboard;
	private final MouseInput mouse;

	public GameInput(Canvas canvas) {
		keyboard = new KeyInput();
		mouse = new MouseInput();

		canvas.addKeyListener(keyboard);
		canvas.addMouseListener(mouse);
		canvas.addMouseMotionListener(mouse);
		canvas.addMouseWheelListener(mouse);
	}

	public void update() {
		keyboard.update();
		mouse.update();
	}

	public boolean isKeyDown(int key) {
		return keyboard.isDown(key);
	}

	public boolean wasKeyPressed(int key) {
		return keyboard.wasPressed(key);
	}

}