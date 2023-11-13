package model;

import java.awt.Color;

public enum ColorEnum {
	GRAY(new Color(220, 220, 220)), RED(new Color(212, 48, 48)), ORANGE(new Color(255, 141, 26)),
	GAMEBG(new Color(255, 230, 190)), BOARDBG(new Color(255, 250, 220));
	private final Color color;

	private ColorEnum(Color color) {
		this.color = color;
	}
	
	public Color getColor() {
		return color;
	}

}