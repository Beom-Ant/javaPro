package days08;

public class Ex05_02 {

	public static void main(String[] args) {
		int money = 843157; // money 초기 설정
		int unit = 50000; // 화폐단위
		boolean sw = false; // 스위치 변수
		int num = 0; // 수량
		
		while (unit >= 1) { // 단위가 1원 이상일 동안 계속 반복
			num = money / unit; // 수량 = 금액 / 화폐단위 -> 843,157원 ÷ 50,000원
			System.out.printf("%d원: %d 개\n", unit, num);
			money %= unit; // 계산될 때마다 나머지 구해서 money 값에 대입함
			/*
			 if (sw == true) {
			 	unit = unit / 2; 
			 } else {
			 	unit = unit / 5; 
			 }
			 */
			unit /= sw ? 2 : 5;
			sw = !sw; // 스위치 변수 공식(껐다 켰다 껐다 켰다)
		}
	} // main
} // class
