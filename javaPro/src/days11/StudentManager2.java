package days11;

import java.io.IOException;
import java.util.Scanner;

public class StudentManager2 {

	public Student [] students = new Student[30]; 
	public int index = 0; 
	public char con = 'Y';
	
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
	
			System.out.print("> 계속하시겠습니까? (Y/N) ");
			con = (char)System.in.read(); 
			System.in.skip(System.in.available());
			
		} while (con == 'y' || con == 'Y');

	}
	
	public void processRank() {
		for (int i = 0; i < index; i++) { 
			students[i].rank = 1;
			for (int j = 0; j < index; j++) { 
				if (students[i].tot < students[j].tot) {
					students[i].rank++;
				}
			}
		}
	}
	
	public void outputStudents() {
		System.out.printf("[입력받은 학생 수: %d명]\n", index);
		for (int i = 0; i < index; i++) {
			Student student = students[i];
			System.out.println(student.getStudentInfo());
		}
	}
} 
