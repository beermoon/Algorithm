package loof;

import java.util.Scanner;

public class N_25314 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        String a = "long";

        for(int i = 4; i<=N; i++ ) {
            if(i % 4 == 0) {
                System.out.printf("%s ",a);
            }

        }
        System.out.printf("int");
    }
}
