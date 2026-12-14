package days15;

/**
 * @author beom
 * @date 2026. 12. 11. 오후 12:18:15
 * @subject 추상 메서드, 추상 클래스 정리
 * @content abstract
 */
public class Ex05 {

	public static void main(String[] args) {

		// 업캐스팅, 매개변수 다형성 개념 설명
		//		StringBuffer seq = new StringBuffer();
		//		StringBuffer sb = new StringBuffer(seq); 

		// 추상 클래스 Player는 객체를 생성할 수 없기 때문에 에러 발생
		//		Player player = new Player();

		// 추상 클래스도 일종의 클래스이기에 업캐스팅 가능하다.
		Player player = new CDPlayer();


	} // main

} // class



// 추상 클래스 선언(추상 메서드가 없어도 추상클래스 선언 가능)
abstract class Player {  // 선수, 연주자, 참가자, [재생 장치]

	// 필드
	boolean pause; // 작동 중지
	int currentPos; // 현재 위치

	// 디폴트생성자
	public Player() {}

	// 메서드
	abstract void play(int pos);
	abstract void stop();

}

abstract class AudioPlayer extends Player {
	// 부모의 추상메서드를 오버라이딩 하지 않으면 그 자식도 자동으로 추상 클래스됨.
	@Override
	void play(int pos) {
		System.out.println("추상 메서드 play를 재정의했다.");
	}

}

class CDPlayer extends AudioPlayer {

	@Override
	void stop() {
		System.out.println("추상 메서드 stop을 재정의했다.");
	}

}