public class vocales {
    public static void main(String[] args) {
        System.out.println("\n### 7. Contador de Vocales con Arreglo ###");
        
        
        char[] arregloCaracteres = {'p', 'r', 'o', 'g', 'r', 'a', 'm', 'a', 'r', 'i'};
        int conteoVocales = 0;
        
        
        System.out.print("Arreglo a revisar: [");
        for (int i = 0; i < arregloCaracteres.length; i++) {
            System.out.print("'" + arregloCaracteres[i] + "'" + (i < arregloCaracteres.length - 1 ? ", " : ""));
        }
        System.out.println("]");

    
        for (char caracter : arregloCaracteres) {
    
            switch (caracter) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    conteoVocales++;
                    break;
                default:
                    
            }
        }

        
        System.out.printf("\nConteo total de vocales encontradas: %d\n", conteoVocales);
    }
}
