// 자신 막대기 기준으로 왼쪽 막대기 높이 최대값과 오른쪽 막대기 높이 최대값중에서 이중 최소값 높이차의 합


import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int H = Integer.parseInt(st.nextToken());
        int W = Integer.parseInt(st.nextToken());

        int[] height = new int[W];
        int[] leftMax = new int[W];
        int[] rightMax = new int[W];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < W; i++) {
            height[i] = Integer.parseInt(st.nextToken());
        }

        // 왼쪽 최대 구하기
        leftMax[0] = height[0];

        for (int i = 1; i < W; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        // 오른쪽 최대 구하기
        rightMax[W - 1] = height[W - 1];

        for (int i = W - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        // 빗물 계산
        int sum = 0;

        for (int i = 0; i < W; i++) {
            sum += Math.max(0, Math.min(leftMax[i], rightMax[i]) - height[i]);
        }

        System.out.println(sum);
    }
}