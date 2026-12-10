// Last updated: 12/10/2026, 12:22:13 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3    HashSet<Integer> set=new HashSet<>();
4    for(int i=0;i<nums.length;i++){
5       
6        if(set.contains(nums[i])){
7            return true;
8        }
9         set.add(nums[i]);
10    } 
11    return false;
12    }
13}