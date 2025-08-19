import java.util.Random;

public class Task3 {
    public static void main(String[] args) {
        Random random = new Random();
        int age = random.nextInt();
        if (age>18){
            System.out.println("can wote");
        }else{
            System.out.println("can not wote");
        }

    }
}
