package com.curaxu.game.entity.components;

import com.curaxu.game.MouseInput;
import com.curaxu.game.Vector;
import com.curaxu.game.entity.Entity;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.graphics.Sprite;
import com.curaxu.game.graphics.SpriteSheet;
import com.curaxu.game.inventory.Hotbar;
import com.curaxu.game.inventory.Storage;
import com.curaxu.game.inventory.StorageCell;
import com.curaxu.game.items.Item;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;

public class StorageComponent extends Component {
	public static final SpriteSheet digits = new SpriteSheet("ui/digits", 3, 5);
	public static final int DIGIT_COLOR = 0xFFFFFFFF;

	private final Storage storage;
	private Hotbar hotbar = null;

	private Item heldItem = null;
	private int heldAmt = 0;

	public StorageComponent(Entity entity, int width, int height) {
		super(entity);
		this.storage = new Storage(width, height);
	}

	public void leftClick(StorageCell cell) {
		if (heldItem == null) {
			// PICK UP STACK
			if (cell.getItem() != null) {
				heldItem = cell.getItem();
				heldAmt = cell.getAmt();
				cell.reset();
			}
			return;
		}

		if (cell.getItem() == null) {
			// PUT STACK DOWN
			cell.setItem(heldItem);
			cell.setAmt(heldAmt);
			heldItem = null;
			heldAmt = 0;
			return;
		}

		if (cell.getItem().equals(heldItem)) {
			// MERGE
			int max = cell.getItem().getStackSize();
			int space = max - cell.getAmt();
			int amount = Math.min(space, heldAmt);

			cell.setAmt(cell.getAmt() + amount);
			heldAmt -= amount;

			if (heldAmt == 0) heldItem = null;

			return;
		}

		Item oldItem = cell.getItem();
		int oldAmt = cell.getAmt();

		cell.setItem(heldItem);
		cell.setAmt(heldAmt);

		heldItem = oldItem;
		heldAmt = oldAmt;
	}

	public void rightClick(StorageCell cell) {
		if (heldItem == null) {
			// SPLIT STACK
			if (cell.getItem() == null) return;

			heldItem = cell.getItem();
			heldAmt = (cell.getAmt() + 1) / 2;
			cell.setAmt(cell.getAmt() - heldAmt);
			if (cell.getAmt() <= 0) cell.reset();

			return;
		}

		if (cell.getItem() == null) {
			// PLACE ONE NEW
			cell.setItem(heldItem);
			cell.setAmt(1);
			heldAmt--;
		} else if (cell.getItem().equals(heldItem) && cell.getAmt() < cell.getItem().getStackSize()) {
			// PLACE ONE EXISTS
			cell.setAmt(cell.getAmt() + 1);
			heldAmt--;
		}

		if (heldAmt == 0) {
			heldItem = null;
		}
	}

	public void tick(double delta, Level level) {}

	public void render(Screen screen, Camera camera) {}

	public void renderHeldItem(Screen screen) {
		if (heldItem != null) {
			Vector itemPos = MouseInput.getMousePosition().sub(heldItem.getSprite().getWidth() / 2.0, heldItem.getSprite().getHeight() / 2.0);
			heldItem.render(screen, itemPos);

			String strAmt = Integer.toString(heldAmt);
			double offset = digits.getSpriteWidth() * (strAmt.length() % 2 == 1 ? strAmt.length() / 2.0 + 0.5 : strAmt.length() / 2.0);
			double startX = itemPos.getX() + StorageCell.CELL_SIZE / 2.0 - offset;
			double startY = itemPos.getY() + StorageCell.CELL_SIZE - 3 - digits.getSpriteHeight();

			for (char c : strAmt.toCharArray()) {
				int d = Character.getNumericValue(c);
				Sprite s = digits.getSprite(d).coloured(0, 0, 0, DIGIT_COLOR);
				screen.render(Screen.UI_LAYER, new Vector(startX, startY), s);
				startX += digits.getSpriteWidth() + 1;
			}
		}
	}

	public Storage getStorage() {
		return storage;
	}

	public Hotbar getHotbar() {
		return hotbar;
	}

	public StorageComponent addHotbar() {
		hotbar = new Hotbar(storage);
		return this;
	}

	public String getName() {
		return "Storage";
	}
}