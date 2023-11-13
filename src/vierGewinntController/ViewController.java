package vierGewinntController;

import java.util.Observer;
import javax.swing.JOptionPane;
import Exception.StepBackException;
import Exception.FullColException;
import model.AudioEnum;
import model.AudiosLoader;
import view.MainFrame;
import view.GamePanel;

public enum ViewController {
	INSTANCE;
	private final String VOLLCOL = "Diese Spalte ist schon voll!";
	private final String VOLLBOARD = "Es gibt keinen Stein auf dem Spielbrett!";

	public boolean nextStep(int pos, boolean mark) {
		try {
			return GameController.INSTANCE.nextStep(pos, mark);
		} catch (FullColException e) {
			JOptionPane.showMessageDialog(MainFrame.INSTANCE.getMainFrame(), VOLLCOL);
		}
		return true;
	}

	public void stepBack() {
		try {
			GameController.INSTANCE.stepBack();
			GamePanel.INSTANCE.getJspielbrett().requestFocus();
		} catch (StepBackException e) {
			JOptionPane.showMessageDialog(MainFrame.INSTANCE.getMainFrame(), VOLLBOARD);
		}
	}

	public void giveUp() {
		GameController.INSTANCE.giveUp();
	}

	public void showWinner(String winner) {
		AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLAP.getName());

		int option = -1;
		Object[] options = { "Noch mal", "Start Menü" };
		option = JOptionPane.showOptionDialog(MainFrame.INSTANCE.getMainFrame(), winner + " gewinnt!", "Game Over",
				JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[1]);
		AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
		if (option == 0) {
			// zum neuen Spiel
			GUIController.INSTANCE.neuStart(GameController.INSTANCE.getGame());
		} else {
			// zum Start
			GUIController.INSTANCE.show(MainFrame.START);
		}
	}
	
	public void showDraw() {
		AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLAP.getName());

		int option = -1;
		Object[] options = { "Noch mal", "Start Menü" };
		option = JOptionPane.showOptionDialog(MainFrame.INSTANCE.getMainFrame(), "Game ends in a draw!", "Game Over",
				JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[1]);
		AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
		if (option == 0) {
			// zum neuen Spiel
			GUIController.INSTANCE.neuStart(GameController.INSTANCE.getGame());
		} else {
			// zum Start
			GUIController.INSTANCE.show(MainFrame.START);
		}
	}

	public void addObserver(Observer o) {
		GameController.INSTANCE.addObsever(o);
	}

}
