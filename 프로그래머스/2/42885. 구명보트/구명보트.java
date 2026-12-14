import java.util.*;
class Solution {
    public int solution(int[] people, int limit) {
        Arrays.sort(people);
        //투포인터 사용
        int left = 0;
        int right = people.length - 1;
        int boats = 0;
        
        while (left <= right) {
            if (left < right && people[left] + people[right] <= limit) {
                left++;  // 가장 가벼운 사람도 같이 탑승
            }

            right--;  // 가장 무거운 사람은 매번 탑승
            boats++;
        }
        return boats;

    }
}