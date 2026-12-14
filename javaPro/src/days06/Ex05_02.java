package days06;

import java.util.Arrays;

public class Ex05_02 {

   public static void main(String[] args) {
      
      int [] lotto = new int[6];  // 로또 번호 들어갈 6칸 생성(배열) 
      
      boolean isDuplicate= false; // 중복O  true, 중복X false
      
      int index = 0;
      int n = (int)(Math.random()*45)+1;
      lotto[index++] = n;
//      index++;
      System.out.println( Arrays.toString(lotto)  );
      
      while (index <= 5) {
         do {
            isDuplicate = false;
            n = (int)(Math.random()*45)+1;
            System.out.println(n);
            // 이전 로또번호와 새로 발생시킨 n 로또 번호가 중복
            for (int i = 0; i < index; i++) {
               if( lotto[i] == n ) {
                  isDuplicate = true;
                  break;
               }
            }
         } while (isDuplicate);
         
         lotto[index++] = n;
         System.out.println( Arrays.toString(lotto)  );
      } // while
      
      

   }

}

