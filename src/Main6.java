import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main6 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> strings = new ArrayList<>();
        int size = sc.nextInt();
        CreatingClass.createArray(strings,size);
        ArrayList<String> subList = new ArrayList<>(List.of("Football", "Tennis"));
        Boolean contains = strings.containsAll(subList);
        System.out.println(contains);
    }
}
