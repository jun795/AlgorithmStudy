import java.util.Scanner;

public class Main {
    //앞의 값 x 뒤의 값이 그 뒤의 값으로 나눠지면 최소공배수
    //나눠지지 않으면 곱함
    // arr의 idx번 칸까지 봤을 때의 최소공배수를 구하는 함수
    public static int getNum(int[] arr, int idx) {
        // 1. 멈추는 조건: 맨 앞(0번 칸)이면 그 숫자 자체가 답
        if (idx == 0) {
            return arr[0];
        }

        // 2. 앞부분까지의 최소공배수를 먼저 구함
        int prev = getNum(arr, idx - 1);
        int now = arr[idx];

        // 3. prev와 now의 최소공배수 찾기 (큰 쪽 배수를 늘려가며 확인)
        int lcm = Math.max(prev, now);
        while (lcm % Math.min(prev, now) != 0) {
            lcm += Math.max(prev, now);
        }

        return lcm;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        
        System.out.println(getNum(arr, n - 1));
    }
}