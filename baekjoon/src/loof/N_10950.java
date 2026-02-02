package loof;

import java.util.Scanner;

public class N_10950 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int T;
        int a,b;

        T = sc.nextInt();


        for (int i = 1; i<=T; i++) {

            a = sc.nextInt();
            b = sc.nextInt();
            System.out.printf("%d\n",a+b);
        }

    }


}
