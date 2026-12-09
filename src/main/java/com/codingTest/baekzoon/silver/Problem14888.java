package com.codingTest.baekzoon.silver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

/**
 * ▣ 문제: 백준: 14888 - 연산자 끼워넣기
 * ▣ 알고리즘: 브루트포스, 백트래킹
 * ▣ 시간 복잡도: O(배치 수 × N), N = 11이면 연산자 10개 → 많아야 10! / (3!·3!·2!·2!) = 25,200가지
 * * [풀이 전략]
 * 1. 연산자 칸 수가 N에 따라 달라지므로 for문 대신 재귀(dfs)로 "k번째 칸에 연산자 고르기"를 반복한다.
 * 2. 우선순위를 무시하고 앞에서부터 계산하므로, 지금까지의 결과(num)만 들고 내려가면 된다. 시작은 dfs(nrr[0], 1).
 * 3. 연산자를 쓰기 전에 cmd[i]--, 재귀에서 돌아오면 cmd[i]++로 되돌린다 (백트래킹). 안 줄이면 같은 연산자를 무한히 쓴다.
 * 4. 결과가 모두 음수일 수 있으므로 max는 MIN_VALUE, min은 MAX_VALUE로 시작한다.
 * 5. Java의 /는 0 쪽으로 버리므로(-7 / 2 == -3) 문제의 음수 나눗셈 규칙과 같다.
 */
public class Problem14888 {

    static int min = Integer.MAX_VALUE;
    static int max = Integer.MIN_VALUE;

    private static void dfs(int[] nrr, int[] cmd, int num, int k) {
        if(k == nrr.length) {
            min = Math.min(num, min);
            max = Math.max(num, max);
            return;
        }

        for(int i = 0; i < 4; i++) {
            if(cmd[i] == 0) continue;
            cmd[i]--;
            switch(i) {
                case 0:
                    dfs(nrr, cmd, num + nrr[k],k + 1);
                    break;
                case 1:
                    dfs(nrr, cmd, num - nrr[k],k + 1);
                    break;
                case 2:
                    dfs(nrr, cmd, num * nrr[k],k + 1);
                    break;
                case 3:
                    dfs(nrr, cmd, num < 0 ? 0 - (num*-1 / nrr[k]) : num / nrr[k],k + 1);
                    break;
            }
            cmd[i]++;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        // 숫자 채우기
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] nrr = new int[N];
        for(int i = 0; i < N; i++) {
            nrr[i] = Integer.parseInt(st.nextToken());
        }

        // +, -, x, / 순서대로 채우기
        int[] cmd = new int[4];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < 4; i++) {
            cmd[i] = Integer.parseInt(st.nextToken());
        }

        dfs(nrr, cmd, nrr[0], 1);

        System.out.println(max + "\n" + min);
    }
}
