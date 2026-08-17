package com.curaxu.game.events.cutscenes;

import com.curaxu.game.level.CameraManager;

import java.util.ArrayList;
import java.util.List;

public class Cutscene {
	private List<CutsceneEvent> events = new ArrayList<>();
	private CameraManager cameraManager;
	private boolean active = false;
	private int currEvent = 0;

	public Cutscene(CameraManager cameraManager) {
		this.cameraManager = cameraManager;
	}

	public void play() {
		if (events.isEmpty()) return;

		active = true;
		currEvent = 0;
		events.get(currEvent).start(cameraManager);
	}

	public void tick(double delta) {
		if (!active) return;
		if (events.get(currEvent).tick(delta, cameraManager)) {
			currEvent++;
			if (currEvent >= events.size()) {
				active = false;
				cameraManager.getActiveCamera().setControlled(false);
				return;
			}
			events.get(currEvent).start(cameraManager);
		}
	}

	public Cutscene addEvent(CutsceneEvent event) {
		events.add(event);
		return this;
	}

	public boolean isActive() {
		return active;
	}
}