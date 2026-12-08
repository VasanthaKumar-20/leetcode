class Solution {
    public boolean isAnagram(String s, String t) {
        TreeMap<Character,Integer> map1 = new TreeMap<>();
        TreeMap<Character,Integer> map2 = new TreeMap<>();
        for(char ch:s.toCharArray())
        {
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        for(char ch:t.toCharArray())
        {
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }
        if(map1.size()!=map2.size())
        {
            return false;
        }
        for(char key1:map1.keySet())
        {
            if(!map2.containsKey(key1))
            {
                return false;
            }
            else if(!map1.get(key1).equals(map2.get(key1)))
            {
                return false;
            }
        }
        System.out.println(map1);
        System.out.println(map2);
        return true;
    }
}