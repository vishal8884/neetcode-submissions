class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        Set<String> alreadyDoneSet = new HashSet<>();

        for(int i=0;i<strs.length;i++){
            String curr = strs[i]; 
            List<String> list = new ArrayList<>();
            list.add(curr);

            //this is added already as part of other
            if(alreadyDoneSet.contains(curr)) {
                continue;
            }

            for(int j=i+1;j<strs.length;j++){
                String elem = strs[j];
                if(isAnagram(curr,elem)) {
                    list.add(elem);
                    alreadyDoneSet.add(elem);
                }
            }
            res.add(list);
        }

        return res;
    }

    public static boolean isAnagram(String s, String t) {
        //act and cat
        if(s.length() != t.length()) {
            return false;
        }
        Map<Character,Integer> map1 = new HashMap<>();
        Map<Character,Integer> map2 = new HashMap<>();

        for(int i=0;i<s.length();i++){
            char curr1 = s.charAt(i);
            char curr2 = t.charAt(i);
            map1.put(curr1, map1.getOrDefault(curr1, 0) + 1);
            map2.put(curr2, map2.getOrDefault(curr2, 0) + 1);
        }

        return map1.equals(map2);
    }
}
