package days05;

/**
 * @author beom
 * @date 2026. 11. 27. 오후 4:48:05
 * @subject [문제1]
 * @content 
 */
public class Ex04_02 {

	public static void main(String[] args) {

		int n1, n2, n3, n4, n5, n6; // 로또번호 6개를 저장할 변수값
		n1 = n2 = n3 = n4 = n5 = n6 = -1;
		
		int lottoNumber; // 새로 발생시킨 로또 번호를 저장할 변수
	
		lottoNumber = (int)(Math.random()*45)+1;
		n1 = lottoNumber;
				
		while (true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n1) {
				n2 = lottoNumber;
				break;
			}
		}
		while (true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n1 && lottoNumber != n2) {
				n3 = lottoNumber;
				break;
			}
		}
		while (true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n1 && lottoNumber != n2 && lottoNumber != n3) {
				n4 = lottoNumber;
				break;
			}
		}
		while (true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n1 && lottoNumber != n2 && lottoNumber != n3 && lottoNumber != n4) {
				n5 = lottoNumber;
				break;
			}
		}
		while (true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n1 && lottoNumber != n2 && lottoNumber != n3 && lottoNumber != n4 && lottoNumber != n5) {
				n6 = lottoNumber;
				break;
			}
		}
		System.out.println(n1);
		System.out.println(n2);
		System.out.println(n3);
		System.out.println(n4);
		System.out.println(n5);
		System.out.println(n6);
	}
}
