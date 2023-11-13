package model;

public enum Computer {
	INSTANCE;

	public int easyMove(GameBoard gameBoard) {
		return minMax(2, gameBoard);
	}

	public int normalMove(GameBoard gameBoard) {
		return minMax(3, gameBoard);
	}

	public int difficultMove(GameBoard gameBoard) {
		return minMax(5, gameBoard);
	}

	public int countValueSum(GameBoard gameBoard) {
		int valuesum = 0;

		for (Stone spielstein : gameBoard.getStones()) {
			int row = spielstein.getRow();
			int col = spielstein.getCol();
			if (!spielstein.isEmpty()) {
				if (row >= 3) {
					// nach oben
					valuesum += countValue(gameBoard, spielstein, DirectionEnum.VERTICAL, -1);
					if (col >= 3) {
						// nach links oben
						valuesum += countValue(gameBoard, spielstein, DirectionEnum.DOWNDIA, -1);
					}
					if (col <= GameBoard.COL - 3) {
						// nach rechts oben
						valuesum += countValue(gameBoard, spielstein, DirectionEnum.UPDIA, 1);
					}
				}

				if (row <= GameBoard.ROW - 3) {
					if (col <= GameBoard.COL - 3) {
						// nach rechts unten
						valuesum += countValue(gameBoard, spielstein, DirectionEnum.DOWNDIA, 1);
					}
					if (col >= 3) {
						// nach links unten
						valuesum += countValue(gameBoard, spielstein, DirectionEnum.UPDIA, -1);
					}
				}

				if (col <= GameBoard.COL - 3) {
					// nach rechts
					valuesum += countValue(gameBoard, spielstein, DirectionEnum.HORIZONTAL, 1);
				}

				if (col >= 3) {
					// nach links
					valuesum += countValue(gameBoard, spielstein, DirectionEnum.HORIZONTAL, -1);
				}
			}
		}

		return valuesum;
	}

	private int countValue(GameBoard spielbrett, Stone spielstein, DirectionEnum r, int n) {
		int value = 0;
		int row = spielstein.getRow();
		int col = spielstein.getCol();
		ColorEnum tempColor = null;
		String s = "";

		for (int i = 0; i < 4; i++) {
			tempColor = spielbrett.getStones()[7 * (row + i * n * r.getdRow()) + col + i * n * r.getdCol()].getColor();
			if (tempColor == ColorEnum.GRAY) {
				s += "-";
			} else if (tempColor == ColorEnum.RED) {
				s += "X";
			} else {
				s += "O";
			}
		}

		switch (s) {
		case "XXXX":
			value = 100000;
			break;
		case "OOOO":
			value = -100000;
			break;
		case "XX-X":
		case "X-XX":
			value = 500;
			break;
		case "XXX-":
			value = 1000;
			break;
		case "XOXX":
		case "XXOX":
			value = -5;
			break;
		case "XXXO":
		case "OXXX":
			value = -10;
			break;
		case "O-OO":
		case "OO-O":
			value = -500;
			break;
		case "OOO-":
			value = -1000;
			break;
		case "OXOO":
		case "OOXO":
			value = 5;
			break;

		case "XOOO":
		case "OOOX":
			value = 10;
			break;

		case "XX--":
		case "X-X-":
			value = 5;
			break;
		case "X--X":
			value = 10;
			break;
		case "OO--":
		case "O-O-":
		case "O--O":
			value = -10;
			break;

		case "XO-X":
		case "XX-O":
		case "XXO-":
		case "XOX-":
		case "X-OX":
		case "X-XO":
		case "OX-X":
		case "O-XX":
		case "OXX-":
		case "X---":
			value = 1;
			break;

		case "X-OO":
		case "XO-O":
		case "XOO-":
		case "OX-O":
		case "OXO-":
		case "OOX-":
		case "OO-X":
		case "O-OX":
		case "O-XO":
		case "O---":
			value = -1;
			break;

		case "XOXO":
		case "XXOO":
		case "XOOX":
		case "XO--":
		case "X-O-":
		case "X--O":
		case "OXXO":
		case "OOXX":
		case "OXOX":
		case "OX--":
		case "O-X-":
		case "O--X":
			value = 0;
			break;
		default:
			value = 0;
			break;
		}

		return value;
	}

	/**
	 * 
	 * @param depth
	 * @param spielbrett
	 * @return der beste Schritt für die Situation
	 */
	private int minMax(int depth, GameBoard spielbrett) {
		int bestValue = 0;
		int bestePosition = -1;
		ColorEnum color = spielbrett.getNextColor();

		if (color == ColorEnum.RED) {
			bestValue = -1000000;
		} else {
			bestValue = 1000000;
		}

		for (int n = 0; n < 7; n++) {
			if (spielbrett.getStones()[n].isEmpty()) {
				GameBoard temp = new GameBoard(spielbrett);
				// den ersten freien Spielstein von unten nach oben zu suchen
				for (int i = 5;; i--) {
					if (temp.getStones()[i * 7 + n].isEmpty()) {
						temp.getStones()[i * 7 + n].setColor(spielbrett.getNextColor());
						temp.setNextColor();
						break;
					}
				}

				if (color == ColorEnum.RED) {

					int value = min(depth - 1, temp);

					if (value > bestValue) {
						bestValue = value;
						bestePosition = n;
					}
				} else {
					int value = max(depth - 1, temp);
					if (value < bestValue) {
						bestValue = value;
						bestePosition = n;
					}
				}
			}
		}

		return bestePosition;
	}

	// mache einen bestten Schritt
	private int max(int depth, GameBoard spielbrett) {
		int value = countValueSum(spielbrett);
		if (depth == 0) {
			if (value > 80000) {
				return 100000;
			}
			if (value < -80000) {
				return -100000;
			}
			return value;
		} else {
			int best = -10000000;

			// Wenn jmd schon gewinnt hat
			if (value > 80000) {
				return 100000 + depth;
			}
			if (value < -80000) {
				return -100000 - depth;
			}

			for (int n = 0; n < 7; n++) {
				if (spielbrett.getStones()[n].isEmpty()) {
					GameBoard temp = new GameBoard(spielbrett);
					// den ersten freien Spielstein von unten nach oben zu suchen
					for (int i = 5;; i--) {
						if (temp.getStones()[i * 7 + n].isEmpty()) {
							temp.getStones()[i * 7 + n].setColor(spielbrett.getNextColor());
							temp.setNextColor();
							break;
						}
					}
					int val = min(depth - 1, temp);
					best = val > best ? val : best;
				}
			}
			return best;
		}

	}

	// mache einen schlechsten Schritt
	private int min(int depth, GameBoard spielbrett) {
		int value = countValueSum(spielbrett);
		if (depth == 0) {
			if (value > 80000) {
				return 100000;
			}
			if (value < -80000) {
				return -100000;
			}
			return value;
		} else {
			int best = 10000000;

			// Wenn jmd schon gewinnt hat
			if (value > 90000) {
				return 100000 + depth;
			}
			if (value < -90000) {
				return -100000 - depth;
			}

			for (int n = 0; n < 7; n++) {
				if (spielbrett.getStones()[n].isEmpty()) {
					GameBoard temp = new GameBoard(spielbrett);
					// den ersten freien Spielstein von unten nach oben zu suchen
					for (int i = 5;; i--) {
						if (temp.getStones()[i * 7 + n].isEmpty()) {
							temp.getStones()[i * 7 + n].setColor(spielbrett.getNextColor());
							temp.setNextColor();
							break;
						}
					}
					int val = max(depth - 1, temp);
					best = val < best ? val : best;
				}
			}
			return best;
		}
	}
}