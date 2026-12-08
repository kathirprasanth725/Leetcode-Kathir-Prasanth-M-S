// Last updated: 12/8/2026, 12:00:32 PM
1class Solution {
2    public int longestOnes(int[] nums, int k) {
3        int c=0;
4        int z=0;
5        int m=0;
6        int l=0;
7        for(int i=0;i<nums.length;i++){
8            if(nums[i]==1){
9                c++;
10            }
11           else{
12                z++;
13            }
14            while(z>k){
15               if(nums[l]==0){
16                z--;
17               }
18               else
19               c--;
20               l++;
21            }
22            c=i-l+1;
23            m=Math.max(m,c);
24        }
25        return m;
26    }
27}