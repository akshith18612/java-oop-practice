package pr7;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {

        Consumer<Integer> c = n ->{
             System.out.println(n*n);
             if(n*n%2==0){
                System.out.println("even square");
             }else{
                System.out.println("odd square");
             }
        };

        c.accept(10);
    }
}