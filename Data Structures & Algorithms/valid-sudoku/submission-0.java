class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0; i < 9; i++){
            HashSet<Character> row = new HashSet<>();
            HashSet<Character> col = new HashSet<>();
            HashSet<Character> box = new HashSet<>();
            for(int j = 0; j < 9; j++){
                char rownum = board[i][j];
                char colnum = board[j][i];
                char boxnum = board[(i/3 * 3 + j/3)][(i%3) * 3 + j % 3];
                if(Character.isDigit(rownum) && row.contains(rownum)){
                    return false;
                } else {
                    row.add(rownum);
                }
                if(Character.isDigit(colnum) && col.contains(colnum)){
                    return false;
                } else {
                    col.add(colnum);
                }
                if(Character.isDigit(boxnum) && box.contains(boxnum)){
                    return false;
                } else {
                    box.add(boxnum);
                }

            }
            
            
        }
        return true;
    }
}
