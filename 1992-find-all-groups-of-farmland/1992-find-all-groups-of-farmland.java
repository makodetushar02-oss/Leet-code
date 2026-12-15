class Solution {
    public int[][] findFarmland(int[][] land) {
        int m= land.length;
        int n= land[0].length;
        List<int[]> list = new ArrayList<>();
        for(int i = 0; i <m; i++){
            for(int j = 0; j < n; j++){
                if(land[i][j] == 1){
                    int i2 = i;
                    int j2 = j;
                    while(j2 + 1 < n && land[i][j2+1] == 1){
                        j2++;
                    }
                     while(i2 + 1 < m && land[i2+1][j] == 1){
                        i2++;
                    }
                    for(int k = i ; k<=i2; k++){
                        for(int l = j; l <= j2; l++){
                            land[k][l] = 0;
                        }
                    }
                    list.add(new int[]{i,j,i2,j2});
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }
}