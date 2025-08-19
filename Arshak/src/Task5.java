import java.util.Random;

public class Task5 {
    public static void main(String[] args) {
        Random random = new Random();
        int p = random.nextInt(0,100);
        if (p%5==0){
            System.out.println("divijable by 5");
        }else{
            System.out.println("divijable not by 5");

        }

    }
}
