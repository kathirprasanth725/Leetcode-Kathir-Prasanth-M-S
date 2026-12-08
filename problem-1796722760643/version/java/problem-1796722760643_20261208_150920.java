// Last updated: 12/8/2026, 3:09:20 PM
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int sum=0,i;
5        for(i=0;i<n;i++){
6            sum+=nums[i];
7        }
8        int x=n*(n+1)/2;
9        return x-sum;
10
11    }
12}