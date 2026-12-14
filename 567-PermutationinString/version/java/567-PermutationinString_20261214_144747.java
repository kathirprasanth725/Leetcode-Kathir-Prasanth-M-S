// Last updated: 12/14/2026, 2:47:47 PM
1class Solution {
2    public boolean checkInclusion(String s1, String s2) {
3        HashMap<Character,Integer> hm=new HashMap<>();
4        HashMap<Character,Integer> m=new HashMap<>();
5        for(char ch:s1.toCharArray()){
6            m.put(ch,m.getOrDefault(ch,0)+1);
7        }
8        int l=0;
9        for(int i=0;i<s2.length();i++){
10            char x=s2.charAt(i);
11            hm.put(x,hm.getOrDefault(x,0)+1);
12            while(i-l+1>s1.length()){
13                    char ch=s2.charAt(l);
14                    l++;
15
16                    hm.put(ch,hm.get(ch)-1);
17                    if(hm.get(ch)==0){
18                        hm.remove(ch);
19                    }
20            }
21
22            if(hm.equals(m)){
23                return true;
24            }
25           
26        }
27        return false;
28    }
29}