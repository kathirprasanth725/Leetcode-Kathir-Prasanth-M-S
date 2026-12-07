// Last updated: 12/7/2026, 1:42:14 PM
1class Solution {
2    public int maxArea(int[] height) {
3        int l=0;
4        int r=height.length-1;
5        int max=0;
6        while(l<r){
7            int min=height[l];
8            min=Math.min(min,height[r]);
9        
10        int breath=r-l;
11
12        int area=min*breath;
13        if(height[l]<height[r]){
14            l++;
15        }
16        else{
17            r--;
18        }
19        max=Math.max(area,max);
20        }
21        return max;
22    }
23}