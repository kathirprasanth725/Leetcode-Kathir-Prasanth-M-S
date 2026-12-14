// Last updated: 12/14/2026, 2:23:06 PM
1class Solution {
2    public List<Integer> findAnagrams(String s, String p) {
3       HashMap<Character,Integer> hm=new HashMap<>(); 
4       HashMap<Character,Integer> m=new HashMap<>(); 
5       List<Integer> ans=new ArrayList<>();
6       int l=0;
7       for(char ch:p.toCharArray()){
8        m.put(ch,m.getOrDefault(ch,0)+1);
9       }
10
11       for(int i=0;i<s.length();i++){
12       char ch=s.charAt(i);
13
14        hm.put(ch,hm.getOrDefault(ch,0)+1);
15
16        while(i-l+1>p.length()){
17            char rem=s.charAt(l);
18            l++;
19            hm.put(rem,hm.get(rem)-1);
20        
21        if(hm.get(rem)==0){
22            hm.remove(rem);
23        }
24        }
25        if(hm.equals(m)){
26            ans.add(l);
27        }
28       }
29       return ans;
30    }
31}