package days12;

/**
 * @author beom
 * @date 2026. 12. 8. 오전 11:26:19
 * @subject static(기타제어자) 키워드 설명
 * @content 저축(Save) 클래스 선언
 */
public class Ex03 {

	public static void main(String[] args) {
		
		// 클래스 변수(static)는 "클래스명.필드명(메서드명)"
		// 인스턴스 변수는 "객체명.필드명(메서드명)"
		// System.out.println(Save.rate);
		
		// 클래스명.메서드명
		// Save.setRate(0.09);
		// System.out.println(Save.getRate());
				
		Save p1 = new Save("오영범", 1000, 0.04);
		Save p2 = new Save("이창익", 10000000, 0.04);
		Save p3 = new Save("조래현", 1000000, 0.04);
		Save p4 = new Save("누렁이", 10000000, 0.04);
				
//		Save.setRate(1.50);
		
		p1.setRate(0.07);
		
		p1.dispSave();
		p2.dispSave();
		p3.dispSave();
		p4.dispSave();
		
	} // main

} // class
