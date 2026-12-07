// Last updated: 12/7/2026, 11:10:25 AM
1class Solution {
2    public void sortColors(int[] nums) {
3        int l=0;
4        int r=nums.length-1;
5        int m=0;
6        while(m<=r){
7            if(nums[m]==0){
8                int t=nums[l];
9                nums[l]=nums[m];
10                nums[m]=t;
11                l++;
12                m++;
13            }
14            else if(nums[m]==1){
15                m++;
16            }
17            else{
18                int y=nums[m];
19                nums[m]=nums[r];
20                nums[r]=y;
21                r--;
22            }
23        }
24        System.out.print(nums.toString());
25    }
26}