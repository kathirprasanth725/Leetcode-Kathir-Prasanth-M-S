// Last updated: 12/12/2026, 10:00:43 AM
1class Solution {
2    boolean pal(String s,int l,int r){
3        while(l<r){
4            if(s.charAt(l)!=s.charAt(r)) {
5                return false;
6            }    
7            l++;
8            r--;
9            }
10            return true;
11    }
12    public int countSubstrings(String s) {
13        int count=0;
14
15        for(int i=0;i<s.length();i++){
16            for(int j=i;j<s.length();j++){
17                if(pal(s,i,j)==true){
18                    count++;
19                }
20            }
21        }
22        return count;
23    }
24}