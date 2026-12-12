class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> hts = new HashMap<Character, Integer>();

        for (int i = 0; i < s.length(); i++ ){
            Integer temp = hts.get(s.charAt(i));
            if (temp == null){
                hts.put(s.charAt(i), 1);
            } else {
                temp = temp + 1;
                hts.put(s.charAt(i), temp);
            }
        }
        for (int i = 0; i < t.length(); i++ ){
            Integer temp = hts.get(t.charAt(i));
            if (temp == null){
                return false;
            } else if (temp == 1){
                hts.remove(t.charAt(i));
            } else {
                temp = temp - 1;
                hts.put(t.charAt(i), temp);
            }
        }
        return hts.isEmpty();
    } 
}
