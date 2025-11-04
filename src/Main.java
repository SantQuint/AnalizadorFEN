import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce una cadena FEN:");
        String fen = scanner.nextLine();

        try {
            // 1. Analizador léxico: separa la cadena FEN en tokens
            FenLexer lexer = new FenLexer(fen);

            // 2. Analizador sintáctico: valida los tokens según la gramática
            FenParser parser = new FenParser(lexer);
            parser.parse();

            // 3. Construcción del tablero a partir de la primera parte FEN
            ChessBoard board = parser.getChessBoard();

            // 4. Interfaz gráfica: muestra el tablero y la info de la posición
            BoardGUI gui = new BoardGUI(
                    board,
                    parser.getSideToMove(),
                    parser.getCastling(),
                    parser.getEnPassant(),
                    parser.getHalfMove(),
                    parser.getFullMove()
            );
            gui.showBoard();

        } catch (FenException e) {
            System.err.println("Cadena FEN inválida: " + e.getMessage());
        }
    }
}
