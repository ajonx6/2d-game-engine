package com.curaxu.game.lighting;

import com.curaxu.game.Game;
import com.curaxu.game.Vector;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.level.Camera;

public class Light {
	public Vector worldPos;
	public int radius;
	public int colour;
	public boolean fade;
	public int defaultAlpha;
	public double alpha = 1.0;

	public Light(Vector worldPos, int radius, int colour, boolean fade) {
		this.worldPos = worldPos;
		this.radius = radius;
		this.colour = colour;
		this.fade = fade;
		this.defaultAlpha = (colour >> 24) & 0xff;
	}

	public void tick(double delta) {
		// alpha = Game.getInstance().random.nextDouble() * 0.5 + 0.25;
		colour = (int) (alpha * (double) defaultAlpha) << 24 | (colour & 0xffffff);
	}

	public void render(Screen screen, Camera camera) {
		// screen.renderLight(camera.worldToScreen(worldPos), colour, radius, fade);
	}
}
