package loof;

import java.io.*;
import java.util.StringTokenizer;

public class N_15552 {
    public static void main(String[] args) throws IOException{

//        BufferedReader br = new BufferedReader(
//                new InputStreamReader(System.in)
//        );
//
//        int n = Integer.parseInt(br.readLine()); // 한 줄 입력
//        String[] parts = br.readLine().split(" ");
//
//        for (int i =1; i<=n; i++) {
//            int a = Integer.parseInt(parts[0]);
//            int b = Integer.parseInt(parts[1]);
//            System.out.printf("%d\n",a+b);
//        }


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));


        int N = Integer.parseInt(br.readLine());

        StringTokenizer st;

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine()," ");
            bw.write((Integer.parseInt(st.nextToken()) + Integer.parseInt(st.nextToken()))+ "\n");
        }
        br.close();

        bw.flush();
        bw.close();


    }
}
