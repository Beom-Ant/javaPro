package days15;

import com.util.Graphic2D;

/**
 * @author beom
 * @date 2026. 12. 11. 오후 2:47:28
 * @subject 
 * @content 
 */
public class Ex07 {
	 
	public static void main(String[] args) {
		/*
		 *  [인터페이스]
		 *  1. 역할
		 *  	1) 두 객체를 연결하는 역할
		 *  	2) 다형성 구현하는데 주된 기술
		 *  2. 선언 형식
		 *  	public(/default) interface 인터페이스명{ }
		 *  	// 구성요소
		 *  	 1) 상수 필드
		 *  	 2) 추상 메서드
		 *  	 3) default 메서드
		 *  	 4) 정적(static) 메서드
		 *  	 5) private 메서드
		 *  	 6) private 정적(static) 메서드
		 *  3. 구현(interface) 클래스
		 */

	} // main

} // class

interface Jotto{
	public abstract void generateLottoNumbers(int[][] lotto);
	public abstract void generateOneLottoNumbers(int[] lotto);
	public abstract boolean isDuplicateLottoNumber(int [] lotto, int n,int index);
	public abstract void printOneLottoNumbers(int[] lotto) ;
	public abstract void printLottoNumbers(int[][] lotto);
}

class LottoGame implements Jotto{

	@Override
	public void generateLottoNumbers(int[][] lotto) {
		
	}

	@Override
	public void generateOneLottoNumbers(int[] lotto) {
		
	}

	@Override
	public boolean isDuplicateLottoNumber(int[] lotto, int n, int index) {
		return false;
	}

	@Override
	public void printOneLottoNumbers(int[] lotto) {
		
	}

	@Override
	public void printLottoNumbers(int[][] lotto) {
		
	}
	
}
