import java.util.Random;

public class Homework5 {
    public static void main(String[] args) {
        Random random = new Random();
        int f = random.nextInt(1,20);
        if (f>1) {
            System.out.println("first bigger");
        }else{
            System.out.println("Secound Bigger");

        }

    }
}
