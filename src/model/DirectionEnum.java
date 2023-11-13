package model;

public enum DirectionEnum {
	UPDIA(-1, 1), DOWNDIA(1, 1), VERTICAL(1, 0), HORIZONTAL(0, 1);
	public static final int FORWARD = 1;
	public static final int REVERSE = -1;
	private int dRow;
	private int dCol;

	private DirectionEnum(int dRow, int dCol) {
		this.dRow = dRow;
		this.dCol = dCol;
	}

	public int getdCol() {
		return dCol;
	}

	public int getdRow() {
		return dRow;
	}

}