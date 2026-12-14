package days12;

// 좌표(위치)를 다루는 class: fields + methods
public class Point {
	
	// 생성자
	public Point() { // 클래스와 동일한 이름의 괄호 有 있으면 constructor 임  / 매개변수가 없는 생성자 == default constructor
		this(15, 78); // 매개변수가 2개인 또 다른 생성자를 호출하는 코딩 / 항상 제일 위에 있어야 됨.
//		System.out.println("> Default 생성자 호출됨.");
	}
	
	/*
	public Point(int a, int b) { 
		System.out.println("> 생성자2 호출됨.");
		x = a;
		y = b;
	}
	 */
	public Point(int x, int y) {
//		System.out.println("> 생성자2 호출됨.");
		this.x = x;
		this.y = y;
	}
	
	
	public Point(int i) {
//		System.out.println("> 생성자3 호출됨.");
		x = i;
		y = i;
	}
	// 필드
	private int x;
	private int y;
	// getter, setter ▶ Alt + Shift + S
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	// methods
	// 출력할 때의 x, y 값은 호출한 객체 p1 또는 p2 객체의 x, y 이다.
	public void dispPoint() {
		System.out.printf("> x = %d, y = %d\n", x, y);
	}
	// int value : 기본형 매개변수
	public void offsetPoint(int value) {
		x = x + value;
		y += value;
	}
	public static Point plus(Point p1, Point p2) {
		int x = p1.x + p2.x;
		int y = p1.y + p2.y;
		//		Point p = new Point(x, y);
		//		return p;
		return new Point(x,y);
	}
	//리턴값이 this 인 methods 를 선언
	public Point plus(Point p) {
		this.x += p.x; // 멤버를 가리킬 때 this
		this.y += p.y; // 멤버를 가리킬 때 this
		return this; // 리턴값으로 사용되는 this
	}
} // class
