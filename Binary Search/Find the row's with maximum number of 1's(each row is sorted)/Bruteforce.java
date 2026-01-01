class Bruteforce{
    static int maxNoOfOnes(int[][] mat){
        int n = mat.length;
        int m = mat[0].length;
        int max = Integer.MIN_VALUE;
        int index = -1;
        for (int i = 0; i < n; i++) {
            int cnt = 0;
            for (int j = 0; j < m; j++) {
                if(mat[i][j] == 1)cnt++;
            }
            if(cnt > max){
                max = cnt;
                index = i;
            }    
        }
        return index;
    }
    public static void main(String[] args) {
        int[][] mat = {{0,0,1,1,1},{0,0,0,0,0},{0,1,1,1,1},{0,0,0,0,0},{0,1,1,1,1,}};
        int ans = maxNoOfOnes(mat);
        System.out.println(ans);
    }
}