class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character,Integer> mapa = new HashMap<>();
        HashMap<Character,Integer> mapb = new HashMap<>();

        for(int i=0;i<s.length();i++){
            char a = s.charAt(i);
            if(!mapa.containsKey(a)){
                mapa.put(a,1);
            }
            else{
                int count = mapa.get(a);
                mapa.put(a,count+1);
            }
        }

        for(int j=0;j<t.length();j++){
            char b = t.charAt(j);
            if(!mapb.containsKey(b)){
                mapb.put(b,1);
            }
            else{
                int count = mapb.get(b);
                mapb.put(b,count+1);
            }
        }

        for(Map.Entry<Character,Integer> entrya : mapa.entrySet()){
            char key = entrya.getKey();
            int val = entrya.getValue();

            if(mapb.containsKey(key) && mapb.get(key) == val){
                //Valid data as both key and val are same in mapa and mapb
            } else{
                return false;
            }
        }
    
        return true;
    }
    /*
            abacd
            cadab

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
