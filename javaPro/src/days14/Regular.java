package days14;

// 정규직(Regular) 사원 클래스
public class Regular extends Employee {

	// [상속받은 멤버들]
	// 필드: name, addr, tel, hiredate
	// 생성자: 상속x
	// 메서드: dispEmpInfo()

	// [새로 추가된 멤버들]
	// 필드
	private int basePay; // 기본급

	// getter, setter
	public int getBasePay() {
		return basePay;
	}

	public void setBasePay(int basePay) {
		this.basePay = basePay;
	}

	// 생성자
	public Regular() {
		super();
		System.out.println("> Regular 디폴트 생성자 호출됨.");
	}

	public Regular(String name, String addr, String tel, String hiredate, int basepay) {
		super(name, addr, tel, hiredate);
		this.basePay = basepay;
		System.out.println("> Regular 5 생성자 호출됨.");
	}


	// 메서드
	@Override
	public void dispEmpInfo() {
		super.dispEmpInfo();
		System.out.printf("급여:%,d원\n",this.basePay);
	}

	// 급여를 계산해서 반환하는 메서드를 새로 추가
	public int getPay() {
		return this.basePay;
	}
	

} // class
