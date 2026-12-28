public class SudokuSolver {

    public void solveSudoku(char[][] board) {

        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];

        int[] empty = new int[81];
        int count = 0;

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {

                if (board[r][c] == '.') {
                    empty[count++] = r * 9 + c;
                } else {

                    int bit = 1 << (board[r][c] - '1');
                    int box = (r / 3) * 3 + c / 3;

                    rows[r] |= bit;
                    cols[c] |= bit;
                    boxes[box] |= bit;
                }
            }
        }

        solve(board, empty, 0, count, rows, cols, boxes);
    }

    private boolean solve(
        char[][] board,
        int[] empty,
        int index,
        int count,
        int[] rows,
        int[] cols,
        int[] boxes
    ) {

        if (index == count) {
            return true;
        }

        int best = -1;
        int minOptions = 10;

        for (int i = index; i < count; i++) {

            int pos = empty[i];

            int r = pos / 9;
            int c = pos % 9;
            int box = (r / 3) * 3 + c / 3;

            int available = ~(rows[r] | cols[c] | boxes[box]) & 0x1FF;

            int options = Integer.bitCount(available);

            if (options < minOptions) {
                minOptions = options;
                best = i;
            }

            if (options == 1) {
                break;
            }
        }

        if (minOptions == 0) {
            return false;
        }

        int temp = empty[index];
        empty[index] = empty[best];
        empty[best] = temp;

        int pos = empty[index];

        int r = pos / 9;
        int c = pos % 9;
        int box = (r / 3) * 3 + c / 3;

        int available = ~(rows[r] | cols[c] | boxes[box]) & 0x1FF;

        while (available != 0) {

            int bit = available & -available;
            available -= bit;

            int digit = Integer.numberOfTrailingZeros(bit);

            board[r][c] = (char) ('1' + digit);

            rows[r] |= bit;
            cols[c] |= bit;
            boxes[box] |= bit;

            if (solve(board, empty, index + 1,
                      count, rows, cols, boxes)) {
                return true;
            }

            board[r][c] = '.';

            rows[r] ^= bit;
            cols[c] ^= bit;
            boxes[box] ^= bit;
        }

        temp = empty[index];
        empty[index] = empty[best];
        empty[best] = temp;

        return false;
    }
}