package com.codingTest.baekzoon.bronze;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.util.StringTokenizer;
import java.util.Arrays;

/**
 * ▣ 문제: 백준: 2798 - 블랙잭
 * ▣ 알고리즘: 브루트포스
 * ▣ 시간 복잡도: O(N^3), N ≤ 100
 * * [풀이 전략]
 * 1. 정렬 후 3장 조합을 모두 확인한다.
 * 2. 합이 M을 넘으면 더 큰 카드는 볼 필요가 없으므로 break, M과 같으면 라벨 break로 즉시 종료한다.
 */
public class Problem2798 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int len = Integer.parseInt(st.nextToken());
        int max = Integer.parseInt(st.nextToken());


        st = new StringTokenizer(br.readLine());
        int[] arr = new int[len];
        for(int i = 0; i < len; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);

        int res = 0;
        be: for(int i = 0; i < len - 2; i++) {
            for(int j = i + 1; j < len - 1; j++) {
                if(arr[i] + arr[j] >= max) break;
                for(int k = j + 1; k < len; k++) {
                    if(arr[i] + arr[j] + arr[k] > max) break;
                    if(res < arr[i] + arr[j] + arr[k]) {
                        res = arr[i] + arr[j] + arr[k];
                        if(res == max) {
                            break be;
                        }
                    }
                }
            }
        }
        bw.write("" + res);
        bw.flush();
    }
}
