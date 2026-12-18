package com.tetris.util;

import java.awt.Color;

public class Constant {

/*	unite variables utilise dans le programme entier : */
	
	public static final int CASE_SIZE = 30;
	public static final int COLUMNS = 10;
	public static final int LINES = 20;
	public static final int beginnerDelay = 800;
	public static final int intermediateDelay = 500;
	public static final int professionalDelay = 300;
	public static final int expertDelay = 150;
	public static final int delayLimiter = 150;
	public static final int expertDelayLimiter = 70;
	public static final int delayLockTimer = 60;
	public static final int expertDelayLockTimer = 50;
	public static final int coefficientScore = 100;
	public static final int coefficientScoreBonus = 50;
	public static final int decrementTime = 20;
	public static final String[] OPTIONS = {"Debutant", "Intermediaire", "Professionnel", "Expert"};
	public static final String[] GAMEOVER = {"Rejouer", "Annuler"};
	public static final int[] OFFSET = {0,-1, 1};
	
	// PanelInfo
	public static final int FONT_SIZE = 16;
	public static final int LINE_ORIGIN = 15;
	public static final int INFO_COLUMNS = 160;
	
	public static final int[][][] FORMES = {
			//T
			{
				{0,1,0},
				{1,1,1},
				{0,0,0}
			},
			//L
			{
				{1,0,0},
				{1,0,0},
				{1,1,0}
			},
			//J
			{
				{0,0,1},
				{0,0,1},
				{0,1,1}
			},
			//S
			{
				{0,1,1},
				{1,1,0},
				{0,0,0}
			},
			//Z
			{
				{1,1,0},
				{0,1,1},
				{0,0,0}
			},
			//O
			{
				{1,1,0},
				{1,1,0},
				{0,0,0}
			},
			//I
			{
				{0,0,0},
				{1,1,1},
				{0,0,0}
			}
	};

	public static final Color[] COLORS = {
			new Color(160, 0, 200), //T
			new Color(255, 140, 0), //L
			new Color(30, 100, 220), //J
			new Color(0, 200, 0), //S
			new Color(220, 20, 20), //Z
			new Color(255, 220, 0), //O
			Color.CYAN //I
	};
	
}
