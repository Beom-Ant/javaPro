package days14;

/**
 * @author beom
 * @date 2026. 12. 10. 오후 2:03:10
 * @subject 
 * @content 
 *   1. 사원클래스(Employee): 사원이라면 공통적으로 가지고 있는 멤버들을 구현한 클래스
 *   2. 정규직클래스(Regular)
 *   3. 영업직클래스(SalesMan)
 *   4. 임시직클래스(Temp)
 *   [ 상속 계층도 ]
      
               Object            모든 클래스의 최상위 부모 클래스이다. 
                 ↑                
                Employee           
          ↑                  ↑
        Regular             Temp
          ↑
       SalesMan
       
       1. 상속성 정리
       2. 다형성 / 인터페이스
       3. 업캐스팅/ 다운캐스팅
       4. 오버로딩/ 오버라이딩
       5. 추상화(추상메소드, 추상클래스)
       6. this, super 키워드 설명
       7. final 키워드 설명.
       등등
 */
public class Ex04 {

	public static void main(String[] args) {
	
		// 1. Employee 사원 객체 생성
		/*
		Employee emp1 = new Employee("조래현", "서울 강남구", "010-1234-5678", "2025-03-25");
		emp1.dispEmpInfo();
		*/
		
		/*
		// 2. Regular 사원 객체 생성
		Regular emp2 = new Regular("임문교", "서울 영등포구", "010-5678-1234", "2024-12-06", 5000000);
		emp2.dispEmpInfo();
		System.out.println("정규직 사원 급여:" + emp2.getPay() );
		*/
		
		/*
		// 부모타입 객체 = 자식 객체 생성
		// 1. 자동으로 형 변환
		// 2. 클래스의 형 변환 중에 업캐스팅( UpCasting ) 자동으로 업캐스팅됨.
		Employee emp2 = new Regular("임문교", "서울 영등포구", "010-5678-1234", "2024-12-06", 5000000);
		emp2.dispEmpInfo();
		System.out.println("정규직 사원 급여:" + emp2.getPay() );
		*/
		
		/*
		// 3. SalesMan 사원 객체 생성
		Regular emp3 = new SalesMan("오영범", "서울 종로구", "010-7904-2690", "1999-03-29", 2500000, 100, 3500000);
		emp3.dispEmpInfo();
		System.out.println("영업직 사원 급여:" + emp3.getPay() );
		*/
		
		/*
		// 4. 임시직 사원 객체 생성
		Employee emp4 = new Temp("이창익", "서울 강북구", "010-4334-3894", "2022.02.12", 15, 200000);
		emp4.dispEmpInfo();
		System.out.println("임시직 사원 급여:" + emp4.getPay() );
		
		Temp emp = (Temp) emp4; // 다운캐스팅( DownCasting ): 강제 형변환해야 함.
		// 클래스 간에 강제 형변환 할 때 () cast 연산자 사용
		*/		
		
	} // main

} // class
