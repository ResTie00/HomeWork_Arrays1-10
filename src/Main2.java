import java.awt.print.Book;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            arrayList.add(input.next());
        }
        String max = arrayList.stream().max(Comparator.comparing(String::length)).orElse("Couldn't find maximum");
        System.out.println(max);
    }
}
