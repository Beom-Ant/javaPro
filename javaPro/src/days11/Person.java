package days11;

public class Person {
	
	// fields
	private String name = null;
	private int age = 0;
	private boolean gender = true;
	
	// getter, setter
	// Alt + Shift + S	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (0 <= age && age <= 122) {
			this.age = age;
		} else {
			System.out.print("[알림] 나이가 범위를 벗어났습니다.\n");
		}
	}

	public boolean isGender() {
		return gender;
	}

	public void setGender(boolean gender) {
		this.gender = gender;
	}

	// methods
	public void dispPerson() {
		System.out.printf("이름:%s, 나이:%d, 성별:%b \n", name, age, gender);
	} // methods

}// class
