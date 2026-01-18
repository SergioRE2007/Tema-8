public class ejercicio1 {
    public static void main(String[] args) {
        int[][] papu = rellenabi(3, 6, 0, 100);
        muestraarraybipapusuma(papu);
        System.out.println();
        nummax(papu);
        nummin(papu);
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

    public static void muestraarraybipapusuma(int array[][]) {
        for (int i = 0; i < array.length + 1; i++) {
            for (int j = 0; j < array[0].length + 1; j++) {
                if (j == 0 && i == 0) {
                    System.out.print("┌");
                }
                if (j == 0 && !(i == 0) && !(i == array.length + 1)) {
                    System.out.print("├");
                }
                if (j == 0) {
                    System.out.print("────");
                } else if (i == 0) {
                    System.out.print("┬────");
                } else {
                    System.out.print("┼────");
                }
                if (j == array[0].length && !(i == 0) && !(i == array.length + 1)) {
                    System.out.print("┤");
                }
                if (j == array[0].length && i == 0) {
                    System.out.print("┐");
                }
            }
            System.out.println();
            if (i == array.length) {
                for (int j = 0; j < array[0].length; j++) {
                    int aux = 0;
                        for (int x = 0; x < array.length; x++) {
                            aux = aux + array[x][j];
                        }
                    
                    System.out.printf("│ %-3d", aux);
                    if (j == array[0].length) {
                        System.out.print("│");
                    }
                }
            } else {
                for (int j = 0; j < array[0].length; j++) {
                    System.out.printf("│ %-3d", array[i][j]);
                    if (j == array[0].length) {
                        System.out.print("│");
                    }
                }
            }
            int aux = 0;
            if (i < array.length) {
                for (int j = 0; j < array[0].length; j++) {
                    aux = aux + array[i][j];
                }
            } else{
                for (int j = 0; j < array.length; j++) {
                    for (int j2 = 0; j2 < array[0].length; j2++) {
                        aux = aux+ array[j][j2];
                    }
                }
            }
            System.out.printf("│ %-3d│", aux);
            System.out.println();
            if (i == array.length + 1 - 1) {
                for (int j = 0; j < array[0].length + 1; j++) {
                    if (j == 0) {
                        System.out.print("└");
                    }
                    if (j != array[0].length) {
                        System.out.print("────┴");
                    } else {
                        System.out.print("────┘");
                    }
                }
            }
        }
    }

    public static int[][] rellenabi(int filas, int columnas, int nummin, int nummax) {
        int array[][] = new int[filas][columnas];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = (int) (Math.random() * (nummax+1 - nummin) + nummin);
            }
        }
        return array;
    }

    public static void nummax(int array[][]) {
        int aux = Integer.MIN_VALUE;
        int columna = 0;
        int fila = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > aux) {
                    aux = array[i][j];
                    columna = j;
                    fila = i;
                }
            }
        }
        System.out.println("El numero maximo es "+aux+" y esta en la fila "+(fila+1)+" columna "+(columna+1));
    }
    public static void nummin(int array[][]) {
        int aux = Integer.MAX_VALUE;
        int columna = 0;
        int fila = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] < aux) {
                    aux = array[i][j];
                    columna = j;
                    fila = i;
                }
            }
        }
        System.out.println("El numero minimo es "+aux+" y esta en la fila "+(fila+1)+" columna "+(columna+1));
    }

}
