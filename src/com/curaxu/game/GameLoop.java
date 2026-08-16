package com.curaxu.game;

public class GameLoop implements Runnable {
	private static final int FPS = 300;
	private static final double FRAME_TIME = 1.0 / FPS;

	private final Game game;
	private final GameRenderer renderer;

	private Thread thread;
	private boolean running = false;

	public GameLoop(Game game, GameRenderer renderer) {
		this.game = game;
		this.renderer = renderer;
	}

	public void start() {
		if (running) return;
		running = true;
		thread = new Thread(this, "GameLoop");
		thread.start();
	}

	@Override
	public void run() {
		running = true;

		long start = System.nanoTime();
		long previous = start;
		double accumulator = 0.0;

		int ticks = 0, frames = 0;
		long counter = start;

		while (running) {
			long current = System.nanoTime();
			double elapsed = (current - previous) / 1000000000.0;
			previous = current;
			elapsed = Math.min(elapsed, 0.25);
			accumulator += elapsed;

			while (accumulator >= FRAME_TIME) {
				game.update(FRAME_TIME);

				accumulator -= FRAME_TIME;
				ticks++;
			}

			renderer.render(game.getLevel(), game.getLevel().getCameraManager().getCamera());
			frames++;

			if (current - counter >= 1000000000.0) {
				frames = 0;
				ticks = 0;
				counter = current;
			}

			Thread.yield();
		}
	}
}