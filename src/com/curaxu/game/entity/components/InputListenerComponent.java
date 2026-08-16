package com.curaxu.game.entity.components;

import com.curaxu.game.entity.Entity;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;

import java.util.ArrayList;
import java.util.List;

public class InputListenerComponent extends Component {
	private final List<Input> inputs = new ArrayList<>();

	public InputListenerComponent(Entity entity) {
		super(entity);
	}

	public void tick(double delta, Level level) {}

	public void render(Screen screen, Camera camera) {}

	public void addInput(Input i) {
		inputs.add(i);
		i.bind();
	}

	public void activateAll() {
		for (Input i : inputs) {
			i.enable();
		}
	}

	public void deactivateAll() {
		for (Input i : inputs) {
			i.disable();
		}
	}

	public String getName() {
		return "InputListener";
	}
}
