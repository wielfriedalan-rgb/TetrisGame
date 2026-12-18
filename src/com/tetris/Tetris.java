package com.tetris;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import com.tetris.util.Constant;

public class Tetris {

	public static void main(String[] args) {
		
		SwingUtilities.invokeLater(() -> {
			String[] options = Constant.OPTIONS.clone();
			int choice = JOptionPane.showOptionDialog(
					null, 
					"Choisissez le niveau de depart :", 
					"Bienvenu ! Tetris", 
					JOptionPane.DEFAULT_OPTION, 
					JOptionPane.QUESTION_MESSAGE, 
					null, 
					options, 
					options[1]);
			
			int initialDelay;
			String initialLevel;
			
			switch(choice) {
				case 0 : initialDelay = Constant.beginnerDelay;
						initialLevel = options[0].toUpperCase();
						break;
				case 1 : initialDelay = Constant.intermediateDelay;
						initialLevel = options[1].toUpperCase();
						break;
				case 2 : initialDelay = Constant.professionalDelay;
						initialLevel = options[2].toUpperCase();
						break;
				default : initialDelay = Constant.expertDelay;
						initialLevel = options[3].toUpperCase();
						break;
			}
			
			JFrame window = new JFrame("Tetris Game : " + initialLevel);
			window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
			window.setLayout(new BorderLayout());
			
			PanelInfo panelInfo = new PanelInfo();
			PanelGame panelGame = new PanelGame(initialDelay, panelInfo);
			window.add(panelGame, BorderLayout.CENTER);
			window.add(panelInfo, BorderLayout.EAST);

			panelGame.registerWindowListener(window);
			
			window.pack();
			window.setResizable(false);
			window.setLocationRelativeTo(null);
			window.setVisible(true);
		});
	}
	
}
