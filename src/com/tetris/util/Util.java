package com.tetris.util;

public class Util {

	public static int[][] rotatePiece(int[][] piece){
		int[][] rotateForm = new int[3][3];
		for(int i=0; i<piece.length; i++) {
			int k = 2;
			for(int j=0; j<piece[i].length; j++) {
				rotateForm[j+k][i] = piece[i][j];
				k-=2;
			}
		}
		return rotateForm;
	}
	
}
