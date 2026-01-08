import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class testeStream {
    public static void main(String[] args) {
        List <Integer> list = new ArrayList<Integer>();

        list = Arrays.asList(1, 2, 3, 4, 5 ,5, 6, 7 ,8);
        list.stream()
        .count();
        //.distinct()
        //.filter(e -> e % 2 ==0)
        //.forEach(e -> System.out.println("Elemento " + e));
        

    }
    
}
