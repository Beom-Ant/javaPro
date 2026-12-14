package days11;

/**
 * @author beom
 * @date 2026. 12. 7. 오후 2:21:53
 * @subject Student 클래스: 한 학생의 정보를 저장하는 클래스
 * @content 
 */
public class Student {

	// fields
	public int no; // 번호
	public String name; // 이름
	public int kor, eng, mat, tot, rank; // 성적 및 등수
	public double avg; // 평균

	// methods
	public String getStudentInfo() {
		return String.format("[%d]\t%s\t%d\t%d\t%d\t%d\t%.2f\t%d" , no, name, kor, eng, mat, tot, avg, rank);
	}

}



