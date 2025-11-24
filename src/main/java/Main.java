import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Podaj wysokość trójkąta: ");
        int h = sc.nextInt();

        System.out.print("Podaj znak do rysowania: ");
        char ch = sc.next().charAt(0);

        for (int i = 0; i < h - 1; i++) System.out.print(" ");
        System.out.println(ch);

        for (int i = 1; i < h - 1; i++) {
            for (int s = 0; s < h - 1 - i; s++) System.out.print(" ");
            System.out.print(ch);

            for (int w = 0; w < i - 1; w++) System.out.print(" "); 
            System.out.println(ch); 
        }

        
        if (h > 1) {
            for (int i = 0; i < h; i++) System.out.print(ch);
        }
    }
}