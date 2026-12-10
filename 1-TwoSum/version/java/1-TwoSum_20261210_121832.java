// Last updated: 12/10/2026, 12:18:32 PM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3    HashMap <Integer,Integer> map=new HashMap<>();
4    for(int i=0;i<nums.length;i++){
5        int x=target-nums[i];
6        if(map.containsKey(x)){
7            return new int[]{i,map.get(x)};
8        }
9        else{
10            map.put(nums[i],i);
11        }
12    }  
13    return new int[]{-1,-1};
14    }
15}