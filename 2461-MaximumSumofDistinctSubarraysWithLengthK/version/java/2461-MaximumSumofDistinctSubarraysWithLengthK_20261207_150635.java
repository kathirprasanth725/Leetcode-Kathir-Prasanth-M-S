// Last updated: 12/7/2026, 3:06:35 PM
1class Solution {
2    public long maximumSubarraySum(int[] nums, int k) {
3        long sum=0;
4        long max=0;
5        HashMap <Integer,Integer> hm=new HashMap<>();
6
7        for(int i=0;i<k;i++){
8            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
9            sum+=nums[i];
10        }
11            if(hm.size()==k){
12         max=Math.max(sum,max);
13            }
14
15    
16
17        for(int r=1;r<=nums.length-k;r++){
18        sum-=nums[r-1];
19        hm.put(nums[r-1],hm.get(nums[r-1])-1);
20
21        if(hm.get(nums[r-1])==0){
22            hm.remove(nums[r-1]);
23        }
24            int newindex=r+k-1;
25
26            hm.put(nums[newindex],hm.getOrDefault(nums[newindex],0)+1);
27            sum+=nums[newindex];
28
29            if(hm.size()==k){
30                max=Math.max(max,sum);
31            }
32        }
33        return max;
34    }
35}