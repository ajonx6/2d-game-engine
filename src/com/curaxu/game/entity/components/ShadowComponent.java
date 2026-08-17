package com.curaxu.game.entity.components;

import com.curaxu.game.Vector;
import com.curaxu.game.entity.Entity;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.graphics.Sprite;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;

public class ShadowComponent extends Component {
	private Sprite shadowSprite;
	private Vector offset;

	public ShadowComponent(Entity entity, Sprite shadowSprite, Vector offset) {
		super(entity);
		this.shadowSprite = shadowSprite;
		this.offset = offset;
	}

	public void tick(double delta, Level level) {

	}

	public void render(Screen screen, Camera camera) {
		Vector worldPos = entity.getWorldFootPos().sub(shadowSprite.getWidth() / 2.0, shadowSprite.getHeight() / 2.0).add(offset);
		Vector screenPos = camera.worldToScreen(worldPos);
		screen.render(Screen.TILE_LAYER, screenPos, shadowSprite);
	}

	public String getName() {
		return "Shadow";
	}
}
