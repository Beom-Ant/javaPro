package days13;

/**
 * @author beom
 * @date 2026. 12. 9. 오후 12:28:21
 * @subject 
 * @content 
 */
public class Ex05 {
	
		int p1; // 인스턴스 변수
		static int d1 = 10; // 클래스 변수

	public static void main(String[] args) {

		int a; 
		
		/*
		 * [변수 종류]
		 * 1. 지역 변수
		 * 2. 인스턴스 변수
		 * 3. 클래스 변수
		 * 
		 * [변수의 초기화]
		 * - int a = 10;
		 * 
		 * [필드 초기화 방법]
		 * 1. 명시적 초기화
		 * 2. 생성자를 통한 초기화
		 * 3. 초기화 블럭
		 */
		
//		초기화 순서: 명시적 초기화 ▶ 초기화 블럭 ▶ 생성자를 통한 초기화
		
		Member m1 = new Member("서영학");
		System.out.println(m1.name);

		Member m2 = new Member("홍길동");
		System.out.println(m2.name);
	} // main

} // class

class Member {
	
	// 필드 선언
	// [인스턴스 변수]
	String name = "홍길동"; 	// 1. 명시적 초기화
	int age = 20; 			// 1. 명시적 초기화
	int count;				
	int serialNumber;
	
	// [클래스 변수]
	static double rate;
	
	// 3. 초기화 블럭(인스턴스)
	// 생성자가 중복 선언 되어져 있을 경우 중복 코딩을 초기화 블록을 사용해서 처리한다.
	{
		count++;
		serialNumber=count;
		System.out.println("> 인스턴스 초기화 블럭 실행됨...");
	}
	
	// 3. 초기화 블럭(static)
	// 정적(static) 변수들을 일괄적으로 {} 블럭 안에서 초기화하기 위한 목적
	static {
		rate = 0.08;
		System.out.println("> 클래스 초기화 블럭 실행됨...");
	}
	
	// 생성자 == 메소드
	// 디폴트 생성자
	Member() { 				// 2. 생성자 초기화
//		count++;
//		serialNumber=count;
//		name = "무명";
		System.out.println("> 디폴트 생성자 호출됨...");
	}
	Member(String name) {	// 2. 생성자 초기화
//		count++;
//		serialNumber=count;
//		this.name = "무명";
		System.out.println("> 생성자 1 호출됨...");
	}
	
	// 메서드
	// ...
	
}
