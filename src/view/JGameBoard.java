package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import java.util.Observable;
import java.util.Observer;

import model.ColorEnum;
import model.AudioEnum;
import model.AudiosLoader;
import model.Game;
import model.GameBoard;
import model.Stone;
import vierGewinntController.ViewController;

public class JGameBoard extends JPanel implements Observer {
	private static final long serialVersionUID = 1L;
	private static final int STONERADIUS = 48;
	private static final int GAP = 2;
	static final int HEIGHT = (GameBoard.COL + 1) * (GAP + STONERADIUS) + GAP;
	static final int WIDTH = (GameBoard.COL + 1) * (GAP + STONERADIUS) + GAP;

	private GameBoard gameBoard = null;
	private int nextStone = 0;
	private PointMoveListener mouseListner = new PointMoveListener();
	private MyKeyListner keyListener = new MyKeyListner();

	public Dimension getPreferredSize() {
		return new Dimension(WIDTH, HEIGHT);
	}

	private final class PointMoveListener extends MouseAdapter {
		@Override
		public void mouseMoved(MouseEvent e) {
			int temp = e.getX() / 50;
			if (temp > -1 && temp < 7 && temp != nextStone) {
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				nextStone = temp;
				repaint();
			}
		}

		@Override
		public void mouseClicked(MouseEvent e) {
			ViewController.INSTANCE.nextStep(e.getX() / 50, false);
		}
	}

	private final class MyKeyListner extends KeyAdapter {
		@Override
		public void keyPressed(KeyEvent e) {
			switch (e.getKeyCode()) {
			case KeyEvent.VK_LEFT:
			case KeyEvent.VK_A:
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				if (nextStone > 0) {
					nextStone--;
				}
				repaint();
				break;
			case KeyEvent.VK_RIGHT:
			case KeyEvent.VK_D:
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				if (nextStone < 6) {
					nextStone++;
				}
				repaint();
				break;
			case KeyEvent.VK_SPACE:
			case KeyEvent.VK_ENTER:
				ViewController.INSTANCE.nextStep(nextStone, false);
				break;
			case KeyEvent.VK_H:
				ViewController.INSTANCE.nextStep(nextStone, true);
				break;
			}
		}
	}

	public JGameBoard() {
		addListeners();
	}

	public void addListeners() {
		addMouseMotionListener(mouseListner);
		addMouseListener(mouseListner);
		addKeyListener(keyListener);
	}

	@Override
	public void update(Observable o, Object arg) {
		Game game = (Game) o;

		if (game.getWinner() != null) {
			ViewController.INSTANCE.showWinner(game.getWinner());
		} else {
			gameBoard = game.getLastGameBoard();
			repaint();
		}
	}

	protected void paintComponent(Graphics g) {
		final Graphics2D g2d = (Graphics2D) g;

		// Hintergrund erstellen
		g.setColor(ColorEnum.BOARDBG.getColor());
		g.fillRoundRect(0, 0, WIDTH, HEIGHT, 25, 25);

		// Spielsteine erstellen
		for (int i = 0; i < gameBoard.getStones().length; i++) {
			paintSpielstein(g2d, gameBoard.getStones()[i]);
		}

		// oberen Spielstein erstellen
		paintSpielstein(g2d, nextStone, -1, gameBoard.getNextColor(), false);
	}

	public void paintSpielstein(Graphics2D g2d, int col, int row, ColorEnum color, boolean mark) {
		g2d.setColor(color.getColor());
		int x = GAP + col * (STONERADIUS + GAP);
		int y = GAP + (row + 1) * (STONERADIUS + GAP);
		g2d.fillOval(GAP + col * (STONERADIUS + GAP), GAP + (row + 1) * (STONERADIUS + GAP), STONERADIUS, STONERADIUS);
		if (mark) {
			int xs[] = { 15, 22, 22, 28, 28, 35, 35, 28, 28, 22, 22, 15 };
			int ys[] = { 10, 10, 22, 22, 10, 10, 40, 40, 28, 28, 40, 40 };
			for (int i = 0; i < xs.length; i++) {
				xs[i] += x;
			}
			for (int i = 0; i < ys.length; i++) {
				ys[i] += y;
			}

			g2d.setColor(Color.WHITE);
			g2d.fillPolygon(xs, ys, ys.length);
		}
	}

	public void paintSpielstein(Graphics2D g2d, Stone spielstein) {
		paintSpielstein(g2d, spielstein.getCol(), spielstein.getRow(), spielstein.getColor(), spielstein.isMarked());

	}

}