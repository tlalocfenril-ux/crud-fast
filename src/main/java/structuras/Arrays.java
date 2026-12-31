package structuras;

public class Arrays {
     public static void main(String[] args){
          int[] numbers = new int [3];
         System.out.println(numbers);
         String[] names = {"Brasil","Mexico","Alvaro"};

         System.out.println(numbers[0]);
         System.out.println(names[0]);

         System.out.println((new String[3])[0]);

         numbers[0] = 1;
         numbers[1] = 10;
         System.out.println(numbers[0]);
         System.out.println(numbers[1]);

         numbers[3] = 2;
     }
}
