package com.codingTest.baekzoon.bronze;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;

/**
 * ▣ 문제: 백준: 2231 - 분해합
 * ▣ 알고리즘: 브루트포스
 * ▣ 시간 복잡도: O(N * 자릿수), N ≤ 1,000,000
 * * [풀이 전략]
 * 1. 1부터 N-1까지 작은 수부터 분해합(M + 각 자릿수의 합)을 구한다. 처음 찾은 수가 가장 작은 생성자.
 * 2. 분해합은 단조 증가하지 않아서(19 → 29, 20 → 22) 이분 탐색은 쓸 수 없다.
 * 3. 분해합용 변수(k)와 정답용 변수(res = 0)를 분리해 생성자가 없으면 0을 출력한다.
 */
public class Problem2231 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int m = Integer.parseInt(br.readLine());

        int res = 0, j, k;
        for(int i = 1; i < m; i++) {
            k = i;
            j = i;
            while(j > 0) {
                k += j%10;
                j /=10;
            }

            if(m == k) {
                res = i;
                break;
            }
        }

        bw.write("" + res);
        bw.flush();
    }
}
