import java.util.Random;

public class Task6 {
    public static void main(String[] args) {
        Random random = new Random();
        int y = random.nextInt(0,100);// number between 0 and 100
        if (y > 90 && y < 100) {
            System.out.println("A");

        }else if (y > 80 && y < 89) {
            System.out.println("B");

        }else if (y > 70 && y < 79) {
            System.out.println("C");

        }else if (y > 60 && y < 69) {
            System.out.println("G");

        }else{
            System.out.println("F");}
    }
}
