package com.util;

public class Graphic2D {  // 라이브러리 클래스

	public static void drawLine(int n, String style) {
		System.out.print("=");
		for (int i = 1; i <= n; i++) {
			System.out.print(style);
		}
			System.out.println("=");
	}

	public static void drawLine(int n) {
		System.out.print("=");
		for (int i = 1; i <= n; i++) {
			System.out.print("-");
		}
			System.out.println("=");
	}
	
	public static void drawLine() {
		System.out.println("=--------------=");
	}

}