package com.curaxu.game.events.cutscenes;

import com.curaxu.game.Vector;
import com.curaxu.game.entity.Entity;
import com.curaxu.game.entity.components.CameraComponent;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.CameraManager;

public class CameraFollowEvent extends CutsceneEvent {
	private Entity toFollow, currentlyOn;
	private double followTime;

	private CameraComponent previousCamera;
	private CameraComponent targetCamera;

	private double followTimer = 0;

	public CameraFollowEvent(Entity toFollow, double followTime) {
		this.toFollow = toFollow;
		this.followTime = followTime;
	}

	public void start(CameraManager cameraManager) {
		previousCamera = cameraManager.getActiveCamera();
		targetCamera = (CameraComponent) toFollow.getComponent("Camera");
		cameraManager.setActiveCamera(targetCamera);
	}

	public boolean tick(double delta, CameraManager cameraManager) {
		followTimer += delta;

		if (followTimer >= followTime) {
			cameraManager.setActiveCamera(previousCamera);
			return true;
		}

		return false;
	}
}
