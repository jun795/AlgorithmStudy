import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word1 = sc.next();
        String word2 = sc.next();
        
        //정렬 전 단어로 변환
        char[] ch1 = word1.toCharArray();
        char[] ch2 = word2.toCharArray();

        //정렬
        Arrays.sort(ch1);
        Arrays.sort(ch2);

        //정렬한 값 담아주기
        String sortWord1 = new String(ch1);
        String sortWord2 = new String(ch2);

        //같은지 비교
        if(sortWord1.equals(sortWord2)) System.out.println("Yes");
        else System.out.println("No");
    }
}