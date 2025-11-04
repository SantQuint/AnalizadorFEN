# Proyecto Final - Analizador FEN en Java 

Santiago Quintero Rodriguez

## Descripción
Programa en Java que analiza y valida una cadena FEN de ajedrez utilizando un analizador léxico y sintáctico.
El sistema valida cada campo según la gramática BNF del formato FEN y muestra el tablero gráficamente con Java Swing y Unicode.



## Tecnologías
- Java 17 o superior
- Swing 


## Flujo del programa
1. El usuario introduce una cadena FEN.
2. FenLexer divide la cadena en tokens.
3. FenParser valida la estructura de cada token.
4. ChessBoard genera la matriz 8×8.
5. BoardGUI muestra el tablero con Unicode.


## Ejemplo de uso
Introduce una cadena FEN:
rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1


Resultado:
- Ventana con el tablero inicial.
- Información: turno, enroques, etc.
