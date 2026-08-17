package com.curaxu.game.items;

import com.curaxu.game.Generator;
import com.curaxu.game.MouseInput;
import com.curaxu.game.Vector;
import com.curaxu.game.entity.Entity;
import com.curaxu.game.entity.components.HealthComponent;

public class SwingAction implements ItemAction {
	public static final double BACKWARDS = 15.0;

	public double range;
	public double angleInDeg;
	public double angleInDot;
	public int damage;

	public SwingAction(double range, double angleInDeg, int damage) {
		this.range = range;
		this.angleInDeg = angleInDeg;
		this.angleInDot = Math.cos(Math.toRadians(angleInDeg));
		this.damage = damage;
	}

	public void onLeftClick(ItemUseContext context) {
		Vector userToMouse = MouseInput.getMousePosition();//(context.getCamera()).sub(context.getUser().getCenterWorldPos());
		Vector focalPoint = context.getUser().getCenterWorldPos().sub(userToMouse.normalize().mul(BACKWARDS));

		for (Entity e : context.getLevel().getEntities("(sheep)|(npc)")) {
			Vector focalToEntity = e.getWorldPos().sub(focalPoint);
			if (focalToEntity.length() <= range + BACKWARDS && userToMouse.normalize().dot(focalToEntity.normalize()) >= angleInDot) {
				boolean killed = ((HealthComponent) e.getComponent("Health")).damage(1, context.getLevel());
				context.getLevel().addEntity(Generator.generateBloodSplatter(e.getCenterWorldPos().getX(), e.getCenterWorldPos().getY()));
				if (killed) context.getLevel().prepareRemove(e);

				// SpriteListComponent spriteListComponent = (SpriteListComponent) e.getComponent("SpriteList");
				// List<LayeredSprite> sprites = spriteListComponent.getSprites();
				// for (LayeredSprite s : sprites) {
				// 	s.addLayer("Damage", VisualEffect.DAMAGE, 128, true);
				// }
			}
		}
	}

	public void onRightClick(ItemUseContext context) {}
}