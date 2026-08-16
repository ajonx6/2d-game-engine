package com.curaxu.game.events.cutscenes;

import com.curaxu.game.level.Camera;
import com.curaxu.game.level.CameraManager;

public abstract class CutsceneEvent {
	public abstract void start(CameraManager cameraManager);

	public abstract boolean tick(double delta, CameraManager cameraManager);
}