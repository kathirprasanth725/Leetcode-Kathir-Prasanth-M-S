// Last updated: 12/14/2026, 11:42:13 AM
1class Solution {
2    public int minSubArrayLen(int target, int[] nums) {
3        int sum=0;
4        int m=Integer.MAX_VALUE;
5        int l=0;
6        int c=0;
7        for(int i=0;i<nums.length;i++){
8            sum+=nums[i];
9            while(sum>=target){
10                 c=i-l+1;
11                m=Math.min(m,c);
12
13                sum-=nums[l];
14                l++;
15            }
16          
17         
18           
19        }
20           if(m==Integer.MAX_VALUE)
21            return 0;
22            else
23            return m;
24    }
25}