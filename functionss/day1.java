
/* 



public class day1 {
    public static void main ( String[]args){ //starting (execution of prograam start from here) of coding 
        System.out.println("hey");
        int a = 10;
        int b = 20;
        int c = a + b ;
        Add(); // calling of function 

        System.out.println(c);


        /* main method store in the stack memory  

    }


    
public static void Add(){
    int a = 11;
    int b = 12;
    int c = a + b;
    Sub();
    System.out.println(c);
}

public static void Sub(){
    int a = 11;
    int b = 12;
    int c = a - b;
    System.out.println(c);


}
*/

// pring accoding to which function comes fast and the line that give the output 
//becuse  in stack the follow first in last out 



/*----------------------  parameterized function  */


public class day1 {
    public static void main ( String[]args){ //starting (execution of prograam start from here) of coding 
        System.out.println("hey");
        int a = 10;
        int b = 20;
        int i = 11;
        int j = 12;
        //Add(a,b); // calling of function 
        Add(i ,j);
    }
public static void Add( int a, int b ){

    //upper hunm add( ) jo bhi pass kar  gay bo apne app a or b according to the value store kar lega 
    int c = a+b ;
    System.out.println( c);
}





