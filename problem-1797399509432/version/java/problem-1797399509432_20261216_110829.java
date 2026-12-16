// Last updated: 12/16/2026, 11:08:29 AM
1class Solution {
2    public int reverse(int x) {
3        long ans=0;
4        while(x!=0){
5         long d = x%10;
6            ans=ans*10+d;
7            x/=10;
8        }
9     
10        if(ans<=Integer.MIN_VALUE || ans>=Integer.MAX_VALUE)
11        return 0;
12        else return (int)ans;
13       
14    }
15    }
16