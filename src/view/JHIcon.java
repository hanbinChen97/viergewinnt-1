package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JComponent;

public class JHIcon extends JComponent {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void paintComponent(Graphics g) {
		final Graphics2D g2d = (Graphics2D) g;

		//icon for H
		int xs[] = { 15, 22, 22, 28, 28, 35, 35, 28, 28, 22, 22, 15 };
		int ys[] = { 10, 10, 22, 22, 10, 10, 40, 40, 28, 28, 40, 40 };
		for (int i = 0; i < xs.length; i++) {
			xs[i] *= 2;
		}
		for (int i = 0; i < ys.length; i++) {
			ys[i] *= 2;
		}

		g2d.setColor(Color.ORANGE);
		g2d.fillPolygon(xs, ys, ys.length);
		g2d.setFont(new Font("Courier", Font.BOLD | Font.ITALIC, 15));

		// --Schatten--------------------------------------------------------------
		g2d.setColor(Color.GRAY);
		g2d.drawString("Was ist H ?", 10, 110);
	}

	public Dimension getPreferredSize() {
		return new Dimension(0, 100);
	}
}