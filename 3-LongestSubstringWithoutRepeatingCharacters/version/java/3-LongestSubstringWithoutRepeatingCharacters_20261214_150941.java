// Last updated: 12/14/2026, 3:09:41 PM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3        int l=0;
4        int c=0;
5        int m=0;
6        HashSet<Character> set=new HashSet<>();
7        for(int r=0;r<s.length();r++){
8            char ch=s.charAt(r);
9                     
10            while(set.contains(ch)){     
11                set.remove(s.charAt(l));
12                l++;         
13            }
14            set.add(ch);
15            c=r-l+1; 
16            m=Math.max(c,m);
17        }
18        return m;
19    }
20}