package days12;

// 저축 클래스
public class Save {
	// constructor
	public Save() {
		System.out.println("> 디폴트 생성자 호출됨");
	}
	public Save(String n, int m, double r) {
		System.out.println("> 생성자 3 호출됨.");
		name = n;
		money = m;
		rate = r;
	}
	// fields
	// 인스턴스 변수
	private String name; // 홍길동
	private int money; // 예금액
	// 클래스 변수, static field, 정적 변수(필드), 공유(shared) 변수 ▶ 고정값을 모든 인스턴스에 공유
	private static double rate; // 이자율

	// getter, setter
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMoney() {
		return money;
	}
	public void setMoney(int money) {
		this.money = money;
	}
	public static double getRate() {
		return rate;
	}
	public static void setRate(double rate) {
		Save.rate = rate;
	}
	// methods
	public void dispSave() {
		System.out.printf("예금주: %s, 예금액: %d, 이자율: %.2f\n", name, money, rate);
	}
} // class
