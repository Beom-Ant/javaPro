package practice;

public class Test {

	static class Animal {
		Animal() { System.out.println("동물 생성"); }
		void sound() { System.out.println("..."); }
	}

	static class Dog extends Animal {
		Dog() { System.out.println("강아지 생성"); }

		@Override
		void sound() { System.out.println("멍멍"); }

		void fetch() { System.out.println("물어오기"); }
	}

	public static void main(String[] args) {
		Animal a = new Dog();
		a.sound();
		((Dog) a).fetch();
	}
}

