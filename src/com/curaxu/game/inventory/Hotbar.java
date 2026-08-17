package com.curaxu.game.inventory;

import com.curaxu.game.Vector;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.graphics.Sprite;
import com.curaxu.game.items.Item;
import com.curaxu.game.items.ItemUseContext;

public class Hotbar {
	public static final Sprite CELL_SPRITE = new Sprite("ui/inventory_cell");
	public static final int NUM_CELLS = 6;
	public static final int CELL_SIZE = 40;
	public static final int CELL_GAP = 2;

	private final Storage storage;
	private int selected = 0;

	public Hotbar(Storage storage) {
		this.storage = storage;
		setSelected(0);
	}

	public void leftClick(ItemUseContext context) {
		Item item = storage.getCell(selected, 0).getItem();
		context.setSource(storage.getCell(selected, 0));
		if (item != null) item.leftClick(context);
	}

	public void rightClick(ItemUseContext context) {
		Item item = storage.getCell(selected, 0).getItem();
		context.setSource(storage.getCell(selected, 0));
		if (item != null) item.rightClick(context);
	}

	public void render(Screen screen, int windowWidth, int windowHeight) {
		storage.render(screen, new Vector(windowWidth / 2.0 - (CELL_GAP * (NUM_CELLS - 1) / 2.0) - CELL_SIZE * NUM_CELLS / 2.0, windowHeight - CELL_SIZE - CELL_GAP));
	}

	public int getSelected() {
		return selected;
	}

	public void setSelected(int selected) {
		storage.getCell(this.selected, 0).selected(false);
		this.selected = selected;
		storage.getCell(this.selected, 0).selected(true);
	}
}
