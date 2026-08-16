package com.curaxu.game.entity.components;

import com.curaxu.game.entity.Entity;
import com.curaxu.game.graphics.LayeredSprite;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.graphics.VisualEffect;
import com.curaxu.game.items.Item;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;

public class HealthComponent extends Component {
	public static final double HEALTH_FLASH_TIME = 0.4;

	private int maxHealth;
	private int currentHealth;
	private SpriteListComponent spriteListComponent;

	private double healthFlashTimer = 0;
	private boolean healthFlashActive = false;

	public HealthComponent(Entity entity, int maxHealth) {
		super(entity, "SpriteList");
		this.spriteListComponent = (SpriteListComponent) entity.getComponent("SpriteList");
		this.maxHealth = maxHealth;
		this.currentHealth = maxHealth;
	}

	public boolean damage(int damage, Level level) {
		currentHealth -= damage;
		healthFlashTimer = HEALTH_FLASH_TIME;
		healthFlashActive = true;
		spriteListComponent.addToSprites("damage", VisualEffect.DAMAGE, 130, true);
		if (currentHealth <= 0) {
			currentHealth = 0;
			if (entity.getComponent("Loot") != null) {
				((LootComponent) entity.getComponent("Loot")).generateLoot(level);
			}
			return true;
		}
		return false;
	}

	public void tick(double delta, Level level) {
		if (healthFlashActive) {
			healthFlashTimer -= delta;
			if (healthFlashTimer <= 0) {
				healthFlashActive = false;
				spriteListComponent.removeFromSprites("damage");
			}
		}
	}

	public void render(Screen screen, Camera camera) {}

	public String getName() {
		return "Health";
	}
}