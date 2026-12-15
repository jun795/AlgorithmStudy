import java.util.Scanner;
class Meet{
    String sCode;
    char mPoint;
    int time;

    public Meet(String sCode, char mPoint, int time){
        this.sCode = sCode;
        this.mPoint = mPoint;
        this.time = time;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sCode = sc.next();
        char mPoint = sc.next().charAt(0);
        int time = sc.nextInt();
        
        Meet meet = new Meet(sCode, mPoint, time);

        System.out.println("secret code : " + meet.sCode);
        System.out.println("meeting point : " + meet.mPoint);
        System.out.println("time : " + meet.time);
    }
}