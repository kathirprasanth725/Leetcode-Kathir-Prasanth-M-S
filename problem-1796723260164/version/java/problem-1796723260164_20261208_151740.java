// Last updated: 12/8/2026, 3:17:40 PM
1class Solution {
2    public int missingNumber(int[] nums) {
3        int sum=0;
4        int n=nums.length;
5        for(int i=0;i<nums.length;i++){
6            sum+=nums[i];
7        }
8        int c=n*(n+1)/2 -sum;
9        return c;
10    }
11}