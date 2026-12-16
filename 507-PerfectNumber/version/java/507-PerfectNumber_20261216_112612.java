// Last updated: 12/16/2026, 11:26:12 AM
1class Solution {
2    public boolean checkPerfectNumber(int num) {
3        int temp = num;
4        int sum = 0;
5        for(int i=1;i<num;i++){
6            if(num%i == 0) sum+=i;
7        }
8
9        if(temp == sum ) return true;
10        return false;
11    }
12}