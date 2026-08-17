package com.curaxu.game;

import com.curaxu.game.audio.SoundData;
import com.curaxu.game.audio.SoundGroup;
import com.curaxu.game.audio.tracks.CompoundData;
import com.curaxu.game.audio.tracks.EndingTrack;
import com.curaxu.game.audio.tracks.LoopTrack;
import com.curaxu.game.audio.tracks.RandomTrack;
import com.curaxu.game.entity.Entity;
import com.curaxu.game.entity.components.CameraComponent;
import com.curaxu.game.events.cutscenes.CameraFollowEvent;
import com.curaxu.game.events.cutscenes.CameraMovementEvent;
import com.curaxu.game.events.cutscenes.Cutscene;
import com.curaxu.game.events.cutscenes.WaitEvent;
import com.curaxu.game.graphics.text.CustomFont;
import com.curaxu.game.graphics.text.Text;
import com.curaxu.game.inventory.Hotbar;
import com.curaxu.game.inventory.Storage;
import com.curaxu.game.items.Item;
import com.curaxu.game.level.Level;

import java.util.Random;

public class SandboxLevel {
	private static Random random = new Random();

	private static Level level;
	private static Entity player;
	private static Entity npc;

	private static Storage inventory;
	private static boolean showInventory = false;
	private static Hotbar hotbar;

	private static CompoundData sound;
	private static Cutscene group;
	private static Text text;

	public static Level generate() {
		level = new Level(128, 72);
		level.initLevel();

		createPlayer(96, 96);
		createNPC(random.nextInt(Game.PIXEL_WIDTH), random.nextInt(Game.PIXEL_HEIGHT));
		createDefaultInventory(6, 3);
		createHotbar();
		createCutsceneExample(level);
		createSoundExample();
		createTextExample();

		createRandomNPCs();

		// ParticleBlueprint pn1 = new ParticleBlueprint().setSize(5).setColors(0x22444444).setSpeed(8).setDirection(0.0, 360.0).setDeceleration(0).setLife(2).lifeDeterminesAlpha();
		// ParticleBlueprint pn2 = new ParticleBlueprint().setSize(2).setColors(0xFFFF00FF, 0xFFFFFF00, 0xFF72DDE5).setSpeed(2.5).setDirection(0.0, 360.0).setDeceleration(0.1).setLife(2).lifeDeterminesAlpha();
		// ps1 = new PointParticleSystem(new Vector(100, 100), 50, pn1);
		// ps2 = new CircleParticleSystem(new Vector(50, 50), 710, 20, pn2);

		level.getCameraManager().setActiveCamera((CameraComponent) player.getComponent("Camera"));
//		level.getCameraManager().getActiveCamera().setOffset(new Vector(random.nextInt(200) - 100, random.nextInt(200) - 100));

		return level;
	}

	private static void createPlayer(int x, int y) {
		player = Generator.generatePlayer(x, y);
		Entity extra = Generator.generateExtra(-30, -30);
		player.addChild(extra);
		level.addEntity(player);
	}

	private static void createNPC(int x, int y) {
		npc = Generator.generateNPC(x, y);
		level.addEntity(npc);
	}

	private static void createDefaultInventory(int w, int h) {
		inventory = new Storage(w, h);
		inventory.setCellItem(0, 0, Item.KUNAI, 1);
		inventory.setCellItem(1, 0, Item.EMPTY_VIAL, 14);
		inventory.setCellItem(2, 0, Item.SHINY, 4);
		inventory.setCellItem(3, 0, Item.VOODOO, 1);
	}

	private static void createHotbar() {
		hotbar = new Hotbar(inventory);
	}

	private static void createCutsceneExample(Level level) {
		group = new Cutscene(level.getCameraManager()).addEvent(new CameraMovementEvent(new Vector(0, 0), new Vector(100, 100), 2.0))
				.addEvent(new WaitEvent(0.5))
				.addEvent(new CameraMovementEvent(new Vector(100, 100), new Vector(250, 400), 1.5))
				.addEvent(new CameraFollowEvent(npc, 2.5))
				.addEvent(new CameraMovementEvent(new Vector(250, 400), new Vector(0, 0), 1.0));
	}

	private static void createSoundExample() {
		sound = new CompoundData(
				new LoopTrack("stone", "sounds/sfx/stone"),
				new RandomTrack(new SoundGroup(new SoundData(SoundData.PLAY, 1, false)).addSound("ding", "sounds/sfx/ding").addSound("sound", "sounds/sfx/sound"), 2.0, 4.0),
				new EndingTrack("lake", "sounds/music/lake", false)
		);
	}

	private static void createTextExample() {
		text = new Text(CustomFont.getFont("brown_font"), "Test Text!:# : )", 100, 100, false);
	}

	private static void createRandomNPCs() {
		for (int i = 0; i < 20; i++) {
			if (random.nextBoolean())
				level.addEntity(Generator.generateNPC(random.nextInt(Game.PIXEL_WIDTH), random.nextInt(Game.PIXEL_HEIGHT)));
			else
				level.addEntity(Generator.generateSheep(random.nextInt(Game.PIXEL_WIDTH), random.nextInt(Game.PIXEL_HEIGHT)));
		}
	}
}