import java.util.Scanner;
class User{
    String id;
    int level;

    public User(){
        this.id = "codetree";
        this.level = 10;
    }
    public User(String id, int level){
        this.id = id;
        this.level = level;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = sc.next();
        int level = sc.nextInt();
        
        User user1 = new User();
        User user2 = new User(id, level);

        System.out.printf("user %s lv %d", user1.id, user1.level);
        System.out.println();
        System.out.printf("user %s lv %d", user2.id, user2.level);
    }
}