package com.codingTest.baekzoon.silver;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;

/**
 * ▣ 문제: 백준: 1436 - 영화감독 숌
 * ▣ 알고리즘: 브루트포스
 * ▣ 시간 복잡도: O(정답 × 자릿수), N = 10,000일 때 정답 2,666,799 → 약 266만 개 검사
 * * [풀이 전략]
 * 1. 5666 다음이 6666이 아니라 6660이라서 "앞에 숫자를 붙이는" 규칙은 깨진다. 규칙 대신 666부터 1씩 올리며 센다.
 * 2. % 10으로 자릿수를 보며 연속된 6의 개수(k)를 세고, k가 3이 되는 순간 종말의 수로 센다.
 *    (반복이 끝난 뒤에 k를 보면 맨 앞자리 쪽 연속 개수만 남아서 1666 같은 수를 놓친다)
 * 3. 정답 범위를 미리 모르므로 while(count < N)으로 찾을 때까지 돈다.
 * 4. 찾은 뒤에도 i++가 한 번 더 실행되므로 i - 1을 출력한다.
 */
public class Problem1436 {
    public static void main (String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int N = Integer.parseInt(br.readLine());

        int count = 0, i = 666, j, k;
        while(count < N) {
            j = i;
            k = 0;
            while(j > 0) {
                if(j%10 == 6) k++;
                else k = 0;
                j/=10;
                if(k == 3) {
                    count++;
                    break;
                }
            }
            i++;
        }
        bw.write("" + (i - 1));
        bw.flush();
    }
}
