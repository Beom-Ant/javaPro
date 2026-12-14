package practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Practice7 {

	public static void main(String[] args) throws IOException {
		
		String name;
		int teps, toeic, toefl, hsk, tot;
		double avg;
				
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("나의 이름은:");
		name = br.readLine();
		System.out.print("1. Toeic: ");
		toeic = Integer.parseInt(br.readLine());
		System.out.print("2. Toefl: ");
		toefl = Integer.parseInt(br.readLine());
		System.out.print("3. hsk: ");
		hsk = Integer.parseInt(br.readLine());
		
		tot = toeic+toefl+hsk;
		avg = (double) tot / 3;
		
		System.out.printf("name: %s\ntoeic: %d\ntoefl: %d\nhsk: %d\ntotal: %d\naverage: %.2f",name, toeic, toefl, hsk, tot, avg);
		
	}
}
