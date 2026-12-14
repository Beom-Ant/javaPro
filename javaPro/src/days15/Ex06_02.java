package days15;

/**
 * @author beom
 * @date 2026. 12. 11. 오후 2:25:21
 * @subject 
 * @content 
 */
public class Ex06_02 {

	public static void main(String[] args) {
		// 클래스 설계 샘플..
		// 게임 관련 클래스 설계...(가정)

	} // main

} // class

/*
// 탱크, 수송선, 해병대원 등 모든 유닛이 가지는 공통 요소는 멤버를 선언한 추상 클래스
abstract class Unit{

	// 필드
	int x;
	int y;

	// 메서드
	abstract void move(int x, int y); // 움직이다
	abstract void stop() ; // 멈추다
}

// 탱크
class Tank extends Unit {

	// 공격 모드로 변환 메서드
	void modeChange() {
		// 공격 <-> 이동 모드 변경
	}

	@Override
	void move(int x, int y) {

	}

	@Override
	void stop() {

	}
}

// 수송선
class DropShip extends Unit{

	// 유닛 싣는 작업
	void load() {}
	// 유닛 내리는 작업
	void unload() {}
	@Override
	void move(int x, int y) {

	}
	@Override
	void stop() {

	}
}

// 해병대원
class Marine extends Unit{

	void stimPack() {
		// 에너지, 체력, 공격속도, 능력
	}

	@Override
	void move(int x, int y) {

	}

	@Override
	void stop() {

	}
}
*/