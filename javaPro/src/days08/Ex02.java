package days08;

/**
 * @author beom
 * @date 2026. 12. 2. 오전 10:22:37
 * @subject 
 * @content 
 **/

public class Ex02 {

	public static void main(String[] args) {
		String card = "7655-8988-9234-5677"; // 최종 출력형태: 7655-8988-****-5677
		String [] cardArr = card.split("-");
		
		int index = (int)(Math.random()*cardArr.length);
		
		cardArr[index] = "****";
		
//		System.out.printf("%s-%s-%s-%s\n", cardArr[0], cardArr[1], cardArr[2], cardArr[3]);
		
		System.out.printf("%s", String.join("-", cardArr));


	} // main

} // class
