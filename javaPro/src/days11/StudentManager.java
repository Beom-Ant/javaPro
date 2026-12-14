package days11;

import java.io.IOException;
import java.util.Scanner;

/**
 * @author beom
 * @date 2026. 12. 7. 오후 2:21:56
 * @subject StudentManager 클래스: 여러 명의 학생을 관리하는 클래스
 * 								 (학생 입력, 성적처리, 학생정보 출력 등)
 * @content 
 */
public class StudentManager {

	// 클래스 배열
	// public 자료형 [] 배열명 = new 자료형[배열크기];
	public Student [] students = new Student[30]; // 필드
	public int index = 0; // 입력받은 학생 수, 배열의 인덱스값=위치값
	public char con = 'Y'; // 입력 계속 여부

	// 메서드(methods)
	// 1. 학생 입력 메서드
	public void inputStudents() throws IOException {

		Scanner scanner = new Scanner(System.in);
		String name;
		int kor, eng ,mat, tot, rank;
		double avg;

		do {
			
			System.out.printf(">[%d]번 학생 이름을 입력하세요: ", index+1);
			name = scanner.next();

			System.out.print("> 국어점수 입력: ");
			kor = scanner.nextInt();

			System.out.print("> 영어점수 입력: ");
			eng = scanner.nextInt();

			System.out.print("> 수학점수 입력: ");
			mat = scanner.nextInt();
			tot = kor + eng + mat;
			avg = (double) tot / 3;

			Student student = new Student();
			student.no = index+1;
			student.name = name;
			student.kor = kor;
			student.eng = eng;
			student.mat = mat;
			student.tot = tot;
			student.avg = avg;

			students[index]=student;

			index++;

			// 학생 정보 및 점수 입력	
			System.out.print("> 계속하시겠습니까? (Y/N) ");
			con = (char)System.in.read(); // 스캐너는 char 받아주는 기능 없음
			System.in.skip(System.in.available());
		} while (con == 'y' || con == 'Y');

	}
	// 2. 학생 등수 처리 메서드
	public void processRank() {
		for (int i = 0; i < index; i++) { // i는 등수 매길 대상자
			students[i].rank = 1; // 우선 1등으로 설정
			for (int j = 0; j < index; j++) { // j는 i 비교 대상군
				if (students[i].tot < students[j].tot) {
					students[i].rank++;
				}
			}
		}
	}
	// 3. 학생 출력 메서드
	public void outputStudents() {
		System.out.printf("[입력받은 학생 수: %d명]\n", index);
		for (int i = 0; i < index; i++) {
			Student student = students[i];
			System.out.println(student.getStudentInfo());
		}
	}
} // class
