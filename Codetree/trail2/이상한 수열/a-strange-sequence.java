import java.util.Scanner;
public class Main {
    public static int getNum(int n) {
        if (n == 1) return 1;
        if (n == 2) return 2;

        // 점화식: floor(n / 3)번째 수와 (n - 1)번째 수의 합
        return getNum(n / 3) + getNum(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int result = getNum(n);
        System.out.println(result);
    }
}