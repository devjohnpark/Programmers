// 브루트포스: 1 ~ k 까지 모든 수를 배열에 나눈면 O(n^2)
// 이분탐탐색: 1 ~ k 까지 중간값으로 배열에 나눈면 O(nlogn)

// 문제풀이
// 1 ~ max 값 중에서 이분탐색으로 특정값 찾기
// 특정값으로 배열 값 나눠서 개수 합산
// cnt가 n이면 탈출
// cnt가 n보다 적으면, right 값을 mid-1
// cnt가 n보다 크면, left 값을 mid+1

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int k = Integer.parseInt(st.nextToken());
        int n = Integer.parseInt(st.nextToken());

        int[] nums = new int[k];

        long max = 1;

        for (int i = 0; i < k; i++) {
            nums[i] = Integer.parseInt(br.readLine());
            max = Math.max(max, nums[i]);
        }

        long left = 1;
        long right = max;

        while (left <= right) {

            long mid = (left + right) / 2;

            long cnt = 0;

            for (int i = 0; i < k; i++) {
                cnt += nums[i] / mid;
            }

            // 필요한 개수보다 적으면 길이를 줄여야 함
            if (cnt < n) {
                right = mid - 1;
            }
            // 필요한 개수 이상이면 더 긴 길이를 탐색
            else {
                left = mid + 1;
            }
        }

        // 탐색 종료 시 right는 조건을 만족하는 최대 길이
        System.out.println(right);
    }
}
