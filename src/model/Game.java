package model;

import java.util.ArrayList;
import java.util.Observable;

public class Game extends Observable {
	private ArrayList<GameBoard> gameBoards = new ArrayList<GameBoard>();
	private final int level;
	private final int order;
	private String winner = null;

	public Game(int level, int order) {
		gameBoards.add(new GameBoard());
		this.level = level;
		this.order = order;
	}

	public ArrayList<GameBoard> getGameBoards() {
		return gameBoards;
	}

	public GameBoard getLastGameBoard() {
		return gameBoards.get(gameBoards.size() - 1);
	}

	public int getLevel() {
		return level;
	}

	public int getOrder() {
		return order;
	}

	public String getWinner() {
		return winner;
	}
	
	public void changeAndNotify() {
		setChanged();
		notifyObservers();
	}

	public void setWinner(String winner) {
		this.winner = winner;
		changeAndNotify();
	}

	@Override
	public String toString() {
		String s = "";
		
		for (GameBoard temp : gameBoards) {
			s += (temp.toString() + "\n");
		}
		return s + "\n\n\n";
	}
}
