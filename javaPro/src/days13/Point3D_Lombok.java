package days13;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Lombok을 사용해서 코딩 수정 
@Getter
@Setter
@NoArgsConstructor //디폴트 생성자
@AllArgsConstructor 
public class Point3D_Lombok {

	// 필드
	private int x;
	private int y;
	private int z;

	
} // class
