package days09;

import java.io.IOException;
import java.util.Scanner;

/**
 * @author beom
 * @date 2026. 12. 3. 오전 10:26:31
 * @subject 한 반에 30명의 학생
 * @content 이름, 국, 영, 수 성적 입력
 *			총점, 평균 계산
 *			등수 처리까지하는 코딩
 */

public class Ex02 {

	public static void main(String[] args) throws IOException {

		String n;
		int kor, eng ,mat, tot, rank;
		double avg;
		
		// 상수는 대문자로 선언
		// 단어가 바뀔 때 언더바(_) 사용
		final int STUDENT_COUNT = 30;

		String [] names = new String [STUDENT_COUNT];
		int [] kors = new int [STUDENT_COUNT];
		int [] engs = new int [STUDENT_COUNT];
		int [] mats = new int [STUDENT_COUNT];
		int [] tots = new int [STUDENT_COUNT];
		int [] ranks = new int [STUDENT_COUNT];
		double [] avgs = new double [STUDENT_COUNT];

		int index = 0; // 입력한 값을 넣을 칸 지정 , 몇 명 입력했는 지 알 수 있음.
		char con = 'y';
		Scanner scanner = new Scanner(System.in);

		do {
			System.out.print("> 이름 입력: ");
			n = scanner.next();
			names[index] = n;
			System.out.print("> 국어점수 입력: ");
			kor = scanner.nextInt();
			kors[index] = kor;
			System.out.print("> 영어점수 입력: ");
			eng = scanner.nextInt();
			engs[index] = eng;
			System.out.print("> 수학점수 입력: ");
			mat = scanner.nextInt();
			mats[index] = mat;

			tot = kor + eng + mat;
			tots[index] = tot;

			avg = (double) tot / 3;
			avgs[index] = avg;

			index++;
			// 학생 정보 및 점수 입력	
			System.out.print("> 계속하시겠습니까? (Y/N) ");
			con = (char)System.in.read(); // 스캐너는 char 받아주는 기능 없음
			System.in.skip(System.in.available());
		} while (con == 'y' || con == 'Y');

		// 등수 매기기
			for (int i = 0; i <= index; i++) { // i는 등수 매길 대상자
				ranks[i] = 1; // 우선 1등으로 설정
				for (int j = 0; j <= index; j++) { // j는 i 비교 대상군
					if (tots[i] < tots[j]) {
						ranks[i]++;
					}
				}
			}



		// 출력
		System.out.printf("[입력받은 학생 수: %d명]\n", index);
		for (int i = 0; i < index; i++) {
			System.out.printf("%d. 이름: %s, 국어: %d점, 영어: %d점, 수학: %d점, 총점: %d점, 평균: %.1f, 등수: %d등\n", i+1, names[i], kors[i], engs[i], mats[i], tots[i], avgs[i], ranks[i]);
		}


		System.out.print("End\n");

	} // main

} // class
