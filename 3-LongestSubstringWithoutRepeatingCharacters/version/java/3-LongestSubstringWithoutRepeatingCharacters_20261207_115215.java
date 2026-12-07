// Last updated: 12/7/2026, 11:52:15 AM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3    HashSet <Character> set=new HashSet<>();
4    if(s.length()==1)
5    return s.length();
6
7    int max=0;
8    int l=0;
9    for(int i=0;i<s.length();i++){
10
11        while(set.contains(s.charAt(i))){
12            set.remove(s.charAt(l));
13            l++;
14        }
15        if(!set.contains(s.charAt(i))){
16            set.add(s.charAt(i));
17        }
18
19
20            max=Math.max(max,set.size());
21    }
22    return max;
23    }
24}