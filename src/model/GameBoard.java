package model;

public class GameBoard {
	public static final int ROW = 5;
	public static final int COL = 6;
	private Stone stones[] = null;
	private ColorEnum nextColor = ColorEnum.RED;

	public GameBoard() {
		this(null);
	}

	public GameBoard(GameBoard gameBoard) {
		stones = new Stone[42];

		for (int i = 0; i < 42; i++) {
			stones[i] = new Stone();
			stones[i].setRow(i / 7);
			stones[i].setCol(i % 7);
		}
		if (gameBoard != null) {
			for (int i = 0; i < 42; i++) {
				stones[i].setColor(gameBoard.getStones()[i].getColor());
				stones[i].setMarked(gameBoard.getStones()[i].isMarked());
			}
		}
		if (gameBoard != null) {
			nextColor = gameBoard.getNextColor();
		}
	}

	public Stone[] getStones() {
		return stones;
	}

	public ColorEnum getNextColor() {
		return nextColor;
	}

	public void setNextColor() {
		nextColor = (nextColor == ColorEnum.RED ? ColorEnum.ORANGE : ColorEnum.RED);
	}

	@Override
	public String toString() {
		String s = "[";

		for (int i = 0; i < 6; i++) {
			for (int j = 0; j < 7; j++) {
				s += (stones[7 * i + j].getColor() + " ");
			}
			if (i != 5) {
				s += "\n";
			}
		}

		return s + "]";
	}

}
