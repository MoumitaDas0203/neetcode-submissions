class Solution {
    public boolean isAnagram(String s, String t) {
        
        return count(s).equals(count(t));

    }

    public HashMap<Character, Integer> count(String str){
        HashMap<Character, Integer> countMap = new HashMap<Character, Integer>();
        for (Character s: str.toCharArray()){
            if (!countMap.containsKey(s)){
                countMap.put(s, 1);
            } else {
               int count = countMap.get(s);
               countMap.put(s, count + 1); 
            } 
        }
        return countMap;
    }
}
