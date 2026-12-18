package com.tetris;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;

import com.tetris.util.Constant;

public class PanelInfo extends JPanel{

	private int score = 0;
	private int level = 1;
	private int[][] nextPiece;
	private int[][] reservePiece;
	private int nextPieceColorIndex;
	private int reservePieceColorIndex;
	private List<Integer> bestScores = new ArrayList<>();
	private static final long serialVersionUID = 1L;
	
	public PanelInfo() {
		setPreferredSize(new Dimension(Constant.INFO_COLUMNS, 20 * Constant.CASE_SIZE));
		setBackground(new Color(38, 38, 52));
	}
	
	public void update(int score, int level, int[][] nextPiece, int nextPieceColorIndex, int[][] reservePiece, int reservePieceColorIndex, List<Integer> bestScores) {
		this.score = score;
		this.level = level;
		this.nextPiece = nextPiece;
		this.nextPieceColorIndex = nextPieceColorIndex;
		this.reservePiece = reservePiece;
		this.reservePieceColorIndex = reservePieceColorIndex;
		this.bestScores = new ArrayList<>(bestScores);
		repaint();
	}

	@Override
	protected void paintComponent(Graphics graphics) {
		super.paintComponent(graphics);
		Graphics2D g = (Graphics2D) graphics.create();
		g.setColor(Color.WHITE);
		g.setFont(new Font("SansSerif", Font.BOLD, Constant.FONT_SIZE));
		
		g.drawString("Score : " + this.score, Constant.LINE_ORIGIN, Constant.CASE_SIZE);
		g.drawString("Level : " + level, Constant.LINE_ORIGIN, 2 * Constant.CASE_SIZE);
		
		g.drawString("Next :", Constant.LINE_ORIGIN, 3 * Constant.CASE_SIZE);
		if(nextPiece!=null) {
			for(int line=0; line<nextPiece.length; line++) {
				for(int column=0; column<nextPiece[line].length; column++) {
					if(nextPiece[line][column]==1) {
						int x = Constant.LINE_ORIGIN + column * Constant.CASE_SIZE;
						int y = (4 * Constant.CASE_SIZE) + line * Constant.CASE_SIZE;
						g.setColor(Constant.COLORS[nextPieceColorIndex]);
						g.fillRect(x, y, Constant.CASE_SIZE, Constant.CASE_SIZE);
						g.setColor(Color.BLACK);
						g.drawRect(x, y, Constant.CASE_SIZE, Constant.CASE_SIZE);
					}
				}
			}
		}

		g.setColor(Color.WHITE);
		g.setFont(new Font("SansSerif", Font.BOLD, Constant.FONT_SIZE));
		g.drawString("Reserve :", Constant.LINE_ORIGIN, 9 * Constant.CASE_SIZE);
		if(reservePiece!=null) {
			for(int line=0; line<reservePiece.length; line++) {
				for(int column=0; column<reservePiece[line].length; column++) {
					if(reservePiece[line][column]==1) {
						int x = Constant.LINE_ORIGIN + column * Constant.CASE_SIZE;
						int y = (10 * Constant.CASE_SIZE) + line * Constant.CASE_SIZE;
						g.setColor(Constant.COLORS[reservePieceColorIndex]);
						g.fillRect(x, y, Constant.CASE_SIZE, Constant.CASE_SIZE);
						g.setColor(Color.BLACK);
						g.drawRect(x, y, Constant.CASE_SIZE, Constant.CASE_SIZE);
					}
				}
			}
		}
		
		g.setColor(Color.WHITE);
		g.setFont(new Font("SansSerif", Font.BOLD, Constant.FONT_SIZE));
		g.drawString("Meilleurs Scores :", Constant.LINE_ORIGIN, 14 * Constant.CASE_SIZE);
		for(int i=0; i<bestScores.size(); i++){
			g.drawString(Integer.toString(bestScores.get(i)), Constant.LINE_ORIGIN, (15 + i) * Constant.CASE_SIZE);
		}
		
		g.dispose();
	}
	
}
