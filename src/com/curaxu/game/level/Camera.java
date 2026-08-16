package com.curaxu.game.level;

import com.curaxu.game.Vector;

public class Camera {
	private Vector position;
	private int width, height;

	public Camera(Vector position, int width, int height) {
		this.position = position;
		this.width = width;
		this.height = height;
	}

	public Vector worldToScreen(Vector worldPos) {
		return worldPos.sub(position).add(width / 2.0, height / 2.0);
	}

	public Vector worldToScreen(double x, double y) {
		return new Vector(x - position.getX() + width / 2.0, y - position.getY() + height / 2.0);
	}

	public Vector screenToWorld(Vector screenPos) {
		return screenPos.sub(width / 2.0, height / 2.0).add(position);
	}

	public Vector screenToWorld(double x, double y) {
		return new Vector(x + position.getX() - width / 2.0, y + position.getY() - height / 2.0);
	}

	public Vector getPosition() {
		return position;
	}

	public void setPosition(Vector position) {
		this.position = position;
	}
}