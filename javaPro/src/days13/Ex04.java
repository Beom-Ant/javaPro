package days13;

/**
 * @author beom
 * @date 2026. 12. 9. 오전 11:38:24
 * @subject 
 * @content [싱글톤(singleton) 패턴]
 * 			- 프로그램 전체에서 객체를 단 하나만 생성하도록 보장하는 디자인 패턴
 * 			- 데이터베이스 연결 및 관리 객체: DAO(Data Access Object)
 * 			  예) 게시판 처리하는 DB 연결 객체: BoardDAO 
 * 			- 설정(Configuration) 객체
 * 			- 로그(Logger) 객체
 * 			- 스레드 풀(Thread Pool) 객체
 */
public class Ex04 {

	public static void main(String[] args) {
		
		// The constructor BoardDAO() is not visible ▶ private 이라서 못 가져옴
		// BoardDAO dao = new BoardDAO();
		BoardDAO dao = BoardDAO.getInstance();
		System.out.println(dao.hashCode());
		
		dao.create();
		dao.read();
		dao.update();
		dao.delete();
		
		BoardDAO dao2 = BoardDAO.getInstance();
		System.out.println(dao2.hashCode());
		
		dao2.create();
		dao2.read();
		dao2.update();
		dao2.delete();
		
		BoardDAO dao3 = BoardDAO.getInstance();
		System.out.println(dao3.hashCode());
		
		dao3.create();
		dao3.read();
		dao3.update();
		dao3.delete();

	} // main
	
} // class
