package com.codingTest.baekzoon.bronze;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.util.StringTokenizer;

/**
 * ▣ 문제: 백준: 19532 - 수학은 비대면강의입니다
 * ▣ 알고리즘: 브루트포스
 * ▣ 시간 복잡도: O(1999²) ≈ 400만
 * * [풀이 전략]
 * 1. x, y가 -999 ~ 999 정수로 범위가 정해져 있으니 모든 (x, y) 조합을 대입해 본다.
 * 2. ax + by = c, dx + ey = f를 동시에 만족하는 조합을 찾으면 레이블 break로 이중 반복문을 한 번에 빠져나온다.
 * 3. 공식(가감법, 크래머 공식)으로 풀면 a = 0 같은 경우의 나눗셈을 따로 신경 써야 하지만, 전수 대입은 그런 예외 처리가 필요 없다.
 */
public class Problem19532 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());
        int d = Integer.parseInt(st.nextToken());
        int e = Integer.parseInt(st.nextToken());
        int f = Integer.parseInt(st.nextToken());

        be: for(int x = -999; x < 1000; x++) {
            for(int y = -999; y < 1000; y++) {
                if(a*x + b*y == c && d*x + e*y == f) {
                    bw.write(x + " " + y);
                    break be;
                }
            }
        }

        bw.flush();
    }
}
