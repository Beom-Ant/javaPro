package days13;

// 카 클래스
public class Car {

	// 필드
	String name;
	String gearType;
	int door;
	// 객체 간의 관계 中 집합관계(has-a)
	private Engine engine = null;

	// getter, setter
	public Engine getEngine() {
		return engine;
	}
	public void setEngine(Engine engine) {
		this.engine = engine;
	}

	// 생성자
	Car(){
		
	}
	Car(Engine engine){
		this.engine = engine;
	}
	
	// 메서드
	void speedUp(int fuel) {
		this.engine.moreFuel(fuel);
	}
	
	void speedDown(int fuel) {
		this.engine.lessFuel(fuel);
	}

	void stop() {
		this.engine.stop();
	}

} // class
