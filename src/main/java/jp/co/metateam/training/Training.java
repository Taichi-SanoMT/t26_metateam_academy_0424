package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
      // 問1
        int N = 30;//現在
        int t = 10;//一年前
        int result1 = N - t;
        System.out.println(result1);
        // 問2
        int n = 50;
        int m = 3;
        int p = 10;
        int result2  = n - m * p;
        System.out.println(result2);
       // 問3
       String string[] = {"book","pen","car","computer"};
       String longest = string[0];
      for (int i = 1 ; i < string.length ; i++) {
        if (string[i].length()>longest.length())
        longest = string[i];
      }
        int result3 = longest.length();
      String shortest = string[0];
       for (int i = 1 ; i < string.length ; i++){
        if (string[i].length()<shortest.length())
        shortest=string[i];
       }
      int result4 = shortest.length();
      int result5 = result3 - result4;
       System.out.println(result5);
    }   
}