package Array;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Arrayss arr = new Arrayss();
        int [] a2 ={1,2,3,20,6,12,17,4,5};
         Arrays.sort(a2);
         arr.travesal(a2);

        //  int [] a = new int [5];
        int  result = arr.binarysearch(a2,12,0, a2.length-1);
        if(result!=-1)
            System.out.println("value found at index:"+result);
        else
            System.out.println("found not found");

         //arr.update(a2,4,9);
        //arr.delet(a2,4);
      //  arr.linearSearch(a);

        //arr.traversal(a2);
   // arr.reverse_traversal(a2);
  //arr.travesal (a2);
   // int []a2=new int[4];

//        for(int e:a)
//            System.out.println(e);

     //   System.out.println(Arrays.toString(a2));
    }
}
