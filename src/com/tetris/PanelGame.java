package com.tetris;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.util.prefs.Preferences;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import com.tetris.util.Constant;
import com.tetris.util.Util;

public class PanelGame extends JPanel {
	
	private static final long serialVersionUID = 1L;
	private int[][] piece;
	private int[][] nextPiece;
	private int pieceX, pieceY;
	private int pieceColorIndex;
	private int nextPieceColorIndex;
	private int[][] stage = new int[Constant.LINES][Constant.COLUMNS];
	private int score = 0;
	private int level = 1;
	private int initialDelay;
	private int delay;
	private PanelInfo panelInfo;
	private int bestScore;
	private Timer timeDown = new Timer(delay, e -> {
		if(canPut(piece, pieceX, pieceY + 1)) {
			pieceY++;
		} else {
			fixPiece();
			int removedLine = clearCompletedLines();
			score += removedLine * Constant.coefficientScore;
			if(removedLine>0) {
				level += removedLine;
				delay = Math.max(Constant.delayLimiter, delay - removedLine * Constant.decrementTime);
				score += (removedLine - 1) * Constant.coefficientScoreBonus;
				((Timer) e.getSource()).setDelay(delay);
			}
			newPiece();
			if(!canPut(piece, pieceX, pieceY)) {
				((Timer) e.getSource()).stop();
				if(score>bestScore) {
					bestScore = score;
					Preferences.userNodeForPackage(Tetris.class).putInt("bestScore", bestScore);
				}
				System.out.println("Partie Termine !");
				String[] gameOver = Constant.GAMEOVER.clone();
				int choice = JOptionPane.showOptionDialog(
						this,
						"Partie Termine !\nScore : " + score,
						"Game Over",
						JOptionPane.DEFAULT_OPTION,
						JOptionPane.QUESTION_MESSAGE,
						null,
						gameOver,
						gameOver[1]);
				if(choice == 0) restart();
			}
		}
		repaint();
	});
	
	
	public PanelGame(int initialDelay, PanelInfo panelInfo) {
		this.panelInfo = panelInfo;
		this.initialDelay = initialDelay;
		this.delay = initialDelay;
		this.bestScore = Preferences.userNodeForPackage(Tetris.class).getInt("bestScore", 0);

		setPreferredSize(new Dimension(
			Constant.COLUMNS * Constant.CASE_SIZE,
			Constant.LINES * Constant.CASE_SIZE
		));
		setBackground(new Color(25, 25, 35));
		
		linkKey("LEFT", "left", -1, 0);
		linkKey("RIGHT", "right", 1, 0);
		linkKey("DOWN", "down", 0, 1);
		linkKey("UP", "up");
		linkKey("ESCAPE", "pause");
		linkKey("SPACE", "hard_drop");
		
		newPiece();
		
		timeDown.setDelay(delay);
		timeDown.start();
	}
	
	
	private void restart() {
		System.out.println("Nouvelle Partie Relancee !");
		for(int line=0; line<Constant.LINES; line++) {
			for(int column=0; column<Constant.COLUMNS; column++) {
				stage[line][column] = 0;
			}
		}
		score = 0;
		level = 1;
		nextPiece = null;
		delay = initialDelay;
		newPiece();
		timeDown.setDelay(delay);
		timeDown.start();
		repaint();
	}
	
	private boolean canPut(int[][] form, int x, int y) {
		int nColumns = stage[0].length;
		int nLines = stage.length;
		for(int line=0; line<form.length; line++) {
			for(int column=0; column<form[line].length; column++) {
				if(form[line][column] == 0) {
					continue;
				}
				int caseX = x + column;
				int caseY = y + line;
				if(caseX < 0 || caseX >= nColumns || caseY < 0 || caseY >= nLines) {
					return false;
				}
				if(stage[caseY][caseX] != 0) {
					return false;
				}
			}
		}
		return true;
	}
	
	private void linkKey(String key, String actionName, int dx, int dy) {
		getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
			.put(KeyStroke.getKeyStroke(key), actionName);
		getActionMap().put(actionName, new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				movePiece(dx, dy);
			}
		});
	}
	private void linkKey(String key, String actionName) {
		getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
			.put(KeyStroke.getKeyStroke(key), actionName);
		getActionMap().put(actionName, new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if(actionName=="up") {
					int[][] rotatePiece = Util.rotatePiece(piece);
					if(canPut(rotatePiece, pieceX, pieceY)) {
						piece = rotatePiece;
						repaint();
					}
				} else if(actionName=="pause") {
					setPause();
					repaint();
				} else if(actionName=="hard_drop"){
					while(canPut(piece, pieceX, pieceY + 1)){
						pieceY++;
					}
					repaint();
				}
			}
		});
	}
	
	private void setPause() {
		timeDown.stop();
		JDialog pauseDialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Pause", true);
		pauseDialog.setLayout(new BorderLayout());
		pauseDialog.getContentPane().setBackground(new Color(38, 38, 52));

		JLabel message = new JLabel("Partie en pause", SwingConstants.CENTER);
		message.setForeground(Color.WHITE);
		message.setFont(new Font("SansSerif", Font.BOLD, 18));
		
		JButton continueBtn = new JButton("Continuer");
		continueBtn.addActionListener(e -> {
			pauseDialog.dispose();
			timeDown.start();
		});

		pauseDialog.getRootPane().registerKeyboardAction(
			e -> continueBtn.doClick(),
			KeyStroke.getKeyStroke("ESCAPE"),
			JComponent.WHEN_IN_FOCUSED_WINDOW
		);

		JButton newGameBtn = new JButton("Recommencer");
		newGameBtn.addActionListener(e -> {
			pauseDialog.dispose();
			restart();
		});

		JButton exitBtn = new JButton("Quitter");
		exitBtn.addActionListener(e -> System.exit(0));

		JPanel buttons = new JPanel();
		buttons.add(continueBtn);
		buttons.add(newGameBtn);
		buttons.add(exitBtn);
		
		pauseDialog.add(message, BorderLayout.CENTER);
		pauseDialog.add(buttons, BorderLayout.SOUTH);
		pauseDialog.setSize(400
			, 150);
		pauseDialog.setLocationRelativeTo(this);
		pauseDialog.setVisible(true);
	}
	
	private void movePiece(int dx, int dy) {
		int newX = pieceX + dx;
		int newY = pieceY + dy;
		if(canPut(piece, newX, newY)) {
			pieceX = newX;
			pieceY = newY;
			repaint();
		}
	}
	
	private int[][] randomPiece(){
		int index = (int) (Math.random() * Constant.FORMES.length);
		int[][] form = new int[Constant.FORMES[index].length][];
		for(int i=0; i<Constant.FORMES[index].length; i++) {
			form[i] = Constant.FORMES[index][i].clone();
		}
		nextPieceColorIndex = index;
		return form;
	}
	
	private void newPiece() {
		if(nextPiece == null) {
			nextPiece = randomPiece();
		}
		piece = nextPiece;
		pieceColorIndex = nextPieceColorIndex;
		nextPiece = randomPiece();
		pieceX = (int) (Math.random() * (Constant.COLUMNS - piece[0].length + 1));
		pieceY = 0;
		panelInfo.update(score, level, nextPiece, nextPieceColorIndex, bestScore);
	}
	
	private void fixPiece() {
		for(int line=0; line<piece.length; line++) {
			for(int column=0; column<piece[line].length; column++) {
				if(piece[line][column] == 1) {
					stage[pieceY + line][pieceX + column] = pieceColorIndex + 1;
				}
			}
		}
	}
	
	private int clearCompletedLines() {
		int destination = Constant.LINES - 1;
		int count = 0;
		for(int line = Constant.LINES - 1; line >= 0; line--) {
			boolean complete = true;
			for(int column = 0; column < Constant.COLUMNS; column++) {
				if(stage[line][column] == 0) {
					complete = false;
					break;
				}
			}
			if(!complete) {
				if(destination != line) {
					for(int column = 0; column < Constant.COLUMNS; column++) {
						stage[destination][column] = stage[line][column];
					}
				}
				destination--;
			} else {
				count++;
			}
		}
		while(destination >= 0) {
			for(int column = 0; column < Constant.COLUMNS; column++) {
				stage[destination][column] = 0;
			}
			destination--;
		}
		return count;
	}
	
	@Override
	protected void paintComponent(Graphics graphics) {
		super.paintComponent(graphics);
		Graphics2D g = (Graphics2D) graphics.create();
		g.setColor(new Color(70, 70, 85));
		
		//Dessin des reperes
		for(int colonne=0; colonne<=Constant.COLUMNS; colonne++) { //	lignes verticales de la grille
			int x = colonne * Constant.CASE_SIZE;
			g.drawLine(x, 0, x, Constant.LINES * Constant.CASE_SIZE);
		}
		for(int ligne=0; ligne<=Constant.LINES; ligne++) { //	lignes horizontales de la grille
			int y = ligne * Constant.CASE_SIZE;
			g.drawLine(0, y, Constant.COLUMNS * Constant.CASE_SIZE, y);
		}
		
		int lines = stage.length;
		int columns = stage[0].length;
		for(int line=0; line<lines; line++) {
			for(int column=0; column<columns; column++) {
				int x = column * Constant.CASE_SIZE;
				int y = line * Constant.CASE_SIZE;
				if(stage[line][column] != 0) {
					g.setColor(Constant.COLORS[stage[line][column] - 1]);
					g.fillRect(x,  y,  Constant.CASE_SIZE, Constant.CASE_SIZE);
				}
				g.setColor(Color.BLACK);
				g.drawRect(x, y, Constant.CASE_SIZE, Constant.CASE_SIZE);
			}
		}
		
	//	Affichage d'une case
		for(int line=0; line<piece.length; line++) {
			for(int column=0; column<piece[line].length; column++) {
				if(piece[line][column]==1) {
					int x = (pieceX + column) * Constant.CASE_SIZE;
					int y = (pieceY + line) * Constant.CASE_SIZE;
					
					g.setColor(Constant.COLORS[pieceColorIndex]);
					g.fillRect(x, y, Constant.CASE_SIZE, Constant.CASE_SIZE);
					
					g.setColor(Color.BLACK);
					g.drawRect(x, y, Constant.CASE_SIZE, Constant.CASE_SIZE);
				}
			}
		}
		
		g.dispose();
	}
	
}
