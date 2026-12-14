package days13;

/**
 * @author beom
 * @date 2026. 12. 9. 오후 2:34:48
 * @subject 
 * @content 
 * 			[클래스들 간의 관계]
 * 			1. 집합(소속)(has-a)관계: 완성품과 부품의 관계
 * 			2. 상속(is-a)관계: 
 * 			3. 사용관계: 다른 객체의 필드를 읽고 변경하거나 메서드를 호출하는 관계
 */
public class Ex06 {
	
	public static void main(String[] args) {
		
		Car myCar = new Car();
		
		Engine engine = new Engine();
		myCar.setEngine(engine); // setter를 통한 의존성 주입(Dependency Injection = DI)
		myCar.speedUp(100);
		
		
		int speed = myCar.getEngine().speed;
		System.out.println("myCar speed: " + speed);
		
		System.out.println(" end. ");
		
	}

}
