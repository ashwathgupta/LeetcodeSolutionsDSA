class Solution {
    public int[] findDegrees(int[][] matrix) {

        int[] res = new int[matrix.length];

        for (int i = 0; i < matrix.length; i++) {
            int countOf1 = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 1) {
                    countOf1++;
                }
            }
            res[i] = countOf1;
        }
        return res;

    }
}