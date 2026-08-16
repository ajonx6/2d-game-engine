package com.curaxu.game;

import javax.swing.*;
import java.awt.*;

public class GameWindow {
	private final JFrame frame;
	private final Canvas canvas;

	public GameWindow(String title, int width, int height) {
		canvas = new Canvas();
		canvas.setPreferredSize(new Dimension(width, height));
		canvas.setIgnoreRepaint(true);
		canvas.setFocusable(true);
		canvas.requestFocus();

		frame = new JFrame(title);
		frame.setUndecorated(true);
		frame.add(canvas);
		frame.pack();
		frame.setSize(width, height);
		frame.setResizable(false);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}

	public JFrame getFrame() {
		return frame;
	}

	public Canvas getCanvas() {
		return canvas;
	}

	public void setTitle(String title) {
		frame.setTitle(title);
	}
}