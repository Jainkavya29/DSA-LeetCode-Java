class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;
        if(m * n != r * c){
            return mat;
        }
        int[][] res = new int[r][c];
        int total = m * n;
        for(int i = 0; i< total; i++){
            res[i / c][i % c] = mat[i / n][i % n];
        }
        return res;
    }
}