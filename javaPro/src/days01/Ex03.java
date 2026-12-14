package days01;

import days14.A;

public class Ex03 extends A {
	
	public void test(){
		a1 = 10;
		a2 = 35;
		// a3 = 100;
		// a4 = 150;
	}

}


  /*
   * [접근지정자]                                                    [강화성]
   * public = 동일 패키지 내부/외부 상관없이 접근 가능							|
   * protected = 동일 패키지 내부 가능 || 상속관계(extends ■) 있을 경우 가능		|
   * (default) = 동일 패키지 내부 가능									|
   * private = 동일 클래스 내에서만 가능									▼
   */

