class Solution {

    public String encode(List<String> strs) {
        String enc = "";
        for(String s : strs){
            enc = enc + s + "~";
        }

        return enc; //Hello|World|three
    }

    public List<String> decode(String str) {
        System.out.println(str);
        List<String> res = new ArrayList<>();
        String curr = "";

        for(int i=0;i<str.length();i++){
            if(str.charAt(i) == '~'){
                res.add(curr);
                curr = "";
                continue;
            }
            curr = curr + str.charAt(i);
        }

        return res;
    }
}
