// Last updated: 12/12/2026, 3:19:31 PM
1class Solution {
2    public int totalFruit(int[] fruits) {
3        int l=0;
4        int c=0;
5        int a=0;
6        HashMap<Integer,Integer> m=new HashMap<>();
7        for(int r=0;r<fruits.length;r++){
8            m.put(fruits[r],m.getOrDefault(fruits[r],0)+1);
9            while(m.size()>2){
10               
11                m.put(fruits[l],m.get(fruits[l])-1);
12                if(m.get(fruits[l])==0){
13                    m.remove(fruits[l]);
14                }
15                l++;
16            }
17            c=r-l+1;
18            a=Math.max(a,c);    
19        }
20        return a;
21    }
22}