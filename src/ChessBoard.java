public class ChessBoard {
    private final String[][] board;

    private ChessBoard(String[][] board) {
        this.board = board;
    }

    public static ChessBoard fromFEN(String[] ranks) throws FenException {
        String[][] board = new String[8][8];

        for (int i = 0; i < 8; i++) {
            String row = ranks[i];
            int col = 0;

            for (char c : row.toCharArray()) {
                if (Character.isDigit(c)) {
                    int empty = c - '0';
                    col += empty;
                } else if ("pnbrqkPNBRQK".indexOf(c) != -1) {
                    board[i][col++] = String.valueOf(c);
                } else {
                    throw new FenException("Fila " + (8 - i) + " contiene carácter inválido: '" + c + "'");
                }
            }

            if (col != 8) {
                throw new FenException("La fila " + (8 - i) + " no tiene 8 casillas.");
            }
        }

        return new ChessBoard(board);
    }

    public String[][] getBoard() {
        return board;
    }
}
