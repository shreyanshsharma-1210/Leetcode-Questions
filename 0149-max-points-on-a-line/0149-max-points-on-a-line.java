class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        
        if(n<=2) return n;
        
        int ans = 1;
        
        for(int i = 0;i<n;i++)
        {
            for(int j = i+1;j<n;j++)
            {
                int count = 2;
                
                int x1 = points[i][0];
                int y1 = points[i][1];
                
                int x2 = points[j][0];
                int y2 = points[j][1];
                
                for(int k = 0;k<n;k++)
                {
                    if(k==i || k==j) continue;
                    
                    int x3 = points[k][0];
                    int y3 = points[k][1];
                    
                    long area = (long) (x2-x1)*(y3-y1) - (long) (y2-y1)*(x3-x1);
                    
                    if(area == 0) count++;
                }
                
                ans = Math.max(ans,count);
            }
        }
        
        return ans;
    }
}