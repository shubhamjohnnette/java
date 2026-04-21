package ArrayDemo;


public class ArrayDemo {
// Single Dimensional
    int[] arr; // or int[] arr; only declaration 

    int[] numbers = {10,12,12,14}; // init with values 

//  Multi-Dimensional (2D)

int[][] mulArray ;
int[][] mulInitArray = {{1,2},{2,4}};

// Jagged Array

int[][] jaggedArray = new int[3][];


public ArrayDemo(){
 arr = new int[5];
 mulArray = new int[4][4];
 jaggedArray[0] = new int[4];
 jaggedArray[1] = new int[2];
 jaggedArray[2] = new int[4];

}

    public static void main(String[] args) {
        ArrayDemo arr = new ArrayDemo();
      System.out.println(arr.numbers[2]);
      arr.numbers[1] =  22;
      System.out.println("_____________________________________");
      System.out.println("Array");
 
      for (int num  : arr.numbers) {
        System.out.println(num);
      }
 System.out.println("_____________________________________");
  System.out.println("MultiDiamentional Array");
      for (int[] mularray : arr.mulInitArray) {
        for (int num : mularray) {
            System.out.print(num+" ");
        }
        System.out.println();
      }

      System.out.println("_____________________________________");
      System.out.println("Jagged Array");

      for (int[] jagged : arr.jaggedArray) {
        for (int num : jagged) {
            System.out.print(num+" ");
            
        }
        System.out.println();
        
      }

  
    }
   

}
