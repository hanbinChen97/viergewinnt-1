package view;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

import model.AudioEnum;
import model.AudiosLoader;
import model.ColorEnum;
import vierGewinntController.GUIController;
import vierGewinntController.GameController;
import vierGewinntController.ViewController;

public enum GamePanel{
	INSTANCE;
	public static final int HEIGHT = JGameBoard.HEIGHT;
	public static final int WIDTH = JGameBoard.WIDTH;
	public static final Dimension BTNSIZE = new Dimension(110, 35);
	
	private JPanel panel;
	private Box gameBox;
	private JGameBoard gameBoard;
	private Box btnBox;
	private JHIcon icon;
	private JButton newStart;
	private JButton stepback;
	private JButton giveUp;
	private JButton back;

	public JPanel getPanel() {
		return panel;
	}

	public JGameBoard getJspielbrett() {
		return gameBoard;
	}
	
	public void init(){
		panel = new JPanel();
		gameBox = Box.createVerticalBox();
		gameBoard = new JGameBoard();
		btnBox = Box.createVerticalBox();
		icon = new JHIcon();
		newStart = new JButton("Neu Starten");
		stepback = new JButton("Zurücknehmen");
		giveUp = new JButton("Aufgeben");
		back = new JButton("Abbrechen");
		
		newStart.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				try {
					GUIController.INSTANCE.neuStart(GameController.INSTANCE.getGame());
				} catch (Exception e1) {
					e1.printStackTrace();
				};
			}
		});
		
		stepback.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				ViewController.INSTANCE.stepBack();
			}
		});
		
		giveUp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				try {
					ViewController.INSTANCE.giveUp();
				} catch (Exception e1) {
					e1.printStackTrace();
				}
			}
		});
		
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AudiosLoader.INSTANCE.loadAudio(AudioEnum.CLICK.getName());
				GUIController.INSTANCE.showStart();
			}
		});
		
		newStart.setBorder(BorderFactory.createRaisedBevelBorder());
		newStart.setMaximumSize(BTNSIZE);
		newStart.setPreferredSize(BTNSIZE);
		
		stepback.setBorder(BorderFactory.createRaisedBevelBorder());
		stepback.setMaximumSize(BTNSIZE);
		stepback.setPreferredSize(BTNSIZE);
		
		giveUp.setBorder(BorderFactory.createRaisedBevelBorder());
		giveUp.setMaximumSize(BTNSIZE);
		giveUp.setPreferredSize(BTNSIZE);
		
		back.setBorder(BorderFactory.createRaisedBevelBorder());
		back.setMaximumSize(BTNSIZE);
		back.setPreferredSize(BTNSIZE);
		

		btnBox.add(icon);
		btnBox.add(Box.createVerticalGlue());
		btnBox.add(newStart);
		btnBox.add(Box.createVerticalGlue());
		btnBox.add(stepback);
		btnBox.add(Box.createVerticalGlue());
		btnBox.add(giveUp);
		btnBox.add(Box.createVerticalGlue());
		btnBox.add(back);
		btnBox.add(Box.createVerticalStrut(10));
		
		gameBox.add(Box.createVerticalGlue());
		gameBox.add(gameBoard);

		
		panel.setBackground(ColorEnum.GAMEBG.getColor());
		panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
		panel.add(gameBox);
		panel.add(btnBox);
		
	}
}
