package eva3_1_ordenamientos;
public class EVA3_1_ORDENAMIENTOS {
   public static void main(String[] args) {
      int[] original, selection, insertion, bubble, quick, merge;
      long ini,fin, tiempo; 
      original = new int[10];
      //llenamos el arreglo
      //ARREGLO ORIGINAL
      llenar(original);
      System.out.println("ARREGLO ORIGINAL");
      imprimir(original);
      //SELECTION SORT
      System.out.println("SELECTION SORT");
      selection = copiar(original);//duplicado del arreglo
      ini = System.nanoTime();
      selectionSort(selection);
      fin = System.nanoTime();
      tiempo = fin - ini;
      imprimir(selection);
      System.out.println("Selection sort = " + tiempo);
      //INSERTION SORT
      System.out.println("INSERTION SORT");
      insertion = copiar(original);
      ini = System.nanoTime();
      insertionSort(insertion);
      fin = System.nanoTime();
      tiempo = fin - ini;
      imprimir(insertion);
      System.out.println("Insertion sort = " + tiempo);
      //Bubble sort
      System.out.println("BUBBLE SORT");
      bubble = copiar(original);
      ini = System.nanoTime();
      bubbleSort(bubble);
      fin = System.nanoTime();
      tiempo = fin - ini;
      imprimir(bubble);
      System.out.println("Bubble sort = " + tiempo);
      //Quick sort
      System.out.println("QUICK SORT");
      quick = copiar(original);
      ini = System.nanoTime();
      quickSort(quick);
      fin = System.nanoTime();
      tiempo = fin - ini;
      imprimir(quick);
      System.out.println("Quick sort = " + tiempo);
      //Merge sort
      System.out.println("MERGE SORT");
      merge = copiar(original);
      ini = System.nanoTime();
      mergeSort(merge);
      fin = System.nanoTime();
      tiempo = fin - ini;
      imprimir(merge);
      System.out.println("Merge sort = " + tiempo);

      
      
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
   public static int[] copiar(int[] arreglo){
      int resu[] = new int[arreglo.length];
      for (int i = 0; i < arreglo.length; i++) {
         resu[i] = arreglo[i];
         
      }
      return resu;
      
   }
   //METODOS DE ORDENAMIENTO
   //SELECTION SORT
   //O(N2)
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
    public static void insertionSort(int[] arreglo){
    for (int i = 1; i < arreglo.length; i++) {
        int temp = arreglo[i];
        int j = i - 1;

        while (j >= 0 && arreglo[j] > temp) {
            arreglo[j + 1] = arreglo[j];
            j--;
        }

        arreglo[j + 1] = temp;
    }   
    }
    //bubble sort
    //O(N2)
    //TIENE LOS PEORES ATRIBUTOS DE LOS ALGORITMOS ANTERIORES
    //COMPARA MUCHO
    //INTERCAMBIA MUCHO
    //MAS SENCILLO
    public static void bubbleSort(int[] arreglo){
       for (int i = 0; i < arreglo.length; i++) {
          for (int j = 0; j < arreglo.length - 1; j++) {
             if (arreglo[j] > arreglo[j + 1]) {//O(n2) Comparaciones
                int temp = arreglo[j];         //O(n2) Intercambios
                arreglo[j] = arreglo[j + 1];
                arreglo[j + 1]= temp;   
         }
        } 
       }
      }
    
    //QUICK SORT
public static void quickSort(int[] arreglo){
    quickSortRec(arreglo, 0, arreglo.length - 1);
}

private static void quickSortRec(int[] arreglo, int ini, int fin){
    //condicion para evitar recursividad
    if (ini >= fin) {
        return;
    }
    //seleccionar pivote, nosotros el primer elemento
    int pivote = arreglo[ini];
    int izq = ini + 1;
    int der = fin;
    //un ciclo que se repite mientras los indices no se crucen
    while (izq <= der) {
        //un ciclo que busque los mas grandes que el pivote
        while (izq <= der && arreglo[izq] <= pivote) {
            izq++;
        }
        //busca los mas pequenos
        while (izq <= der && arreglo[der] > pivote) {
            der--;
        }
        //si no se han cruzado, pero se detuvieron
        if (izq < der) {
            //INTERCAMBIAR
            int temp = arreglo[izq];
            arreglo[izq] = arreglo[der];
            arreglo[der] = temp;
        }
    }

    //SI SE CRUZAN
    //intercambiar
    int temp = arreglo[ini];
    arreglo[ini] = arreglo[der];
    arreglo[der] = temp;
    //llamadas recursivas a cada lado del pivote
    quickSortRec(arreglo, ini, der - 1);
    quickSortRec(arreglo, der + 1, fin);
}
//MERGE SORT
public static void mergeSort(int[] arreglo){
    mergeSortRec(arreglo, 0, arreglo.length - 1);
}
private static void mergeSortRec(int[] arreglo, int ini, int fin){
    //condicion para evitar recursividad
    if (ini >= fin) {
        return;
    }
    //dividir el arreglo en dos partes
    int mitad = (ini + fin) / 2;
    //llamadas recursivas para dividir
    mergeSortRec(arreglo, ini, mitad);
    mergeSortRec(arreglo, mitad + 1, fin);
    //unir las dos partes ordenadas
    merge(arreglo, ini, mitad, fin);
}

private static void merge(int[] arreglo, int ini, int mitad, int fin){
    int n1 = mitad - ini + 1;
    int n2 = fin - mitad;

    int[] izquierda = new int[n1];
    int[] derecha = new int[n2];

    //copiar elementos en los arreglos temporales
    for (int i = 0; i < n1; i++) {
        izquierda[i] = arreglo[ini + i];
    }
    for (int j = 0; j < n2; j++) {
        derecha[j] = arreglo[mitad + 1 + j];
    }
    //recorrer los arreglos
    int i = 0;
    int j = 0;
    int k = ini;
    //comparar y unir los elementos
    while (i < n1 && j < n2) {
        if (izquierda[i] <= derecha[j]) {
            arreglo[k] = izquierda[i];
            i++;
        } else {
            arreglo[k] = derecha[j];
            j++;
        }
        k++;
    }
    //copiar elementos restantes de izquierda
    while (i < n1) {
        arreglo[k] = izquierda[i];
        i++;
        k++;
    }
    //copiar elementos restantes de derecha
    while (j < n2) {
        arreglo[k] = derecha[j];
        j++;
        k++;
    }
}
}