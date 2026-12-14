// Last updated: 12/14/2026, 12:41:12 PM
1class Solution {
2    public int ans(int[] nums,int k){
3                int l=0;
4        int c=0;
5        if(k == 0)
6    return 0;
7        HashMap<Integer,Integer> m=new HashMap<>();
8        for(int i=0;i<nums.length;i++){
9            m.put(nums[i],m.getOrDefault(nums[i],0)+1);
10            while(m.size()>k){
11                m.put(nums[l],m.get(nums[l])-1);
12                if(m.get(nums[l])==0){
13                    m.remove(nums[l]);
14                }
15                l++;
16            }
17            c+=i-l+1;
18        }
19        return c;
20     
21    }
22    public int subarraysWithKDistinct(int[] nums, int k) {
23   return ans(nums, k) -ans( nums, k-1);
24    }
25}