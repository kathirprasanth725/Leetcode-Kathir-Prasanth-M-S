// Last updated: 12/12/2026, 1:37:53 PM
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int arr[]=new int[nums.length];
4        arr[0]=nums[0];
5        int prefix=nums[0];
6        int ans=0;
7        for(int i=1;i<nums.length;i++){
8            prefix+=nums[i];
9            arr[i]=prefix;
10        }
11
12        for(int i=0;i<nums.length;i++){
13
14            if(i==0){
15            if(0==arr[nums.length-1]-arr[i]){
16            return i;
17            }
18            }
19           else if(arr[i-1]==arr[nums.length-1]-arr[i]){
20               return i;
21            }
22        }
23        return -1;
24    }
25}