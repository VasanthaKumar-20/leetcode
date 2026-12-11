class Solution {
    public List<Integer> partitionLabels(String s) {
        int len = s.length();
        HashMap<Character,Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<len;i++)
        {
            map.put(s.charAt(i),i);
        }
        int start=0;
        int end=map.get(s.charAt(0));
        for(int i=0;i<=end;i++)
        {
            int curMax=map.get(s.charAt(i));
            if(curMax>end)
            {
                end=curMax;
            }
            if(i==end)
            {
                list.add(end+1-start);
                start=end+1;
                if(start<len)
                {
                    end=map.get(s.charAt(start));
                }
            }
        }
        return list;
    }
}