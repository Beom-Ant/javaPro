package days15;

import days14.Employee;
import days14.Regular;
import days14.SalesMan;
import days14.Temp;

/**
 * @author beom
 * @date 2026. 12. 11. 오전 9:20:35
 * @subject 
 * @content 
 */
public class Ex01 {

	public static void main(String[] args) {

		// 추상(abstract) 메서드
		// 추상(abstract) 클래스
		// 추상화

		// 추상클래스는 불완전한 클래스이기에 객체를 new 연산자로 생성할 수 없음.
		// Employee emp1 = new Employee();

		/* [1]
		Regular emp1 = new Regular("임문교", "서울 영등포구", "010-5678-1234", "2024-12-06", 5000000);
		SalesMan emp2 = new SalesMan("오영범", "서울 종로구", "010-7904-2690", "1999-03-29", 2500000, 100, 3500000);
		Temp emp3 = new Temp("이창익", "서울 강북구", "010-4334-3894", "2022-02-12", 15, 200000);		
		System.out.println(emp1.getPay());
		System.out.println(emp2.getPay());
		System.out.println(emp3.getPay());
		 */

		/*
		// [2] 클래스 간의 형변환 / 업캐스팅
		Employee emp1 = new Regular("임문교", "서울 영등포구", "010-5678-1234", "2024-12-06", 5000000);
		Employee emp2 = new SalesMan("오영범", "서울 종로구", "010-7904-2690", "1999-03-29", 2500000, 100, 3500000);
		Employee emp3 = new Temp("이창익", "서울 강북구", "010-4334-3894", "2022-02-12", 15, 200000);	
		 */

		/*
		//[3] 클래스 배열
		Employee [] emps = new Employee[3];
		emps[0] = new Regular("임문교", "서울 영등포구", "010-5678-1234", "2024-12-06", 5000000);
		emps[1] = new SalesMan("오영범", "서울 종로구", "010-7904-2690", "1999-03-29", 2500000, 100, 3500000);
		emps[2] = new Temp("이창익", "서울 강북구", "010-4334-3894", "2022-02-12", 15, 200000);	
		 */


		// [4] 클래스 배열 초기화
		Employee [] emps = {
				new Regular("임문교", "서울 영등포구", "010-5678-1234", "2024-12-06", 5000000),
				new SalesMan("오영범", "서울 종로구", "010-7904-2690", "1999-03-29", 2500000, 100, 3500000),
				new Temp("이창익", "서울 강북구", "010-4334-3894", "2022-02-12", 15, 200000)
		};
		
		for (int i = 0; i < emps.length; i++) {
			System.out.println(emps[i].getPay());
		}
		
	} // main

}// class
