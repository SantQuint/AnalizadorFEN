import java.util.List;

public class FenParser {
    private final List<String> tokens;
    private ChessBoard chessBoard;

    // Campos FEN adicionales
    private String sideToMove;
    private String castling;
    private String enPassant;
    private String halfMove;
    private String fullMove;

    public FenParser(FenLexer lexer) {
        this.tokens = lexer.getTokens();
    }

    public void parse() throws FenException {
        validatePiecePlacement(tokens.get(0));
        validateSideToMove(tokens.get(1));
        validateCastling(tokens.get(2));
        validateEnPassant(tokens.get(3));
        validateHalfMove(tokens.get(4));
        validateFullMove(tokens.get(5));
    }

    private void validatePiecePlacement(String piecePlacement) throws FenException {
        String[] ranks = piecePlacement.split("/");
        if (ranks.length != 8) {
            throw new FenException("La colocación de piezas debe contener 8 filas.");
        }
        chessBoard = ChessBoard.fromFEN(ranks);
    }

    private void validateSideToMove(String side) throws FenException {
        if (!side.equals("w") && !side.equals("b")) {
            throw new FenException("El turno debe ser 'w' para blancas o 'b' para negras.");
        }
        this.sideToMove = side;
    }

    private void validateCastling(String castling) throws FenException {
        if (!castling.matches("(-|[KQkq]{1,4})")) {
            throw new FenException("Capacidad de enroque inválida.");
        }
        this.castling = castling;
    }

    private void validateEnPassant(String enPassant) throws FenException {
        if (!enPassant.equals("-") && !enPassant.matches("^[a-h][36]$")) {
            throw new FenException("Captura al paso inválida.");
        }
        this.enPassant = enPassant;
    }

    private void validateHalfMove(String halfMove) throws FenException {
        if (!halfMove.matches("\\d+")) {
            throw new FenException("El reloj de medio movimiento debe ser un número.");
        }
        this.halfMove = halfMove;
    }

    private void validateFullMove(String fullMove) throws FenException {
        if (!fullMove.matches("[1-9]\\d*")) {
            throw new FenException("El contador de movimientos completos debe ser un número positivo.");
        }
        this.fullMove = fullMove;
    }

    public ChessBoard getChessBoard() { return chessBoard; }
    public String getSideToMove() { return sideToMove; }
    public String getCastling() { return castling; }
    public String getEnPassant() { return enPassant; }
    public String getHalfMove() { return halfMove; }
    public String getFullMove() { return fullMove; }
}
