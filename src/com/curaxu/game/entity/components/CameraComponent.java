package com.curaxu.game.entity.components;

import com.curaxu.game.Game;
import com.curaxu.game.GameWindow;
import com.curaxu.game.Vector;
import com.curaxu.game.entity.Entity;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.graphics.Sprite;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;

public class CameraComponent extends Component {
	private final Camera camera;
	private Vector offset = new Vector();
	private boolean controlled = false;

	public CameraComponent(Entity entity, boolean active) {
		super(entity);

		this.camera = new Camera(new Vector(), Game.PIXEL_WIDTH, Game.PIXEL_HEIGHT);
		if (active) camera.setPosition(entity.getCenterWorldPos().add(offset));
	}

	public void tick(double delta, Level level) {
		if (controlled) return;
		camera.setPosition(entity.getCenterWorldPos().add(offset));
	}

	public void render(Screen screen, Camera camera) {
		// TODO: ADD AS DEBUG OPTION
		// if (entity.tag.equals("player")) screen.render(Screen.UI_LAYER, camera.worldToScreen(camera.getPosition()), Sprite.createCircle(5, 0xffffff00));
	}

	public Camera getCamera() {
		return camera;
	}

	public Vector getOffset() {
		return offset;
	}

	public void setOffset(Vector offset) {
		this.offset = offset;
	}

	public void setControlled(boolean controlled) {
		this.controlled = controlled;
	}

	public String getName() {
		return "Camera";
	}
}
