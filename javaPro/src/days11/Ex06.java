package days11;

import java.io.IOException;

/**
 * @author beom
 * @date 2026. 12. 7. 오후 2:09:30
 * @subject days09.Ex02.java 이 코딩을 클래스를 사용하여 처리.
 * @content Student 클래스: 한 학생의 정보를 저장하는 클래스
 * 			StudentManager 클래스: 여러 명의 학생을 관리하는 클래스
 * 								 (학생 입력, 성적처리, 학생정보 출력 등)
 */
public class Ex06 {

	public static void main(String[] args) throws IOException {
		
		StudentManager manager = new StudentManager();
		manager.inputStudents();
		manager.processRank();
		manager.outputStudents();
		
	}
}
