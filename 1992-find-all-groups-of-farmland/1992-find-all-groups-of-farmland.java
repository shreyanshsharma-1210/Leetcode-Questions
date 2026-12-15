class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> res = new ArrayList<>();
        
        for(int i = 0;i<n;i++)
        {
            for(int j = 0;j<m;j++)
            {
                if(land[i][j] == 1)
                {
                    int a = i;
                    int b = j;
                    
                    while(a<n && land[a][j]==1) a++;
                    
                    while(b<m && land[i][b]==1) b++;
                    
                    res.add(new int[]{i, j,a-1,b-1});
                    
                    for(int k = i;k<a;k++)
                    {
                        for(int l = j;l<b;l++)
                        {
                            land[k][l] = 0;
                        }
                    }
                }
            }
        }
        
        return res.toArray(new int[res.size()][]);
    }
}