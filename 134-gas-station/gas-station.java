class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int len = gas.length;
        if(len==1)
        {
            return gas[0]>=cost[0]?0:-1;
        }
        for(int i=0;i<len;i++)
        {
            int c=i;
            int fuelLeft=gas[i];
            for(int j=0;j<len-1;j++)
            {
                fuelLeft-=cost[c];
                if(fuelLeft<=0)
                {
                    break;
                }
                c=c>=len-1?0:c+1;
                fuelLeft+=gas[c];
                if(j==len-2 && fuelLeft>=cost[c])
                {
                    return i;
                }
            }
        }
        return -1;
    }
}