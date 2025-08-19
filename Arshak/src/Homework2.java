import java.util.Random;

public class Homework2 {
    public static void main(String[] args) {
        Random random = new Random();
        int m = random.nextInt(1,100);
        if (m>0) {
            System.out.println("Even");
        } else{
            System.out.println("Ood");
        }

    }
}
