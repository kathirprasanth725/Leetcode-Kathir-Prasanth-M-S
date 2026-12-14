// Last updated: 12/14/2026, 4:15:36 PM
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3    String pref=strs[0];
4    int preflen=pref.length();
5
6    for(int i=1;i<strs.length;i++){
7        String ss=strs[i];
8
9        while(preflen>ss.length() || !pref.equals(ss.substring(0,preflen))){
10            preflen--;
11
12            if(preflen==0) return "";
13
14            pref=pref.substring(0,preflen);
15        }
16    }
17    return pref;
18    }
19}