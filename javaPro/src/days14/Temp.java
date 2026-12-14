package days14;

// 임시직 사원 클래스
public class Temp extends Employee {

	// [상속받은 멤버들]
	// 필드: name, addr, tel, hiredate
	// 생성자: 상속x
	// 메서드: dispEmpInfo()
	
	// [새로 추가된 멤버들]
	// 필드
	private int days;  // 근무일수
	private int payOfDay; // 일당
	
	// getter, setter
	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public int getPayOfDay() {
		return payOfDay;
	}

	public void setPayOfDay(int payOfDay) {
		this.payOfDay = payOfDay;
	}

	// 생성자
	public Temp() {
		super();
		System.out.println("> Temp 디폴트 생성자 호출됨.");
	}

	public Temp(String name, String addr, String tel, String hiredate, int days, int payOfDay) {
		super(name, addr, tel, hiredate);
		this.days = days;
		this.payOfDay = payOfDay;
		System.out.println("> Temp 6 생성자 호출됨.");
	}

	// 메서드 
	@Override
	public void dispEmpInfo() {
		super.dispEmpInfo();
		System.out.printf("출근일수:%d일, 일당:%,d원\n",this.days, this.payOfDay);
	}
	
	public int getPay() {
		return this.days*this.payOfDay;
	}
	
} // class
