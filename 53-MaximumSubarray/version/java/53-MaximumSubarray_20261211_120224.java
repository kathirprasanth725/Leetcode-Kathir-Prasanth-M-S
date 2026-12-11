// Last updated: 12/11/2026, 12:02:24 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int sum=0;
4        int sum1=0;
5        int max=Integer.MIN_VALUE;
6        int min=0;
7        int ans=0;
8        for(int i=0;i<nums.length;i++){
9            sum+=nums[i];
10            sum1=nums[i];
11
12            max=Math.max(sum,max);
13            min=Math.min(sum,min);
14            
15            if(sum<0){
16                sum=0;
17            }
18            if(sum1>0){
19                sum1=0;
20            }
21        }
22           return max;
23    }
24}