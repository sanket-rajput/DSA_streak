class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        int freq[] = new int[26];

        for(int i =0; i< s.length(); i++){
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;

        }

        for(int val : freq)
        {
            if(val!=0){
                return false;
            }
        }

        return true;



        // Map<Character, Integer> map = new HashMap<>();

        // for(int i =0; i< s.length(); i++){
        //     map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        // }

        // for(int i =0; i< t.length(); i++){
        //     char c = t.charAt(i);
        //     if(map.containsKey(c)){
        //         map.put(c, map.get(c) -1);
        //     }
        // }


        // if(map.isEmpty()){
        //     return true;
        // }
        // else{
        //     return false;
        // }



    }
}