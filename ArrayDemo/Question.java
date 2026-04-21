package ArrayDemo;

public class Question {

       //1. Find the largest and smallest element
    public int getLargest(int[] arr){
        int largestNum = arr[0];
        for (int largest : arr) {
            if (largest>largestNum) largestNum = largest;   
        }
        return largestNum;
    }

    public int getSmallest(int[] arr){
         int smallestNumb = arr[0];
        for (int smallest : arr) {
         if (smallestNumb > smallest) smallestNumb= smallest;   
        }
        
        return smallestNumb;
    }

     //2. Reverse an array
    public int[] reverseArray(int[] arr){
        int[] newArray = new int[arr.length];
        int j = 0 ;
       for (int i = arr.length-1; i > 0  ; i--) {
        newArray[j]= arr[i];
        j++;
        
       }
        return newArray;
    }

   public void betterReverseArray(int[] arr) {
    int start = 0;
    int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

 
    //3. Check if array is sorted

    public boolean isSorted(int[] arr){
            boolean asc = true;
            boolean desc = true;
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i]>arr[i+1]) asc = false;
            if (arr[i]< arr[i+1]) desc = false;
         
        }
        return asc || desc;
    }

    // 4. Remove duplicates from array

    public void removeDuplicat(int[] arr){
        int j = 0 ;
        for (int i = 1; i < arr.length; i++) {
        if (arr[i] != arr[j]) {
            j++;
            arr[j] = arr[i];
        }
            // new length j+1
        }

    }

// 5. Find second largest element


public int secondLargest(int arr[]){

    int n1 = Integer.MIN_VALUE;
    int n2 = Integer.MIN_VALUE;
    for(int i = 0; i <arr.length; i ++){
        if (arr[i]>n1) {
            n2= n1;
            n1 = arr[i];
            
        } else if (arr[i]> n2 && arr[i] != n1) {
            n2 = arr[i];
        }
    }
    return n2;

}

}
