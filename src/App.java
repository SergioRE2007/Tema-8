public class App {
    public static void main(String[] args) throws Exception {

        int num[][] = rellenabimina(8, 8, 0, 100);
        muestraarraybipapumina(num);
    }

    public static int[][] rellenabi(int filas, int columnas, int nummin, int nummax) {
        int array[][] = new int[filas][columnas];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = (int) (Math.random() * (nummax - nummin) + nummin);
                
            }
        }
        return array;
    }
    public static int[][] rellenabimina(int filas, int columnas, int nummin, int nummax) {
        int array[][] = new int[filas][columnas];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                int aux = (int) (Math.random() * (nummax - nummin) + nummin);
                if (aux > 80) {
                    array[i][j] = 1;
                } else {
                    array[i][j] = 0;
                }
            }
        }
        return array;
    }


    public static void muestraarraybi(int array[][]) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.printf(array[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void muestraarraybipapu(int array[][]) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (j == 0 && i == 0) {
                    System.out.print("┌");
                }
                if (j == 0 && !(i == 0) && !(i == array.length)) {
                    System.out.print("├");
                }
                if (j == 0) {
                    System.out.print("────");
                } else if (i == 0) {
                    System.out.print("┬────");
                } else {
                    System.out.print("┼────");
                }
                if (j == array[i].length - 1 && !(i == 0) && !(i == array.length)) {
                    System.out.print("┤");
                }
                if (j == array[i].length - 1 && i == 0) {
                    System.out.print("┐");
                }
            }
            System.out.println();
            for (int j = 0; j < array[i].length; j++) {
                System.out.printf("│ %-3d", array[i][j]);
                if (j == array[i].length - 1) {
                    System.out.print("│");
                }
            }
            System.out.println();
            if (i == array.length - 1) {
                for (int j = 0; j < array[i].length; j++) {
                    if (j == 0) {
                        System.out.print("└");
                    }
                    if (j != array[i].length - 1) {
                        System.out.print("────┴");
                    } else {
                        System.out.print("────┘");
                    }
                }
            }
        }
    }

    public static void muestraarraybipapumina(int array[][]) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (j == 0 && i == 0) {
                    System.out.print("┌");
                }
                if (j == 0 && !(i == 0) && !(i == array.length)) {
                    System.out.print("├");
                }
                if (j == 0) {
                    System.out.print("────");
                } else if (i == 0) {
                    System.out.print("┬────");
                } else {
                    System.out.print("┼────");
                }
                if (j == array[i].length - 1 && !(i == 0) && !(i == array.length)) {
                    System.out.print("┤");
                }
                if (j == array[i].length - 1 && i == 0) {
                    System.out.print("┐");
                }
            }
            System.out.println();
            for (int j = 0; j < array[i].length; j++) {
                System.out.print("│"+ ((array[i][j]==1)? "  * ":"    ") );
                if (j == array[i].length - 1) {
                    System.out.print("│");
                }
            }
            System.out.println();
            if (i == array.length - 1) {
                for (int j = 0; j < array[i].length; j++) {
                    if (j == 0) {
                        System.out.print("└");
                    }
                    if (j != array[i].length - 1) {
                        System.out.print("────┴");
                    } else {
                        System.out.print("────┘");
                    }
                }
            }
        }

    }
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

}
