package loof;

import java.util.Scanner;

public class N_11021 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T;
        int a = 0;
        int b = 0;
        T = sc.nextInt();

        for(int i = 1; i <= T; i++) {
            a = sc.nextInt();
            b = sc.nextInt();
            System.out.println("Case #" + i + ": " + (a+b));

        }

    }
}
