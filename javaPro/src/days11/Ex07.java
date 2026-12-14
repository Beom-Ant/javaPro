package days11;

/**
 * @author beom
 * @date 2026. 12. 7. 오후 3:38:34
 * @subject getter, setter 설명
 * @content 
 */
public class Ex07 {

	public static void main(String[] args) {
		
		Person p1 = new Person();
		
		// getter O , setter X => 해당 필드는 읽기전용이 된다.
		// setter X , getter O => 해당 필드는 쓰기전용이 된다.
		
		
		p1.setName("홍길동");
		System.out.println(p1.getName());
		
		p1.setAge(-1);
		System.out.println(p1.getAge());
		
		p1.setGender(true);
		System.out.println(p1.isGender());
		
//		p1.dispPerson();
		

	} // main

} // class
