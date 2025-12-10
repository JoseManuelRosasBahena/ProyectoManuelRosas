public class arreglo {
    public static void main(String[] args) {
        System.out.println("\n### 6. Inversor de Arreglo Numérico ###");
        
        
        int[] arregloNumeros = {10, 25, 40, 55, 70};
        int tamanoArreglo = arregloNumeros.length;

        // Mostrar arreglo original
        System.out.print("Arreglo original: [");
        for (int i = 0; i < tamanoArreglo; i++) {
            System.out.print(arregloNumeros[i] + (i < tamanoArreglo - 1 ? ", " : ""));
        }
        System.out.println("]");
        
        System.out.println("Elementos del arreglo en orden inverso:");

        // Ciclo for para recorrer e imprimir en orden inverso
        for (int i = tamanoArreglo - 1; i >= 0; i--) {
            System.out.printf("Índice %d: %d\n", i, arregloNumeros[i]);
        }
    }
}
