class Solution {
    public int firstUniqChar(String s) {
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
        int len = s.length();
        for(int i=0;i<len;i++)
        {
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int ans=0;
        for(char ch:s.toCharArray())
        {
            if(map.get(ch)==1)
            {
                return ans;
            }
            ans++;
        }
        return -1;
    }
}