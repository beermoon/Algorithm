package loof;

import java.util.Scanner;

public class N_25304 {
    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);

        int X,N;

        X = sc.nextInt();
        N = sc.nextInt();
        int a,b;
        int sum = 0;



        for (int i =1; i<=N; i++) {
            a = sc.nextInt();
            b = sc.nextInt();
            sum += (a*b);

        }

        if (X == sum) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

    }
}
