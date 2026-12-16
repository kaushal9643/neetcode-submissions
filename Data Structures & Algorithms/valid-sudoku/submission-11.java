class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> st = new HashSet<>();

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length; j++){
                if(board[i][j] == '.') continue;

                String row = board[i][j]+" found in row "+i;
                String col = board[i][j]+" found in col "+j;
                String box = board[i][j]+" found in box "+(i/3)+" "+(j/3);

                if(st.contains(row) || st.contains(col) || st.contains(box)){
                    return false;
                }
                st.add(row);
                st.add(col);
                st.add(box);
            }
        }
        return true;
    }
}
