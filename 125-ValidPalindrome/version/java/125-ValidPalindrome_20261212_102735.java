// Last updated: 12/12/2026, 10:27:35 AM
1class Solution {
2    public boolean isPalindrome(String s) {
3    s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
4    int l=0;
5    int r=s.length()-1;
6    boolean ans=true;
7    while(l<r){
8        if(s.charAt(l)!=s.charAt(r)){
9            ans = false;
10            return ans;
11        }
12        l++;
13        r--;
14        
15    }
16
17    return ans;
18
19    }
20}