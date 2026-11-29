package com.tetris.util;

public class Constant {

/*	unite variables utilise dans le programme entier : */
	
	public static final int CASE_SIZE = 30;
	public static final int COLUMNS = 10;
	public static final int LINES = 20;
	public static final int beginnerDelay = 700;
	public static final int intermediateDelay = 450;
	public static final int professionalDelay = 200;
	public static final int delayLimiter = 100;
	public static final int coefficientScore = 100;
	public static final int coefficientScoreBonus = 50;
	public static final int decrementTime = 20;
	public static final String[] OPTIONS = {"Debutant", "Intermediaire", "Professionnel"};
	public static final String[] GAMEOVER = {"Rejouer", "Annuler"};
	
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
			//J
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
	
}
