public class AlgoritmosArray{
    private int[] nums;
    private int posicion;
    
    //constructor
    public AlgoritmosArray(int tamano){
        nums = new int[tamano];
        posicion = 0;
    }

    //-------------------Metodos-------------------
    //Metodo para agregar al array
    public void agregar(int valor){
        if(posicion < nums.length){
            nums[posicion] = valor;
            posicion++;
        } else {
            System.out.println("Array lleno, no se pueden agregar mas valores.");
        }
    }
    //Metodo para mostrar el array
    public void mostrar(){
        for(int i = 0; i<posicion; i++){
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }

    //metodo para get array
    public int[] getArray(){
        int[] arrReal = new int[posicion];
        for(int i = 0; i<posicion; i++){
            arrReal[i] = nums[i];
        }
        return arrReal;
    }

    //-------------------Metodos para organizar el array-------------------
    //BUSQUEDA SECUENCIAL (O LINEAL)
    public int busquedaSecuencial(int key){
        for(int i = 0; i < posicion; i ++){
            if(nums[i] == key)return i;
        }
        return -1;
    }

    //BUSQUEDA BINARIA
    public int busquedaBinaria(int key){
        int[] arr = getArray();
        int low = 0, high = arr.length -1;

        while(low<=high){
            int mid = (low + high)/2;

            if(arr[mid] == key){
                return mid;
            } else if(arr[mid]<key){
                low = mid + 1;
            }else{
                high = mid-1;
            }

        }
        return -1;
    }

    //-----METODOS DE ORDENAMIENTO-----
    //BURBUJA
    public void bubbleSort(){
        int[] arr = getArray();
        int n = arr.length;

        for(int i = 0; i<n-1; i++){
            for(int j = 0; j<n-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        copiarOrdenado(arr);
    }

    //INSERTION SORT
    public void insertionSort(){
        int[] arr = getArray();

        for(int i = 1; i<arr.length; i++){
            int key = arr[i];
            int j = i-1;
            
            while(j >= 0 && arr[j] > key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
        copiarOrdenado(arr);
    }

    //SELECTION SORT
    public void selectionSort(){
        int[] arr = getArray();

        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) min = j;
            }

            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }

        copiarOrdenado(arr);
    }

    //Metodo para copiar valores ordenados
    private void copiarOrdenado(int[] arr){
       for (int i = 0; i < posicion; i++) {
            nums[i] = arr[i];
        } 
    }

}
