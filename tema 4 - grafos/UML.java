
import java.util.ArrayList;
import java.util.List;

public class UML {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        int[] pares = getPares(array);
    }
    public static int[] getPares(int[] array) {
        List<Integer> pares = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                pares.add(array[i]);
            }
        }
        return pares.stream().mapToInt(i -> i).toArray();
    }
    
}
/*



*/