import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> strings = new ArrayList<>();
        int size = scanner.nextInt();
        CreatingClass.createArray(strings, size);
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < strings.size(); i++) {
            if (seen.contains(strings.get(i))) {continue;}
            seen.add(strings.get(i));
        }
        System.out.println(seen);
    }
}
