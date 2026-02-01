import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> book = new ArrayList<>();
        ArrayList<String> book2 = new ArrayList<>();
        int n = scanner.nextInt();
        for (int i = 0; i <= n; i++) {
            System.out.println("write for 1 array");
            String bookName = scanner.next();
            book.add(bookName);
        }
        for (int i = 0; i <= n; i++) {
            System.out.println("write for 2 array");
            String bookName = scanner.next();
            book2.add(bookName);
        }
        for(String str : book2) {
            if(!book.contains(str)) {
                book.addLast(str);
            }
        }
        System.out.println(book);
    }
}