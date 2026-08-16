package com.curaxu.game;

import com.curaxu.game.entity.components.CameraComponent;
import com.curaxu.game.level.Level;

import java.awt.event.KeyEvent;
import java.util.Random;

public class Game {
	public static final int SCALE = 2;
	public static final int SCREEN_WIDTH = 1280;
	public static final int SCREEN_HEIGHT = 1000;
	public static final int PIXEL_WIDTH = SCREEN_WIDTH / SCALE;
	public static final int PIXEL_HEIGHT = SCREEN_HEIGHT / SCALE;
	public static final String TITLE = "2D Game";
	public static final double FPS = 300.0;
	public static final int TILE_SIZE = 32;

	public Random random = new Random();

	private final Level level;
	private final GameWindow window;
	private final GameRenderer renderer;
	private final GameInput input;
	private final GameLoop gameLoop;

	public Game(GameWindow window) {
		this.level = SandboxLevel.generate();
		this.window = window;
		this.renderer = new GameRenderer(window);
		this.input = new GameInput(window.getCanvas());
		this.gameLoop = new GameLoop(this, renderer);
	}

	public void start() {
		gameLoop.start();
	}

	public void update(double delta) {
		if (KeyInput.isDown(KeyEvent.VK_ESCAPE)) System.exit(0);
		if (KeyInput.wasPressed(KeyEvent.VK_ENTER)) Settings.debugMode = !Settings.debugMode;

		if (KeyInput.wasPressed(KeyEvent.VK_C)) {
			level.getCameraManager().setActiveCamera((CameraComponent) level.getCameraEntities().get(random.nextInt(level.getCameraEntities().size())).getComponent("Camera"));
		}

		renderer.update();
		input.update();
		level.update(delta);

		//		for (int numKey = KeyEvent.VK_1; numKey <= KeyEvent.VK_6; numKey++) {
		//			if (KeyInput.wasPressed(numKey)) hotbar.setSelected(numKey - KeyEvent.VK_1);
		//		}
		//
		//		if (KeyInput.wasPressed(KeyEvent.VK_SPACE)) {
		//			// showInventory = !showInventory;
		//			group.play();
		//		}

		// if (MouseInput.wasPressed(MouseEvent.BUTTON3)) {
		// 	((CameraComponent) player.getComponent("Camera")).deactivate();
		// 	// CameraComponent.activeCamera.deactivate();
		// 	List<Entity> e = level.getEntities("npc");
		// 	Entity picked = e.get(random.nextInt(e.size()));
		// 	((CameraComponent) picked.getComponent("Camera")).activate();
		// }

		// if (KeyInput.wasPressed(KeyEvent.VK_L)) {
		// 	sound.complete();
		// }
		// if (KeyInput.wasPressed(KeyEvent.VK_N)) {
		// 	sound.cancel();
		// }

		//		if (MouseInput.wasPressed(MouseEvent.BUTTON1)) {
		//			if (inventory.getCell(hotbar.getSelected(), 0).getItem() != null)
		//				inventory.getCell(hotbar.getSelected(), 0).getItem().leftClick(player, level);
		//		}
		//		if (MouseInput.wasPressed(MouseEvent.BUTTON3)) {
		//			if (inventory.getCell(hotbar.getSelected(), 0).getItem() != null)
		//				inventory.getCell(hotbar.getSelected(), 0).getItem().rightClick(player, level);
		//		}
		//
		//		if (KeyInput.wasPressed(KeyEvent.VK_E)) {
		//			inventory.getCell(hotbar.getSelected(), 0).getItem().isEnchanted(!inventory.getCell(hotbar.getSelected(), 0).getItem().isEnchanted());
		//		}
		//		if (KeyInput.wasPressed(KeyEvent.VK_I)) {
		//			inventory.getCell(hotbar.getSelected(), 0).getItem().isSparkle(!inventory.getCell(hotbar.getSelected(), 0).getItem().isSparkle());
		//		}
		//		if (KeyInput.wasPressed(KeyEvent.VK_F)) {
		//			inventory.getCell(hotbar.getSelected(), 0).getItem().isFire(!inventory.getCell(hotbar.getSelected(), 0).getItem().isFire());
		//		}
		//
		//		SoundManager.tick(delta);
		//		KeyInput.tick();
		//		MouseInput.tick();


		//		screen.tick();
		//		group.tick(delta);
		//		level.tick(delta);
		//		level.removeEntities();
		//		inventory.tick(delta);

		//=======================================
	}

	public Level getLevel() {
		return level;
	}
}