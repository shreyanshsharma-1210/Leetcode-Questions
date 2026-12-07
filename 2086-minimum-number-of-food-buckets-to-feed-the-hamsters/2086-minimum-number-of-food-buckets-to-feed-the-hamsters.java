class Solution {
    public int minimumBuckets(String xhamsters) {
        char[] str = xhamsters.toCharArray();
        int count = 0;
        
        for(int i = 0;i<str.length;i++)
        {
            if(str[i] == 'H')
            {
                if(i>0 && str[i-1] == 'B')
                {
                    continue;
                }
                
                if(i+1 < str.length && str[i+1] == '.')
                {
                    str[i+1] = 'B';
                }
                
                else if(i>0 && str[i-1] == '.')
                {
                    str[i-1] = 'B';
                }
                
                else
                {
                    return -1;
                }
                
                count++;
            }
        }
        
        return count;
    }
}