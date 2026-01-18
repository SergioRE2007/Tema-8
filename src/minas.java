public class minas {
    public static void main(String[] args) throws Exception {
        int num[][] = rellenabimina(8, 8, 0, 100);
        muestraarraybipaminas(num);
    }

    // Rellena el array con 1 (mina) si random > 80, 0 (vacio) si no
    public static int[][] rellenabimina(int filas, int columnas, int nummin, int nummax) {
        int array[][] = new int[filas][columnas];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                int aux = (int) (Math.random() * (nummax - nummin) + nummin);
                if (aux > 80) {
                    array[i][j] = 1;  // Mina
                } else {
                    array[i][j] = 0;  // Vacío
                }
            }
        }
        return array;
    }

    // NUEVA FUNCIÓN: Calcula el número de minas adyacentes
    public static int[][] calcularNumeros(int[][] minas) {
        int[][] resultado = new int[minas.length][minas[0].length];
        
        for (int i = 0; i < minas.length; i++) {
            for (int j = 0; j < minas[i].length; j++) {
                if (minas[i][j] == 1) {
                    // Si es una mina, ponemos -1 (para diferenciarlo)
                    resultado[i][j] = -1;
                } else {
                    // Contamos las minas alrededor
                    int contador = 0;
                    
                    // Revisamos todas las 8 celdas adyacentes
                    for (int di = -1; di <= 1; di++) {
                        for (int dj = -1; dj <= 1; dj++) {
                            if (di == 0 && dj == 0) continue; // Nos saltamos la celda actual
                            
                            int ni = i + di;
                            int nj = j + dj;
                            
                            // Verificamos que está dentro del array (sin errores en esquinas)
                            if (ni >= 0 && ni < minas.length && nj >= 0 && nj < minas[i].length) {
                                if (minas[ni][nj] == 1) {
                                    contador++;
                                }
                            }
                        }
                    }
                    resultado[i][j] = contador;
                }
            }
        }
        return resultado;
    }

    // Muestra el tablero con números (como buscaminas)
    public static void muestraarraybipaminas(int[][] array) {
        int[][] numeros = calcularNumeros(array);  // Calculamos los números
        
        for (int i = 0; i < numeros.length; i++) {
            // Dibuja la línea superior con bordes
            for (int j = 0; j < numeros[i].length; j++) {
                if (j == 0 && i == 0) {
                    System.out.print("┌");
                }
                if (j == 0 && !(i == 0) && !(i == numeros.length - 1)) {
                    System.out.print("├");
                }
                if (j == 0 && i == numeros.length - 1) {
                    System.out.print("└");
                }
                if (j == 0) {
                    System.out.print("────");
                } else if (i == 0) {
                    System.out.print("┬────");
                } else {
                    System.out.print("┼────");
                }
                if (j == numeros[i].length - 1 && !(i == 0) && !(i == numeros.length - 1)) {
                    System.out.print("┤");
                }
                if (j == numeros[i].length - 1 && i == 0) {
                    System.out.print("┐");
                }
                if (j == numeros[i].length - 1 && i == numeros.length - 1) {
                    System.out.print("┘");
                }
            }
            System.out.println();
            
            // Dibuja el contenido de la fila
            for (int j = 0; j < numeros[i].length; j++) {
                System.out.print("│");
                if (numeros[i][j] == -1) {
                    // Es una mina
                    System.out.print("  * ");
                } else if (numeros[i][j] == 0) {
                    // Celda vacía (sin minas alrededor)
                    System.out.print("    ");
                } else {
                    // Muestra el número de minas adyacentes
                    System.out.printf(" %d  ", numeros[i][j]);
                }
                if (j == numeros[i].length - 1) {
                    System.out.print("│");
                }
            }
            System.out.println();
        }
        
        // Dibuja la línea inferior
        for (int j = 0; j < numeros[0].length; j++) {
            if (j == 0) {
                System.out.print("└");
            }
            if (j != numeros[0].length - 1) {
                System.out.print("────┴");
            } else {
                System.out.print("────┘");
            }
        }
        System.out.println();
    }
}
