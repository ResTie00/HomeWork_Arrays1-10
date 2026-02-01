import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> strings = new ArrayList<>();
        int n = sc.nextInt();
        for  (int i = 0; i < n; i++) {
            strings.add(sc.nextLine());
        }
        strings.removeIf(s -> s.equals("Banana"));
        System.out.println(strings);
    }
}
