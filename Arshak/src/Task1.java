import java.util.Random;

public class Task1 {
    public static void main(String[] args) {

        Random random = new Random();
        int a = random.nextInt();

        System.out.println(a);

        if (a%2==0){
            System.out.println("even");
        } else {
            System.out.println("odd");
        }
    }
}
