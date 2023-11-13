package model;

public class Stone {
	private ColorEnum color = ColorEnum.GRAY;
	private int row = 0;
	private int col= 0;
	private boolean marked = false;
	
	public Stone() {
		
	}

	public Stone(ColorEnum color, int row, int col) {
		super();
		this.color = color;
		this.row = row;
		this.col = col;
	}
	
	public boolean isEmpty() {
		return color == ColorEnum.GRAY;
	}

	public ColorEnum getColor() {
		return color;
	}
	
	public void setColor(ColorEnum color) {
		this.color = color;
	}
	
	public int getRow() {
		return row;
	}
	
	public void setRow(int row) {
		this.row = row;
	}
	
	public int getCol() {
		return col;
	}
	
	public void setCol(int col) {
		this.col = col;
	}

	public boolean isMarked() {
		return marked;
	}

	public void setMarked(boolean marked) {
		this.marked = marked;
	}
}
