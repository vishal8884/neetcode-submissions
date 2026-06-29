class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        
        int[] arr = new int[26];

        for(int i=0;i<s.length();i++){
            char a = s.charAt(i);
            char b = t.charAt(i);

            arr[a-'a']++;
            arr[b-'a']--;
        }

        //System.out.println(Arrays.toString(arr));

        for(int i=0;i<arr.length;i++){
            if(arr[i] != 0){
                return false;
            }
        }

        return true;
    }
    /*
    in this approach all the char in s will be added with +1 and the one in t will be done -1
    because of if arr pos has -1 only then it means it is there only in b
    if arr pos has +1 only then it is there only in a
    if 0 measn its balanced and there in both
            abacd
            cadab

            a | b | c | d
            0 | 0 | 0 | 0

            a=2
            b=1
            c=1
            d=1

            a=2
            b=1
            c=1
            d=1
    */
}
