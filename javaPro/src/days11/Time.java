package days11;

public class Time {
	
	// 필드
	public int hour; // 시
	 int minute; // 분
	protected int second; // 초
	private int millisecond; // 밀리세컨드 > 1000ms == 1초
	
	public int nanosecond; // 나노세컨드 > 1/10^9초
	
	// 메서드
	public void test() {
		hour = 1;
		minute = 2;
		second = 3;
		millisecond = 4;
		
	}

}