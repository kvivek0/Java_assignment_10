/* Q.1 Write a Java program to add two numbers.
         Numbers are provided through command
 */
class add{
    int a1,b1,c;
    void addTwoNumber(int a,int b) {
        a1= a;
        b1= b;
        c= a+b;
        System.out.println("sum is "+c);
    }
}
public class Main {
    public static void main(String []args){
        int a,i,sum=0;
    //  for Question 01;
    //    a=Integer.parseInt(args[0]);
    //    b=Integer.parseInt(args[1]);
       add a1;
        a1= new add();
//    a1.addTwoNumber(a, b);

/* Q.02 Write a Java program to add N numbers. Numbers
          are provided through command line
 */

// Question number 2 solution
    for(i=0;i<args.length;i++){
    //    a=Integer.parseInt(args[i]);
    //    sum= a+sum;
    }
//        System.out.println("sum of "+i+" number is "+sum);  // print soln;

/* q.03 Write a Java program to print all the strings
             supplied through command line.
 */

// Question number 3 solution

        for(i=0;i<args.length;i++){
            System.out.println("string is "+args[i]);
        }

    }

}
