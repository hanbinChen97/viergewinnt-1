package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;

public class JTitle extends JComponent {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String title = "Vier Gewinnt!";

	public void paintComponent(Graphics g) {
		final Graphics2D g2d = (Graphics2D) g;
		g2d.setFont(new Font("Courier", Font.BOLD | Font.ITALIC, 50));

		// --Schatten--------------------------------------------------------------
		g2d.setColor(Color.GRAY);
//		g2d.drawString("Vier", 48, 60);
//		g2d.drawString("Gewinnt", 48, 140);
		g2d.drawString(title, 48, 100);
		// --Text mit geänderter Schrift--------------------------------------------
		g2d.setColor(Color.BLUE);
		g2d.drawString(title, 45, 97);
//		g2d.drawString("Vier", 45, 57);
//		g2d.drawString("Gewinnt!", 45, 137);

	}

	public Dimension getPreferredSize() {
		return new Dimension(MainFrame.WIDTH, MainFrame.HEIGHT / 2);
	}
}
