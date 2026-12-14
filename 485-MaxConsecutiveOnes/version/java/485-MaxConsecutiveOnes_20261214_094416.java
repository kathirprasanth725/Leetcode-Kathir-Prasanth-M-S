// Last updated: 12/14/2026, 9:44:16 AM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int c=0;
4        int m=0;
5       // HashMap<Integer,Integer> m=new HashMap<>();
6        for(int i=0;i<nums.length;i++){
7         //   m.put(nums[i],m.getOrDefault(nums[i],0)+1);
8            if(nums[i]==1){
9                c++;
10                m=Math.max(m,c);
11            }
12            if(nums[i]==0){
13                c=0;
14            }
15        }
16        return m;
17    }
18}