package days14;

/**
 * @author beom
 * @date 2026. 12. 10. 오전 11:20:32
 * @subject final + 메서드 → 오버라이딩 불가
 * @content final + 클래스 → 부모클래스가 될 수 없어 자식클래스를 만들 수 없음
 */
public class Ex02 {

	public static void main(String[] args) {

		Parent p = new Parent();


	} // main

} // class

class Parent{

	// 걷다 메서드
	// public final void walking() {
	public void walking() {
		System.out.println("> 천천히 걷기.");
	}

}

//final class Child extends Parent{
class Child extends Parent{

	// Cannot override the final method from Parent
	@Override 
	// Cannot reduce the visibility of the inherited method from Parent
	public void walking() {
		System.out.println("> 조금 빠르게 걷기.");
	}

}

// The type GrandChild cannot subclass the final class Child
//class GrandChild extends Child{
//	
//
