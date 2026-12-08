// Last updated: 12/8/2026, 11:41:11 AM
1class Solution {
2    public int numSubarrayProductLessThanK(int[] nums, int k) {
3        int count=0;
4        int prod=1;
5        int left=0;
6        for(int i=0;i<nums.length;i++){
7            prod*=nums[i];
8       
9
10            while(prod>=k && left<=i){
11               
12                prod/=nums[left];
13                left++;
14            }
15            count+=i-left+1;
16        }
17
18        return count;
19    }
20}