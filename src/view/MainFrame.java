package view;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import vierGewinntController.GUIController;

public enum MainFrame {
	INSTANCE;
	public static final int WIDTH = GamePanel.WIDTH + GamePanel.BTNSIZE.width + 20;
	public static final int HEIGHT = GamePanel.HEIGHT + 40;
	public static final String START = "start";
	public static final String GAME = "game";
	
	private JFrame mainFrame;
	private JPanel mainPanel;
	private CardLayout panels;

	public CardLayout getPanels() {
		return panels;
	}

	public JPanel getMainPanel() {
		return mainPanel;
	}

	public JFrame getMainFrame() {
		return mainFrame;
	}

	public void init(JFrame collection) {
		mainFrame = new JFrame("Vier Gewinnt");
		mainPanel = new JPanel();
		panels = new CardLayout();
		
		mainPanel.setLayout(panels);

		StartPanel.INSTANCE.init();
		mainPanel.add(MainFrame.START, StartPanel.INSTANCE.getPanel());

		GamePanel.INSTANCE.init();
		mainPanel.add(MainFrame.GAME, GamePanel.INSTANCE.getPanel());

		GUIController.INSTANCE.setCollection(collection);
		GUIController.INSTANCE.showStart();
	}
}
