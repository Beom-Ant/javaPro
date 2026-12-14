package days15;

/**
 * @author beom
 * @date 2026. 12. 11. 오후 3:43:23
 * @subject interface 끼리도 상속이 가능하다.
 * @content 다중 interface 상속 가능.
 */
public class Ex08 {

	public static void main(String[] args) {

	} // main

} // class

interface IA{
	public abstract void test1();
	void test2();
}

interface IB extends IA{
	// void test1();
	// void test2();
	void test3();
}

interface IC{
	void test4();
}


class Test implements IB, IC {

	@Override
	public void test1() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void test2() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void test4() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void test3() {
		// TODO Auto-generated method stub
	}

}
 