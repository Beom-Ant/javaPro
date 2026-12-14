package days13;

/**
 * @author beom
 * @date 2026. 12. 9. 오전 9:27:58
 * @subject this의 3번째 용도
 * @content  ㄴ 매개변수로 사용되는 this
 */
public class Ex01 {

	public static void main(String[] args) {

		Calc myCalc = new Calc();

		// System.out.println();
		myCalc.btnExec.btnExec_click();


	} // main

} // class

// 계산기 클래스 선언
class Calc{

	// 필드
	// 24 각종 버튼
	// 출력할 부분( console )
	Button btnExec = null;
	Button btnPlus = null;

	// 디폴트 생성자에서 호출
	Calc(){
		init();
	}

	// 초기화 메서드
	private void init() {
		this.btnExec = new Button("[ = ]", this);
	}

	// 계산 화면을 출력하는 메서드
	public void execDispResult(String result) {
		System.out.printf("[화면 결과 출력] %s\n", result);
	}

}

// 버튼 클래스 선언
class Button{
	// 필드
	String text;
	Calc calc; 

	// 디폴트 생성자
	Button(){}
	Button(String text){
		this.text = text;  // this 멤버를 가리킬 때의 this(1 용도)
	}
	Button(String text, Calc calc){
		this.text = text;  // this 멤버를 가리킬 때의 this(1 용도)
		this.calc = calc;
	}

	// 메서드: 버튼을 클릭할 때 동작하는 메서드 
	public void btnExec_click() {
		String result = "3 + 5 = 8";
		this.calc.execDispResult(result);
	}

}

