package com.curaxu.game;

import com.curaxu.game.entity.components.CameraComponent;
import com.curaxu.game.entity.components.Component;
import com.curaxu.game.entity.components.StorageComponent;
import com.curaxu.game.events.cutscenes.CameraFollowEvent;
import com.curaxu.game.events.cutscenes.CameraMovementEvent;
import com.curaxu.game.events.cutscenes.Cutscene;
import com.curaxu.game.events.cutscenes.WaitEvent;
import com.curaxu.game.inventory.StorageCell;
import com.curaxu.game.items.Item;
import com.curaxu.game.items.ItemUseContext;
import com.curaxu.game.level.Level;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.security.Key;
import java.util.Random;
import java.util.concurrent.CancellationException;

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

	private Cutscene group;

	public Game(GameWindow window) {
		this.level = SandboxLevel.generate();
		this.window = window;
		this.renderer = new GameRenderer(window);
		this.input = new GameInput(window.getCanvas());
		this.gameLoop = new GameLoop(this, renderer);

		group = new Cutscene(level.getCameraManager()).addEvent(new CameraMovementEvent(new Vector(0, 0), new Vector(100, 100), 4.0))
				.addEvent(new WaitEvent(1.5))
				.addEvent(new CameraMovementEvent(new Vector(100, 100), new Vector(250, 400), 1.5))
				.addEvent(new CameraFollowEvent(level.getNpc(), 2.5))
				.addEvent(new CameraMovementEvent(new Vector(250, 400), new Vector(0, 0), 1.0));
	}

	public void start() {
		gameLoop.start();
	}

	public void update(double delta) {
		if (KeyInput.isDown(KeyEvent.VK_ESCAPE)) System.exit(0);
		if (KeyInput.wasPressed(KeyEvent.VK_ENTER)) Settings.debugMode = !Settings.debugMode;

		if (KeyInput.wasPressed(KeyEvent.VK_C)) {
			CameraComponent comp = (CameraComponent) level.getCameraEntities().get(random.nextInt(level.getCameraEntities().size())).getComponent("Camera");
			level.getCameraManager().setActiveCamera(comp);
		}

		if (KeyInput.wasPressed(KeyEvent.VK_SPACE)) {
			group.play();
		}

		if (KeyInput.wasPressed(KeyEvent.VK_E)) {
			level.showInventory(!level.showInventory());
		}

		for (int numKey = KeyEvent.VK_1; numKey <= KeyEvent.VK_6; numKey++) {
			StorageComponent comp = ((StorageComponent) level.getPlayer().getComponent("Storage"));
			if (KeyInput.wasPressed(numKey)) comp.getHotbar().setSelected(numKey - KeyEvent.VK_1);
		}

		if (KeyInput.wasPressed(KeyEvent.VK_F)) {
			StorageComponent comp = ((StorageComponent) level.getPlayer().getComponent("Storage"));
			Item item = comp.getStorage().getCell(comp.getHotbar().getSelected(), 0).getItem();
			item.tick(delta);
			item.isEnchanted(!item.isEnchanted());
		}
		if (KeyInput.wasPressed(KeyEvent.VK_G)) {
			StorageComponent comp = ((StorageComponent) level.getPlayer().getComponent("Storage"));
			Item item = comp.getStorage().getCell(comp.getHotbar().getSelected(), 0).getItem();
			item.tick(delta);
			item.isFire(!item.isFire());
		}
		if (KeyInput.wasPressed(KeyEvent.VK_H)) {
			StorageComponent comp = ((StorageComponent) level.getPlayer().getComponent("Storage"));
			Item item = comp.getStorage().getCell(comp.getHotbar().getSelected(), 0).getItem();
			item.tick(delta);
			item.isSparkle(!item.isSparkle());
		}

		if (MouseInput.wasPressed(MouseEvent.BUTTON1)) handleLeftClick();
		if (MouseInput.wasPressed(MouseEvent.BUTTON3)) handleRightClick();

		((StorageComponent) level.getPlayer().getComponent("Storage")).getStorage().tick(delta);
		renderer.update();
		input.update();
		group.tick(delta);
		level.update(delta);
	}

	private void handleLeftClick() {
		StorageComponent storage = (StorageComponent) level.getPlayer().getComponent("Storage");
		ItemUseContext context = new ItemUseContext(level.getPlayer(), level, level.getCameraManager().getCamera(), storage.getStorage());

		if (level.showInventory()) {
			StorageCell cell = storage.getStorage().getCellAt(MouseInput.getMousePosition(), level.getInvPosition());
			if (cell != null) {
				storage.leftClick(cell);
				return;
			}
		}

		storage.getHotbar().leftClick(context);
	}

	private void handleRightClick() {
		StorageComponent storage = (StorageComponent) level.getPlayer().getComponent("Storage");
		ItemUseContext context = new ItemUseContext(level.getPlayer(), level, level.getCameraManager().getCamera(), storage.getStorage());

		if (level.showInventory()) {
			StorageCell cell = storage.getStorage().getCellAt(MouseInput.getMousePosition(), level.getInvPosition());
			if (cell != null) {
				storage.rightClick(cell);
				return;
			}
		}

		storage.getHotbar().rightClick(context);
	}

	public Level getLevel() {
		return level;
	}
}