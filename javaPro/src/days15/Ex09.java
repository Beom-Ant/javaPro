package days15;

import days12.Point;

/**
 * @author beom
 * @date 2026. 12. 11. 오후 4:10:58
 * @subject 
 * @content 
 */
public class Ex09 {

	public static void main(String[] args) {
		// 인터페이스, 클래스 사용하는 예제
		
	} // main

} // class

abstract class Unit{
	
	// 필드
	Point p; // 현재 유닛의 위치값
	int currentHP; // 현재 유닛의 체력
	// 생성자	
	// 메서드

}

// 땅, 하늘 유닛 구별 용도
class AirUnit extends Unit{
}
class GroundUnit extends Unit{
}

// 움직이는 기능이 있는~
interface Movable{
	void move(int x, int y);
}

// 공격할 기능이 있는~
interface Attackable{
	void attack(Unit unit); // 매개변수 다형성
}

// 수송선에 태우고 내리는 기능이 있는~
interface Loadable{
	void Loading(); 
	void Unloading();
}

// 인터페이스끼리 상속 가능하고, extends 사용한다.
// 인터페이스는 다중 상속 가능하다.
interface fightable extends Movable, Attackable{
	
}

class Fighter implements fightable{
	@Override
	public void move(int x, int y) {
	}
	@Override
	public void attack(Unit unit) {
	}

} // fighter 클래스

// 탱크 유닛
class Tank extends GroundUnit implements fightable, Repairable{

	@Override
	public void move(int x, int y) {
		// 탱크 움직임 구현
	}

	@Override
	public void attack(Unit unit) {
		// 탱크 공격 기능 구현
	}
	
} // Tank class

// 기본 보병 유닛
class Marine extends Unit implements fightable{

	@Override
	public void move(int x, int y) {
		// 보병 움직임 구현		
	}

	@Override
	public void attack(Unit unit) {
		// 보병 공격 기능 구현
	}
	
} // Marine class

// 수송선 유닛
class Dropship extends AirUnit implements Movable, Loadable, Repairable{

	@Override
	public void move(int x, int y) {
		// 수송선 움직임 구현		
	}

	@Override
	public void Loading() {
		// 수송선 태우는 기능 구현
	}

	@Override
	public void Unloading() {
		// 수송선 내리는 기능 구현
	}
	
} // Dropship class

interface Repairable{
	
}

// SCV 유닛: 건축 기능, 수리
class SCV extends GroundUnit implements fightable, Repairable{

	public void repair(Repairable fixer) { // 매개변수 다형성
		if (fixer instanceof Tank) {
			Tank t = (Tank)fixer; // 다운캐스팅
			// 탱크 수리처리
		} else if (fixer instanceof Dropship){
			Dropship ds = (Dropship)fixer;
			// 수송선 수리처리
		} else if(fixer instanceof SCV) {
			SCV scv = (SCV)fixer;
			// scv 수리처리
		}
	}
	
	@Override
	public void move(int x, int y) {
		// SCV 움직임 구현
	}

	@Override
	public void attack(Unit unit) {
		// SCV 공격 기능 구현
	}
	
} // SCV class










/* [fighter는 'movable' 을 구현할 수 있다.]
class fighter implements Movable{
	@Override
	public void move(int x, int y) {
		// TODO Auto-generated method stub
	}
}
*/









