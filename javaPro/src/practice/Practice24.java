package practice;

// 로또번호

public class Practice24 {

	public static void main(String[] args) {
		
		int n1, n2, n3, n4, n5, n6;
		n1=n2=n3=n4=n5=n6=-1;
		
		int lottoNumber;
		
		lottoNumber = (int)(Math.random()*45)+1;
		n1 = lottoNumber;
		
		while(true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n1) {
				n2 = lottoNumber;
				break;
			}
		}
		while(true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n1 && lottoNumber != n2) {
				n3 = lottoNumber;
				break;
			}
		}
		while(true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n3 && lottoNumber != n1 && lottoNumber != n2) {
				n4 = lottoNumber;
				break;
			}
		}
		while(true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n4 && lottoNumber != n3 && lottoNumber != n1 && lottoNumber != n2) {
				n5 = lottoNumber;
				break;
			}
		}
		while(true) {
			lottoNumber = (int)(Math.random()*45)+1;
			if(lottoNumber != n5 && lottoNumber != n4 && lottoNumber != n3 && lottoNumber != n1 && lottoNumber != n2) {
				n6 = lottoNumber;
				break;
			} // if
		} // while
		
		System.out.println(n1);
		System.out.println(n2);
		System.out.println(n3);
		System.out.println(n4);
		System.out.println(n5);
		System.out.println(n6);

	} // main

} // class
