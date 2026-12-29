package Array;

import java.util.Scanner;

public class Arrayss {
    Scanner scanner=new Scanner (System.in);

    public void travesal (int [] a){
        for (int i=0;i<a.length; i++)
            System.out.println("Index["+i+"]="+a[i]);
    }
    public void reverse_traversal(int []a){
        for(int i=a.length-1; i>=0;i--)
            System.out.println("Index["+i+"]="+a[i]);
    }

public void  travesal2 (int [] a){
    for(int e:a)
        System.out.println(e);
}
public void input (int [] a){
    System.out.println("enter"+a.length+"element");
    for (int i=0 ; i<a.length ; i++){
        a[i]= scanner.nextInt();

    }
}
public void update (int [] a,int index ,int nvalue){
       if (index<0 || index > a.length)
           System.out.println("Index not found");
       else {
           a[index]=nvalue;

       }

}
    public void delet (int [] a,int index ){
        if (index<0 || index > a.length)
            System.out.println("Index not found");
        else {
            a[index]=0;}

}
  public int linearSearch (int []a2 , int svalue) {
      for (int i = 0; i < a2.length; i++) {
          if (svalue == a2 [i])
              return i;

      }
      return -1;
  }
  public int binarysearch (int [] a2, int svalue , int findex , int lindex){
        while (findex<=lindex){
            int mid = (findex+lindex)/ 2;
            if (svalue==a2[mid])
                return mid;
            if (svalue> a2[mid])
                findex=mid+1;
            if (svalue < a2[mid])
                lindex=mid-1;

        }
      return -1;
  }
    public int binarysearch (int [] a2, int svalue ){
        int findex=0 ,lindex= a2.length-1;
        while (findex<=lindex){
            int mid = (findex+lindex)/ 2;
            if (svalue> a2[mid])
                findex=mid+1;
            if (svalue < a2[mid])
                lindex=mid-1;

        }
        return -1;
    }
}
