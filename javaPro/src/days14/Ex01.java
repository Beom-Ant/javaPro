package days14;

/**
 * @author beom
 * @date 2026. 12. 10. 오전 9:24:49
 * @subject 상속: 부모로부터 물려받는 멤버(필드, 메서드)
 * @content 
 */
public class Ex01 {

	public static void main(String[] args) {

		/*
		 * [상속의 정의]
		 *  - 부모클래스(super)의 멤버(필드, 메서드)를 자식클래스(Sub)에게 물려주는 것.
		 *  
		 * [상속의 이점]
		 *  - 이미 개발된 클래스를 재사용하므로 중복 코드르 줄임 -> 생산성 좋아짐 
		 *  
		 * [상속의 특징]
		 *  - 다중 상속 불가.
		 *  - 자식 클래스를 선언할 때 extends 뒤에 상속받을 부모클래스 기술
		 *  
		 * [오버라이딩]
		 *  - 재정의함수: 부모클래스로부터 상속된 함수를 자식클래스의 입맛에 맞게 수정하는 것
		 *  - 부모클래스 메소드의 선언부(리턴 타입, 메소드 이름, 매개변수)와 동일해야함.
		 *  - 부모클래스의 접근지정자는 좁힐 수 없음(public→private X , private→public O)
		 */
		
		/*
		//Shape s = new Shape();
		Triangle t = new Triangle();
		t.width = 10;
		t.height = 10;
		double area = t.getArea();
		System.out.println(area);
		*/
		
		
		Circle c = new Circle(10);
		double area = c.getArea();
		System.out.println(area);
	
	
	} // main

} // class


class Shape {
	   // 디폴트 생성자
	   public Shape() {
	      System.out.println("> Shape 디폴트 생성자 호출됨.");
	   }

	   // 면적을 구해서 반환하는 메서드 
	   public double getArea() {
	      System.out.println("도형의 면적을 계산해서 반환하는 메서드.");
	      return 0.0;
	   }
	}

	// 원 클래스
	class Circle extends Shape{
		
		int radious; // 반지름
		static final double PI = 3.141592;
		
		// 디폴트 생성자
		public Circle() {
			super();
			
		}

		public Circle(int radious) {
			super();
			this.radious = radious;
		}

		@Override
		public double getArea() {
			return PI * radious * radious;
		}
		
		
	}

	// 삼각형 클래스 
	class Triangle extends Shape{
	   
	   int width;  // 가로
	   int height; // 높이

	   // 디폴트 생성자 
	   public Triangle() {
	      super();
	      System.out.println("> Triangle 디폴트 생성자 호출됨.");
	   } 

	   // 면적을 구해서 반환하는 메서드 
	   @Override // 어노테이션
	   public double getArea() {
	      System.out.println("Triangle의 면적을 계산해서 반환하는 메서드.");
	      return (double)1/2*width*height;
	   }
	}

