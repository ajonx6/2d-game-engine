package com.curaxu.game.entity.components;

import com.curaxu.game.Game;
import com.curaxu.game.entity.Entity;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;
import com.curaxu.game.util.Timer;

import java.util.Random;

public class RandomWalkComponent extends Component {
	private static final Random RANDOM = new Random();

	private MoveComponent move;
	private Timer timer;

	public RandomWalkComponent(Entity entity) {
		super(entity, "SpriteList", "Move");
		this.move = (MoveComponent) entity.getComponent("Move");
		this.timer = new Timer(0, false);
	}

	public double generateTime() {
		return 0.2 + RANDOM.nextDouble();
	}

	public void tick(double delta, Level level) {
		if (timer.tick(delta)) {
			timer.setTimeLength(generateTime());
			move.setDx(RANDOM.nextDouble() * 2 - 1, delta);
			move.setDy(RANDOM.nextDouble() * 2 - 1, delta);
		}
	}

	public void render(Screen screen, Camera camera) {}

	public String getName() {
		return "RandomWalk";
	}
}
