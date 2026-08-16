package com.curaxu.game.events.cutscenes;

import com.curaxu.game.level.CameraManager;

public class WaitEvent extends CutsceneEvent {
	private double duration;
	private double progress = 0.0;

	public WaitEvent(double duration) {
		this.duration = duration;
	}

	public void start(CameraManager cameraManager) {}

	public boolean tick(double delta, CameraManager cameraManager) {
		progress += delta / duration;
		return progress >= 1.0;
	}
}