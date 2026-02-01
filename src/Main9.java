import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> cities = new ArrayList<>();
        int size = sc.nextInt();
        CreatingClass.createArray(cities, size);
        String[] stringArray = cities.toArray(new String[cities.size()]);
        System.out.println(Arrays.toString(stringArray));
    }
}
