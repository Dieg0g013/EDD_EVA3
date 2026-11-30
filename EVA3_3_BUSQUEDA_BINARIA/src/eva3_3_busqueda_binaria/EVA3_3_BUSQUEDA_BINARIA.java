
package eva3_3_busqueda_binaria;

import java.util.Scanner;

public class EVA3_3_BUSQUEDA_BINARIA {
   public static void main(String[] args) {
      int original[];
      original = new int[10];
      //llenamos el arreglo
      //ARREGLO ORIGINAL
      llenar(original);
      System.out.println("ARREGLO ORIGINAL");
      imprimir(original);
      //ORDENAR
      selectionSort(original);
      System.out.println("ARREGLO ORDENANDO");
      imprimir(original);
      //VALOR A BUSCAR
      Scanner captu = new Scanner(System.in);
      System.out.println("Valor a buscar: ");
      int valor = captu.nextInt();
      System.out.println("Valor en posicion: " + busquedaBinaria(original, valor));
   }
   public static void llenar(int[] arreglo){
      for (int i = 0; i < arreglo.length; i++) {
         arreglo[i] = (int)(Math.random() * 100);
      }
   }
   public static void imprimir(int[] arreglo){
      for (int i = 0; i < arreglo.length; i++) {
         System.out.print("[" + arreglo[i] + "]");
      }
      System.out.println("");
   }
   public static void selectionSort (int[] arreglo){
      for (int i = 0; i < arreglo.length; i++) {//controla las pasadas
         int min = i; //cuando empiezeo, el mas pequeno es el primer elemento (minimo)
         for (int j = i + 1; j < arreglo.length; j++) { //busca el valor mas pequeno
            if(arreglo[min] > arreglo[j])//nuevo minimo porque se cumple
               min = j;
            //termino de buscar / pasar
         }
         //Intercambio / swap
         int temp /*temporal*/ = arreglo[min];
         arreglo[min] = arreglo[i];
         arreglo[i] = temp;  
      }
   }
   public static int busquedaBinaria(int[] arreglo, int valor){
      return busquedaBinariaRecu(arreglo, valor, 0, arreglo.length - 1);
   }
   private static int busquedaBinariaRecu(int[] arreglo, int valor, int ini, int fin){
    int mitad = ini + ((fin - ini) / 2);

    int posicion = -1;

    if(ini <= fin){
        if(valor > arreglo[mitad])
            posicion = busquedaBinariaRecu(arreglo, valor, mitad + 1, fin);

        else if (valor < arreglo[mitad])
            posicion = busquedaBinariaRecu(arreglo, valor, ini, mitad - 1);

        else
            posicion = mitad;
    }

    return posicion;
}
   
}
