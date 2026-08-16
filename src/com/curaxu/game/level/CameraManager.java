package com.curaxu.game.level;

import com.curaxu.game.entity.components.CameraComponent;

public class CameraManager {
	private CameraComponent activeCamera;

	public void setActiveCamera(CameraComponent cameraComponent) {
		this.activeCamera = cameraComponent;
	}

	public CameraComponent getActiveCamera() {
		return activeCamera;
	}

	public Camera getCamera() {
		if (activeCamera == null) return null;
		return activeCamera.getCamera();
	}
}