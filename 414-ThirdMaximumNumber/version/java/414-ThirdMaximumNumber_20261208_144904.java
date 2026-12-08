// Last updated: 12/8/2026, 2:49:04 PM
1class Solution {
2    public int thirdMax(int[] nums) {
3int first=nums[0], second=Integer.MIN_VALUE;
4for(int x:nums)
5{
6      if(first<x)
7      {
8        second=first;
9        first=x;
10      }
11      else if(second<x && first!=x)
12      {
13        second=x;
14      }
15}
16 int third=Integer.MIN_VALUE,COUNT=0;
17for(int x:nums)
18{
19if(x<second && third<=x)
20{
21    third=x;
22    COUNT++;
23}
24}
25if(third==Integer.MIN_VALUE&&COUNT==0)
26return first;
27else return third;
28}
29}