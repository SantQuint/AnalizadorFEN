import java.util.ArrayList;
import java.util.List;

public class FenLexer {
    private final String input;
    private final List<String> tokens = new ArrayList<>();

    public FenLexer(String input) throws FenException {
        this.input = input.trim();
        tokenize();
    }

    private void tokenize() throws FenException {
        String[] parts = input.split("\\s+");
        if (parts.length != 6) {
            throw new FenException("La cadena FEN debe tener 6 campos separados por espacios.");
        }
        for (String part : parts) {
            tokens.add(part);
        }
    }

    public List<String> getTokens() {
        return tokens;
    }
}
