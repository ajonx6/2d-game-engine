package com.curaxu.game.events.cutscenes;

import com.curaxu.game.Maths;
import com.curaxu.game.Vector;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.CameraManager;

public class CameraMovementEvent extends CutsceneEvent {
	private Vector startWorldPos;
	private Vector endWorldPos;
	private Vector diff;
	private double duration;

	private double progress = 0.0;

	public CameraMovementEvent(Vector startWorldPos, Vector endWorldPos, double duration) {
		this.startWorldPos = startWorldPos;
		this.endWorldPos = endWorldPos;
		this.diff = endWorldPos.sub(startWorldPos);
		this.duration = duration;
	}

	public void start(CameraManager cameraManager) {
		progress = 0.0;
		cameraManager.getActiveCamera().setControlled(true);
		cameraManager.getCamera().setPosition(startWorldPos);
	}

	public boolean tick(double delta, CameraManager cameraManager) {
		double stepSize = delta / duration;
		progress += stepSize;

		if (progress >= 1.0) {
			progress = 1.0;
			cameraManager.getCamera().setPosition(endWorldPos);
			cameraManager.getActiveCamera().setControlled(false);
			return true;
		}

		cameraManager.getCamera().setPosition(startWorldPos.add(diff.mul(Maths.easeInOutQuad(progress))));
		return false;
	}
}