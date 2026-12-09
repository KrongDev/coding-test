package com.codingTest.baekzoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

/**
 * ▣ 문제: 백준: 7568 - 덩치
 * ▣ 알고리즘: 브루트포스
 * ▣ 시간 복잡도: O(N²), N ≤ 50이라 쌍마다 한 번씩 최대 1,225번 비교
 * * [풀이 전략]
 * 1. 몸무게와 키가 "둘 다" 커야 덩치가 크다. 한쪽만 크면 비교 불가라서 정렬로 순위를 매길 수 없다.
 * 2. 등수 = (나보다 덩치 큰 사람 수) + 1. "N - 나보다 작은 사람 수"는 비교 불가인 사람까지 큰 쪽으로 세서 틀린다.
 * 3. 입력을 받을 때마다 앞사람들과 비교하고, 더 작은 쪽의 카운트(arr[x][2])를 올린다 → 쌍마다 비교 한 번.
 * 4. 등수 사이에 공백을 넣어 출력한다.
 */
public class Problem7568 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[][] arr = new int[N][3];

        StringTokenizer st;
        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());

            for(int j = i - 1; j > -1; j--) {
                if(arr[j][0] < arr[i][0] && arr[j][1] < arr[i][1]) {
                    arr[j][2]++;
                } else if(arr[j][0] > arr[i][0] && arr[j][1] > arr[i][1]) {
                    arr[i][2]++;
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for(int[] a: arr) {
            sb.append(a[2] + 1).append(" ");
        }

        System.out.println(sb.toString());
    }
}
