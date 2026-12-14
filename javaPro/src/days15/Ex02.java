package days15;

import days14.Employee;
import days14.Regular;
import days14.SalesMan;
import days14.Temp;

/**
 * @author beom
 * @date 2026. 12. 11. 오전 10:34:50
 * @subject 매개변수 다형성
 * @content 
 */
public class Ex02 {

	public static void main(String[] args) {
		Regular emp1 = new Regular("임문교", "서울 영등포구", "010-5678-1234", "2024-12-06", 5000000);
		//	사원급여출력(emp1);

		SalesMan emp2 = new SalesMan("오영범", "서울 종로구", "010-7904-2690", "1999-03-29", 2500000, 100, 3500000);
		사원급여출력(emp2);

		Temp emp3 = new Temp("이창익", "서울 강북구", "010-4334-3894", "2022-02-12", 15, 200000)
				;
		//	사원급여출력(emp3);

	} // main

	public static void 사원급여출력( Employee x) {  // 매개변수 다형성

		if(x instanceof SalesMan) {
			System.out.println("영업직 사원");
			SalesMan s = (SalesMan) x;
			s.getPay();
		} else if(x instanceof Regular) {
			System.out.println("정규직 사원");
			Regular r = (Regular) x;
			r.getPay();
		} else if(x instanceof Temp) {
			System.out.println("임시직 사원");
			Temp t = (Temp) x;
			t.getPay();
		}

		System.out.println(x.getPay());
	}

	/*
	public static void 사원급여출력( Regular x) {
		System.out.println(x.getHiredate());
	}
	public static void 사원급여출력( SalesMan x) {
		System.out.println(x.getHiredate());
	}
	public static void 사원급여출력( Temp z) {
		System.out.println(z.getHiredate());
	}
	 */

} // class
