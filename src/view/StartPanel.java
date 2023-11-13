package view;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.AudioEnum;
import model.AudiosLoader;
import model.ColorEnum;
import vierGewinntController.GUIController;

public enum StartPanel {
	INSTANCE;
	private static final Dimension BTNSIZE = new Dimension(100, 35);
	private JPanel startpanel;
	private Box btnBox;
	private JTitle title;
	private JButton pvp;
	private JButton pvc;
	private JButton back;

	public JPanel getPanel() {
		return startpanel;
	}

	public void init() {
		startpanel = new JPanel();
		btnBox = Box.createHorizontalBox();
		title = new JTitle();
		pvp = new JButton("PvP");
		pvc = new JButton("PvC");
		back = new JButton("Abbrechen");
		
		pvp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				GUIController.INSTANCE.showGame(-1, 0);
			}
		});

		pvc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				
				// zeige das Stufepanel
				Object[] levelOptions = { "Leicht", "Mittelmäßig", "Schwer", "Abbrechen" };
				int level = JOptionPane.showOptionDialog(MainFrame.INSTANCE.getMainFrame(), "Wählen Sie eine Stufe:",
						"Stufe", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, levelOptions,
						levelOptions[3]);
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());

				if (level == 3 || level == -1) {
					// zurück zum Start
					GUIController.INSTANCE.show(MainFrame.START);
				} else {
					// zum Wahl der Ordnug
					Object[] folgeOptions = { "Ich", "Computer", "Abbrechen" };
					int order = JOptionPane.showOptionDialog(MainFrame.INSTANCE.getMainFrame(),
							"Wer spielt als den Erster?", "", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE,
							null, folgeOptions, folgeOptions[2]);
					AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());

					if (order == 2 || order == -1) {
						// zurück zum Start
						GUIController.INSTANCE.show(MainFrame.START);
					} else {
						// zum Spiel
						GUIController.INSTANCE.showGame(level, order);
					}
				}
			}
		});

		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				GUIController.INSTANCE.backToCollection();
			}
		});

		pvp.setBorder(BorderFactory.createRaisedBevelBorder());
		pvp.setPreferredSize(BTNSIZE);
		pvp.setMaximumSize(BTNSIZE);

		pvc.setBorder(BorderFactory.createRaisedBevelBorder());
		pvc.setPreferredSize(BTNSIZE);
		pvc.setMaximumSize(BTNSIZE);

		back.setBorder(BorderFactory.createRaisedBevelBorder());
		back.setPreferredSize(BTNSIZE);
		back.setMaximumSize(BTNSIZE);

		btnBox.add(Box.createHorizontalStrut(MainFrame.WIDTH / 10));
		btnBox.add(pvp);
		btnBox.add(Box.createHorizontalGlue());
		btnBox.add(pvc);
		btnBox.add(Box.createHorizontalGlue());
		btnBox.add(back);
		btnBox.add(Box.createHorizontalStrut(MainFrame.WIDTH / 10));

		startpanel.setBackground(ColorEnum.GAMEBG.getColor());
		startpanel.setLayout(new BoxLayout(startpanel, BoxLayout.Y_AXIS));
		startpanel.add(Box.createVerticalStrut(30));
		startpanel.add(title);
		startpanel.add(btnBox);
		startpanel.add(Box.createVerticalStrut(MainFrame.HEIGHT / 5));
	}

}
