package com.curaxu.game.items;

import com.curaxu.game.entity.Entity;
import com.curaxu.game.inventory.Storage;
import com.curaxu.game.inventory.StorageCell;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;

public class ItemUseContext {
	private final Entity user;
	private final Level level;
	private final Camera camera;
	private final Storage inventory;

	private StorageCell source;

	public ItemUseContext(Entity user, Level level, Camera camera, Storage inventory) {
		this.user = user;
		this.level = level;
		this.camera = camera;
		this.inventory = inventory;
	}

	public Entity getUser() {
		return user;
	}

	public Level getLevel() {
		return level;
	}

	public Camera getCamera() {
		return camera;
	}

	public Storage getInventory() {
		return inventory;
	}

	public StorageCell getSource() {
		return source;
	}

	public void setSource(StorageCell source) {
		this.source = source;
	}
}