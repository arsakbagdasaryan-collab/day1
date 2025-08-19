import java.util.Random;

public class Homework3 {
    public static void main(String[] args) {
        Random random = new Random();
        int q = random.nextInt(1,50);
        if (q>25) {
            System.out.println("Bigger");
        }else{
            System.out.println("Smoller");

        }



    }
}
