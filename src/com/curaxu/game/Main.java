package com.curaxu.game;

public class Main {
	public static void main(String[] args) {
		GameWindow gameWindow = new GameWindow(Game.TITLE, Game.SCREEN_WIDTH, Game.SCREEN_HEIGHT);
		Game game = new Game(gameWindow);
		game.start();
	}
}