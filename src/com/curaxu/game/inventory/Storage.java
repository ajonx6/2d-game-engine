package com.curaxu.game.inventory;

import com.curaxu.game.Vector;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.items.Item;

import java.util.Arrays;

public class Storage {
	private int width, height;
	private StorageCell[] cells;

	public Storage(int width, int height) {
		this.width = width;
		this.height = height;
		this.cells = new StorageCell[width * height];
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				cells[x + y * width] = new StorageCell(x, y);
			}
		}
	}

	public int addItemToStorage(Item item, int amt) {
		boolean loop = true;
		while (loop && amt > 0) {
			loop = addItemToStorage(item);
			if (loop) amt--;
		}
		return amt;
	}

	public boolean addItemToStorage(Item item) {
		for (StorageCell cell : cells) {
			if (item.equals(cell.getItem()) && cell.getAmt() < cell.getItem().getStackSize()) {
				cell.setAmt(cell.getAmt() + 1);
				return true;
			}
		}

		for (StorageCell cell : cells) {
			if (cell.getItem() == null) {
				cell.setItem(item);
				cell.setAmt(1);
				return true;
			}
		}

		return false;
	}

	public void remove(int x, int y, int amt) {
		int newAmt = cells[x + y * width].getAmt() - amt;
		if (newAmt <= 0) {
			cells[x + y * width].reset();
		} else {
			cells[x + y * width].setAmt(newAmt);
		}
	}

	public void setCellItem(int x, int y, Item item, int amt) {
		cells[x + y * width].setItemAmount(item, amt);
	}

	public StorageCell getCellAt(Vector mousePos, Vector storagePosition) {
		for (StorageCell cell : cells) {
			Vector pos = storagePosition.add(cell.getLocalPosition());

			if (mousePos.getX() >= pos.getX() && mousePos.getX() < pos.getX() + StorageCell.CELL_SIZE && mousePos.getY() >= pos.getY() && mousePos.getY() < pos.getY() + StorageCell.CELL_SIZE) return cell;
		}
		return null;
	}

	public void tick(double delta) {
		for (StorageCell cell : cells) cell.tick(delta);
	}

	public void render(Screen screen, Vector storagePosition) {
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				cells[x + y * width].render(screen, storagePosition);
			}
		}
	}

	public StorageCell getCell(int x, int y) {
		return cells[x + y * width];
	}

	public Storage getHotbar() {
		Storage storage = new Storage(width, 1);
		if (width >= 0) System.arraycopy(cells, 0, storage.cells, 0, width);
		return storage;
	}

	public int getAmountOf(Item item) {
		return Arrays.stream(cells).filter(c -> item.equals(c.getItem())).mapToInt(StorageCell::getAmt).sum();
	}
}
