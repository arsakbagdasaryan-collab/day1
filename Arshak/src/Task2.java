import java.util.Random;

public class Task2 {
    public static void main(String[] args) {
        Random random = new Random();
        int a = random.nextInt();
        if (a>0){
            System.out.println("positiv");
        }else{
            System.out.println("negativ");
        }


    }
}
