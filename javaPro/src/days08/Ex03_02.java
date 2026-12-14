package days08;

import java.time.LocalDate;
import java.util.Date;

/**
 * @author beom
 * @date 2026. 12. 2. 오후 2:33:42
 * @subject   주민등록번호로부터 나이 계산하여 출력
 * @content  
 * 
 *	  한국(세는) 나이 : 올해 - 출생년도 + 1
 *	  만 나이		   : 올해 - 출생년도 (생일 안 지났으면 -1)
 */ 

public class Ex03_02 {

	public static void main(String[] args) {

		String rrn = "951129-1083212";

		int age = getCountingAge(rrn); // 한국식 나이
		System.out.println("한국 나이: " + age);

		age = getAmericanAge(rrn); // 만 나이
		System.out.println("만 나이: " + age);

	} // main

	private static int getAmericanAge(String rrn) { //951129

		/*
		int bYear = 1900 + Integer.parseInt(rrn.substring(0, 2)); // 1995
		int bMD = Integer.parseInt(rrn.substring(2, 6)); // 1129
		// 태어난 연도 + 월일

		Date now = new Date();
		int nYear = now.getYear() + 1900; // 2026
		int nMonth = now.getMonth(); // 12
		int nDay = now.getDate(); // 02
		int nMD = nMonth * 100 + nDay; // 12 * 100 + 02 = 1202
		// 오늘 날짜

		int age = nYear - bYear;
*/


		return 0;
	}
		 
		public static boolean isBirthdayPassed(String rrn) {
			
			Date d = new Date();
			// 오늘
			int currentMonth = d.getMonth()+1; // 12
			int currentDay = d.getDate(); // 02
			
			// 생일
			int bMonth = Integer.parseInt(rrn.substring(2, 4)); // 11
			int bDay = Integer.parseInt(rrn.substring(4, 6)); // 29
			
			if (bMonth < currentMonth || (bMonth == currentMonth && bDay<=currentDay )) {
				return true;
			} else {
				return false;
			}
					}

		private static int getCountingAge(String rrn) {
			Date d = new Date();  // 현재 날짜 알려주는 함수


			int nYear = d.getDate();
			String birthday = Ex03.getBirthday(rrn); // 1983년
			int birthYear = Integer.parseInt(birthday.substring(0, 4));

			int age = nYear - birthYear + 1;
			return age;

		}

	} // class
