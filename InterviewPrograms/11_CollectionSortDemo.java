import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class CollectionSortDemo {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(1);
        numbers.add(3);

        Collections.sort(numbers);
        System.out.println(numbers);
    }
}