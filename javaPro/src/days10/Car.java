package days10;

// 신형 자동차 클래스 선언 부분
public class Car {

	// 클래스의 구성 요소 "멤버" = 멤버변수(필드) + 멤버함수(메서드=목적)
	public String name; 		 // 차 이름
	public int speed; 	 		 // 차 속도
	public int wheelCount = 4;  // 바퀴 수
	
	
	// 멤버함수(메서드=목적)
	// 출발 메서드
	public void go() {
        System.out.println("자동차가 출발합니다.");
    }

    // 정지 메서드
	public void stop() {
        System.out.println("자동차가 정지합니다.");
    }
    
    // 자동차 정보를 출력하는 메서드
	public void dispCarInfo() {
    	System.out.printf("🥴 차이름: %s, 차속도: %d, 바퀴수: %d\n", name, speed, wheelCount);
    }
	
	
}
