package com.curaxu.game.entity.components;

import com.curaxu.game.entity.Entity;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.items.Item;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;

public class ItemComponent extends Component {
	private final Item item;
	private boolean isPickedUp = false;

	public ItemComponent(Entity entity, Item item) {
		super(entity, "SpriteList");
		this.item = item;
	}

	public void tick(double delta, Level level) {}

	public void render(Screen screen, Camera camera) {
		screen.render(Screen.ENTITY_LAYER, camera.worldToScreen(entity.getWorldPos()), item.getSprite());
	}

	public boolean isPickedUp() {
		return isPickedUp;
	}

	public void isPickedUp(boolean pickedUp) {
		isPickedUp = pickedUp;
	}

	public Item getItem() {
		return item;
	}

	public String getName() {
		return "Item";
	}
}