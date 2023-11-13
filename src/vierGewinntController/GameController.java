package vierGewinntController;

import java.util.Observer;
import Exception.StepBackException;
import Exception.FullColException;
import model.ColorEnum;
import model.Computer;
import model.DirectionEnum;
import model.AudioEnum;
import model.AudiosLoader;
import model.Game;
import model.GameBoard;
import model.Stone;

public enum GameController {
	INSTANCE();
	private Game game = null;

	public Game getGame() {
		return game;
	}

	public void newGame(int level, int order) {
		game = new Game(level, order);
		if (order == 1) {
			computerMove();
		}
	}

	public void addGameBoard(GameBoard gameBoard) {
		game.getGameBoards().add(gameBoard);
		game.changeAndNotify();
	}

	public void addObsever(Observer o) {
		game.addObserver(o);
	}

	/**
	 * @param n    the column you want to drop the stone
	 * @param mark whether this one special
	 * @return the new dropped stone
	 * @throws FullColException if the column is full
	 */
	public Stone dropStone(int n, boolean mark) throws FullColException {
		Stone spielstein = null;
		GameBoard spielbrett = new GameBoard(game.getLastGameBoard());

		if (!spielbrett.getStones()[n].isEmpty()) {
			throw new FullColException();
		} else {
			// den ersten freien Spielstein von unten nach oben zu suchen
			for (int i = 5;; i--) {
				if (spielbrett.getStones()[i * 7 + n].isEmpty()) {
					AudiosLoader.INSTANCE.loadAudio(AudioEnum.DROP.getName());
					spielstein = spielbrett.getStones()[i * 7 + n];
					spielstein.setColor(spielbrett.getNextColor());
					spielstein.setMarked(mark);
					break;
				}
			}
			spielbrett.setNextColor();

			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

			addGameBoard(spielbrett);
		}

		return spielstein;
	}

	/**
	 * @param n    the column you want to drop the stone
	 * @param mark whether this one special
	 * @return whether the procedure succeed
	 * @throws FullColException if the column is full
	 */
	public boolean nextStep(int n, boolean mark) throws FullColException {
		Game s = this.getGame();

		isWin(dropStone(n, mark));

		// wenn ein neues Spiel beginnt
		if (s != this.getGame()) {
			return true;
		}

		if (game.getWinner() == null) {
			computerMove();
		}

		return true;
	}

	public void computerMove() {
		try {
			switch (game.getLevel()) {
			case -1:
				break;
			case 0:
				isWin(dropStone(Computer.INSTANCE.easyMove(game.getLastGameBoard()), false));
				break;
			case 1:
				isWin(dropStone(Computer.INSTANCE.normalMove(game.getLastGameBoard()), false));
				break;
			case 2:
				isWin(dropStone(Computer.INSTANCE.difficultMove(game.getLastGameBoard()), false));
				break;
			}
		} catch (FullColException e) {
			// Computer macht hier kein Fehler
		}
	}

	/**
	 * test, whether the new dropped stone makes a win, if yes set the winner
	 * 
	 * @param stone the new dropped stone
	 */
	public void isWin(Stone stone) {
		GameBoard gameBoard = game.getLastGameBoard();

		if (game.getGameBoards().size() > 6 && (beideSeitenSuchen(gameBoard, stone, DirectionEnum.VERTICAL)
				|| beideSeitenSuchen(gameBoard, stone, DirectionEnum.DOWNDIA)
				|| beideSeitenSuchen(gameBoard, stone, DirectionEnum.UPDIA)
				|| beideSeitenSuchen(gameBoard, stone, DirectionEnum.HORIZONTAL))) {
			game.setWinner(stone.getColor().toString());
		}

		if (isDraw(gameBoard)) {
			ViewController.INSTANCE.showDraw();
		}
	}

	public boolean isDraw(GameBoard gameBoard) {
		// nach den ersten leeren Stein suchen
		for (int i = 0; i < GameBoard.COL; i++) {
			if (gameBoard.getStones()[i].isEmpty())
				return false;
		}
		return true;
	}

	private boolean beideSeitenSuchen(GameBoard spielbrett, Stone spielstein, DirectionEnum r) {
		return eineSeiteSuchen(spielbrett, spielstein, r, DirectionEnum.FORWARD)
				+ eineSeiteSuchen(spielbrett, spielstein, r, DirectionEnum.REVERSE) - 2 > 2;
	}

	private int eineSeiteSuchen(GameBoard spielbrett, Stone spielstein, DirectionEnum r, int n) {
		int m = 0;
		int i = spielstein.getRow();
		int j = spielstein.getCol();
		ColorEnum color = spielstein.getColor();

		// suche die Steine mit gleicher Farbe
		do {
			m++;
			i -= n * r.getdRow();
			j -= n * r.getdCol();
		} while (i >= 0 && j >= 0 && i <= 5 && j <= 6 && spielbrett.getStones()[7 * i + j].getColor().equals(color));
		return m;
	}

	/**
	 * @throws StepBackException if there is no more stone on the board.
	 */
	public void deleteGameBoard() throws StepBackException {
		if (game.getGameBoards().size() == 1) {
			throw new StepBackException();
		}
		game.getGameBoards().remove(game.getLastGameBoard());
		game.changeAndNotify();
	}

	public void stepBack() throws StepBackException {
		// wenn es Pvc modul ist, soll es zwei Brette lösen
		if (game.getLevel() > -1) {
			if (game.getGameBoards().size() < 3) {
				throw new StepBackException();
			}
			deleteGameBoard();
		}
		deleteGameBoard();
	}

	public void giveUp() {
		String winner = (game.getLastGameBoard().getNextColor() == ColorEnum.RED ? ColorEnum.ORANGE.toString()
				: ColorEnum.RED.toString());
		game.setWinner(winner);
	}

}
