package days14;

// 영업직 사원 클래스
public final class SalesMan extends Regular {

	// [상속받은 멤버들]
	// 필드: name, addr, tel, hiredate, basePay
	// 생성자: 상속x
	// 메서드: @dispEmpInfo(), getPay()
	
	// [새로 추가된 멤버들]
	// 필드
	private int sales; // 판매량
	private int comm; // 커미션
	
	// getter, setter
	public int getSales() {
		return sales;
	}
	
	public void setSales(int sales) {
		this.sales = sales;
	}
	
	public int getComm() {
		return comm;
	}
	
	public void setComm(int comm) {
		this.comm = comm;
	}
	
	// 생성자
	public SalesMan() {
		super();
		System.out.println("> SalesMan 디폴트 생성자 호출됨.");
	}

	public SalesMan(String name, String addr, String tel, String hiredate, int basepay, int sales, int comm) {
		super(name, addr, tel, hiredate, basepay);
		this.sales = sales;
		this.comm = comm;
		System.out.println("> SalesMan 7 생성자 호출됨.");
	}
	
	// 메서드
	@Override
	public void dispEmpInfo() {
		super.dispEmpInfo();
		System.out.printf("판매량:%d개, 커미션:%,d원\n",this.sales, this.comm);
	}
	
	@Override
	public int getPay() {
		return super.getPay() + this.sales*this.comm;
	}
	
	
	
	
	
} // class
