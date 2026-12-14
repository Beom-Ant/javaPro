package days08;

/**
 * @author beom
 * @date 2026. 12. 2. 오전 11:30:11
 * @subject 주민등록번호
 * @content 1) 성별
 * 			2) 생년월일
 * 			3) 지역
 * 			4) 등록한 순서
 * 			5) 나이
 * 			6) 내국인/외국인 여부
 * 			7) 1800/1900/2000
 * 			8) 검증
 */

public class Ex03 {
	
	public static void main(String[] args) {
		
		String rrn = "951129-1083212";
		
		// [1]
		// 1) 123456-1******
		// 2) 123456-*******
//		String markedRrn = toMarkedRRN(rrn, true);
//		System.out.println(markedRrn);
		
		
		// [2]
//		boolean gender = isGender(rrn);
//		System.out.println(gender ? "남자" : "여자");
		
		
		// [3] 생년월일 "1995년 11월 29일"
		String birthday = getBirthday(rrn);
		System.out.println(birthday);
		
	
		
		
	} // main  (951129-1083212)
	
	public static int getCentury(String rrn){
		
		String gend = rrn.substring(7, 8);
		
		int century = switch (gend) {
							case "9", "0" -> 1800;
							case "1", "2", "5", "6" -> 1900;		
							default -> 2000;
		};
		
		return century;
	}
				
	public static String getBirthday(String rrn) {
		int century = getCentury(rrn);
		int year = century + Integer.parseInt(rrn.substring(0, 2));
		int month = Integer.parseInt(rrn.substring(2, 4));
		int day = Integer.parseInt(rrn.substring(4, 6));
		
		return String.format("%d년 %d월 %d일", year, month, day);
		
		/*
		String [] birth = new String [3];
		birth[0] = rrn.substring(0, 2);
		birth[1] = rrn.substring(2, 4);
		birth[2] = rrn.substring(4, 6);	
		*/	
		
	}

	private static boolean isGender(String rrn) {
		String gend = rrn.substring(7, 8);
		return switch (gend) {
		case "9", "1", "3", "5", "7" -> true;		
		default -> false;
		};
	
		
		/*
		switch (gend) {
		case "1": case "3" : case "5" : case "7" : case "9" :
			return true;
		default:
			return false;
		}
		*/
	}

	public static String toMarkedRRN(String rrn, boolean type) {
		
		if (type) {
			String [] markedRrn = rrn.split("-");
			return markedRrn[0] + "-*******";
		} else {
			String rrn8 = rrn.substring(0, 8);
			return rrn8 + "******";
		}
		
		
	}

} // class
