package first_phase.bubble_sorting;

public class BubbleSortingPractice_Nov2026 {

    public static void main(String args[]){
//        int arr[] = { 64, 34, 25, 12, 22, 11, 90 };
        int myList[] = { 83, 17, 42, 95, 6, 61, 28, 74, 39, 52, 11, 88, 33, 67, 24, 79, 45, 13, 56, 91, 38, 72, 5, 49, 84, 21, 63, 97, 30, 58, 14, 76, 47, 22, 69, 35, 81, 9, 54, 93, 26, 48, 71, 16, 60, 37, 85, 43, 8, 66};

        BubbleSortingPractice_Nov2026 theClass = new  BubbleSortingPractice_Nov2026();
        theClass.printList(myList);
        int sortedList[] = theClass.sortList(myList);
        theClass.printList(sortedList);
    }


    int[] sortList(int lista[]) {

        int counter = 0;
        int start = 0;
        int end = lista.length - 1;

        while (start < end) {
            if (lista[start] > lista[start + 1]) {
                int holder = lista[start + 1];
                lista[start + 1] = lista[start];
                lista[start] = holder;
                start = 0;

            } else  {

                start++;
            }
            counter++;
        }

        System.out.println(" \n the counter: " + counter + "  Array length: " + lista.length + " \n");

        return lista;
    }

    void printList (int lista[]) {

        for (int k=0; k < lista.length; k++) {
            System.out.print(" " + lista[k] + ", ");
        }
    }
}



