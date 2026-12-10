// Last updated: 12/10/2026, 4:19:26 PM
1class Solution {
2    public List<List<String>> groupAnagrams(String[] strs) {
3
4        HashMap<String, List<String>> map = new HashMap<>();
5
6        for (String s : strs) {
7
8            char arr[] = s.toCharArray();
9            Arrays.sort(arr);
10
11            String key = new String(arr);
12            map.putIfAbsent(key, new ArrayList<>());
13
14            map.get(key).add(s);
15        }
16
17        return new ArrayList<>(map.values());
18    }
19}