package com.curaxu.game.entity;

import com.curaxu.game.Game;
import com.curaxu.game.Vector;
import com.curaxu.game.entity.components.Component;
import com.curaxu.game.graphics.Screen;
import com.curaxu.game.level.Camera;
import com.curaxu.game.level.Level;
import com.curaxu.game.level.Tile;

import javax.sound.midi.SysexMessage;
import java.util.ArrayList;
import java.util.List;

public class Entity {
	public String name;
	public String tag;
	public Vector worldPos;
	public Vector centerWorldPos;
	public Vector footPos = new Vector();
	public Tile standing;
	public List<Component> components = new ArrayList<>();
	public List<Entity> children = new ArrayList<>();
	public Entity parent;
	public boolean onFloor = false;

	public Entity(double worldX, double worldY, String name, String tag) {
		this.worldPos = new Vector(worldX, worldY);
		this.centerWorldPos = new Vector(worldX, worldY);
		this.name = name;
		this.tag = tag;
	}

	public Entity(Vector worldPos, String name, String tag) {
		this.worldPos = new Vector(worldPos);
		this.centerWorldPos = new Vector(worldPos);
		this.name = name;
		this.tag = tag;
	}

	public void addChild(Entity e) {
		children.add(e);
		e.parent = this;
	}

	public void tick(double delta, Level level) {
		standing = Tile.getTileByID(level.getTileIDAtWorldPos(worldPos.add(footPos)));

		for (Component c : components) {
			c.tick(delta, level);
		}

		// TODO: REPLACE WITH CAMERA, ALSO HIERARCHY WORLDPOS SORT OUT
		//
		//		if (parent == null) screenPos = worldPos.add(screen.getOffset());
		//
		//		for (Entity e : children) {
		//			e.screenPos = screenPos.add(e.worldPos);
		//		}

		for (Entity e : children) {
			e.tick(delta, level);
		}
	}

	public void render(Screen screen, Camera camera) {
		for (Component c : components) {
			c.render(screen, camera);
		}

		for (Entity e : children) {
			e.render(screen, camera);
		}
	}

	public void addComponent(Component c) {
		components.add(c);
	}

	public Component getComponent(String name) {
		for (Component c : components) {
			if (c.getName().equals(name)) return c;
		}
		return null;
	}

	public void verifyComponents() {
		for (Component comp : components) {
			for (String s : comp.getPrerequisites()) {
				if (getComponent(s) == null) {
					System.err.println("Error: " + comp.getName() + " for " + tag + " needs component " + s);
					System.exit(0);
				}
			}
		}
	}

	public boolean hasComponents(String name) {
		for (Component comp : components) {
			if (comp.getName().equals(name)) return true;
		}
		return false;
	}

	public Vector getCenterWorldPos() {
		return centerWorldPos;
	}

	public void setCenterWorldPos(Vector v) {
		centerWorldPos = new Vector(v);
	}

	public Vector getWorldPos() {
		return worldPos;
	}

	public String getTag() {
		return tag;
	}

	public Tile getStanding() {
		return standing;
	}

	public void setFootPosition(Vector footPos) {
		this.footPos = footPos;
	}

	public Vector getWorldFootPos() {
		return worldPos.add(footPos);
	}

	public String toString() {
		return "Entity{" +
				"worldPos=" + worldPos +
				", centerWorldPos=" + centerWorldPos +
				", footPos=" + footPos +
				", tag='" + tag + '\'' +
				", standing=" + standing +
				", components=" + components +
				", children=" + children +
				", parent=" + parent +
				'}';
	}

	public Entity onFloor() {
		onFloor = true;
		return this;
	}

	public boolean isOnFloor() {
		return onFloor;
	}
}