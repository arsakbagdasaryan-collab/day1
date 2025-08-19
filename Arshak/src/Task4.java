import java.util.Random;

public class Task4 {
    public static void main(String[] args) {
        Random random = new Random();
        int v = random.nextInt();
        int c = random.nextInt();
        System.out.println("V : "+v);
        System.out.println("C ; "+c);
        if (v>c){
            System.out.println(v);
        }else{
            System.out.println(c);
        }
    }
}
