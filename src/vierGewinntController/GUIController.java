package vierGewinntController;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

import model.AudioEnum;
import model.AudiosLoader;
import model.Game;
import view.MainFrame;
import view.GamePanel;

public enum GUIController {
	INSTANCE;
	private JFrame collection;

	public void setCollection(JFrame collection) {
		this.collection = collection;
	}

	public void show(String panel) {
		MainFrame.INSTANCE.getPanels().show(MainFrame.INSTANCE.getMainPanel(), panel);
	}

	public void showStart() {
		show(MainFrame.START);
	}

	public void showGame(int level, int order) {
		GameController.INSTANCE.newGame(level, order);
		if (order == 1) {
			AudiosLoader.INSTANCE.loadAudio(AudioEnum.DROP.getName());
		}
		ViewController.INSTANCE.addObserver(GamePanel.INSTANCE.getJspielbrett());

		// Für erste paint(), müssen ein mal setChanged() und notifyObservers()
		// aufgerufen werden.
		GameController.INSTANCE.getGame().changeAndNotify();
		show(MainFrame.GAME);

		// Fokusiere in JSpielbrett, weil KeyListner in JSPielbrett ist.
		GamePanel.INSTANCE.getJspielbrett().requestFocus();
	}

	public void neuStart(Game spiel) {
		showGame(spiel.getLevel(), spiel.getOrder());
	}

	public void backToCollection() {
		MainFrame.INSTANCE.getMainFrame().dispose();
		if (collection != null) {
			collection.setVisible(true);
		}
	}

	public void start(JFrame cFrame) {
		MainFrame.INSTANCE.init(cFrame);

		JFrame mainFrame = MainFrame.INSTANCE.getMainFrame();
		mainFrame.setSize(MainFrame.WIDTH, MainFrame.HEIGHT);
		mainFrame.getContentPane().add(MainFrame.INSTANCE.getMainPanel());
		mainFrame.setResizable(false);
		mainFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		mainFrame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				super.windowClosing(e);
				if (cFrame != null) {
					cFrame.setVisible(true);
				}
			}
		});
		mainFrame.setVisible(true);

		Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
		mainFrame.setLocation((screen.width - MainFrame.WIDTH) / 2, (screen.height - MainFrame.HEIGHT) / 2);
	}

}
