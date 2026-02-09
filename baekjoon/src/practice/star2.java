package practice;

import java.io.*;

public class star2 {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = Integer.parseInt(br.readLine());

        bw.write(String.valueOf(N));    // 문자열을 버퍼에 쓴다
        bw.newLine();   // 줄 바꿈 문자 추가
        bw.flush(); // 버퍼에 쌓인 내용을 실제 출력으로 밀어냄

    }
}
