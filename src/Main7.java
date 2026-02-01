import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> strings = new ArrayList<>();
        int size = sc.nextInt();
        CreatingClass.createArray(strings, size);
        ArrayList<Integer> numbers = new ArrayList<>();
        int id = 0;
        for (String string : strings) {
            if (string.equals("Rose")) {
                numbers.add(id);
            }
            id++;
        }
        int max = numbers.stream().max(Comparator.comparing(Integer::intValue)).get();
        int min = numbers.stream().min(Comparator.comparing(Integer::intValue)).get();
        System.out.println(min + " " + max);
    }
}
