package days13;

public class BoardDAO {

	static BoardDAO dao = null;

	// 디폴트 생성자 선언 
	private BoardDAO() {

	}

	// static 으로 객체 생성해서 반환하는 메서드 선언
	public static BoardDAO getInstance() {

		if ( dao == null ) {
			dao = new BoardDAO();
		}
		
		return dao;
	}



	// CRUD 메서드 선언
	public void create() {
		System.out.println("> 게시글 작성...");
	}
	public void read() {
		System.out.println("> 게시글 보기...");
	}
	public void update() {
		System.out.println("> 게시글 수정...");
	}
	public void delete() {
		System.out.println("> 게시글 삭제...");
	}


}
