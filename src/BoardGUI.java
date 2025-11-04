import javax.swing.*;
import java.awt.*;

public class BoardGUI extends JFrame {
    private final ChessBoard board;
    private final String sideToMove;
    private final String castling;
    private final String enPassant;
    private final String halfMove;
    private final String fullMove;

    public BoardGUI(ChessBoard board, String sideToMove, String castling,
                    String enPassant, String halfMove, String fullMove) {

        this.board = board;
        this.sideToMove = sideToMove;
        this.castling = castling;
        this.enPassant = enPassant;
        this.halfMove = halfMove;
        this.fullMove = fullMove;

        setTitle("Tablero FEN - Analizador Sintáctico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        add(createBoardPanel(), BorderLayout.CENTER);
        add(createInfoPanel(), BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel createBoardPanel() {
        JPanel panel = new JPanel(new GridLayout(8, 8));
        String[][] cells = board.getBoard();

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                JLabel cell = new JLabel(unicodePiece(cells[i][j]), SwingConstants.CENTER);
                cell.setFont(new Font("Serif", Font.PLAIN, 36));

                if ((i + j) % 2 == 0) {
                    cell.setBackground(new Color(240, 217, 181)); // beige claro
                } else {
                    cell.setBackground(new Color(181, 136, 99));  // marrón
                }

                cell.setOpaque(true);
                panel.add(cell);
            }
        }

        return panel;
    }

    private JPanel createInfoPanel() {
        JPanel infoPanel = new JPanel(new GridLayout(2, 3));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        infoPanel.add(new JLabel("Turno: " + (sideToMove.equals("w") ? "Blancas" : "Negras")));
        infoPanel.add(new JLabel("Enroques: " + (castling.equals("-") ? "Ninguno" : castling)));
        infoPanel.add(new JLabel("Al paso: " + enPassant));
        infoPanel.add(new JLabel("½ mov: " + halfMove));
        infoPanel.add(new JLabel("Movida #: " + fullMove));

        return infoPanel;
    }

    private String unicodePiece(String piece) {
        if (piece == null || piece.isEmpty()) {
            return ""; // Casilla vacía
        }

        return switch (piece) {
            case "P" -> "♙";
            case "N" -> "♘";
            case "B" -> "♗";
            case "R" -> "♖";
            case "Q" -> "♕";
            case "K" -> "♔";
            case "p" -> "♟";
            case "n" -> "♞";
            case "b" -> "♝";
            case "r" -> "♜";
            case "q" -> "♛";
            case "k" -> "♚";
            default -> "";
        };
    }

    public void showBoard() {
        setVisible(true);
    }
}
