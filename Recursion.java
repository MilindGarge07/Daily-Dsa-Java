public class Recursion{

    public int pro(int n)
    {
        if(n==1)
        {
            System.out.print("1");
            return 0;
        }
        else{
            System.out.print(n+"  ");
            return pro(n-1);
        }
    }


    public void inco(int n)
    {
        if(n==10)
        {
            System.out.print("10");
        }
        else{
            System.out.print(n+"  ");
            inco(n+1);  
        }
    }

    public static void main(String args[])
    {
        Recursion r=new Recursion();
        r.pro(10);
        // System.out.println("\nResult: "+res);
        System.out.println();
        r.inco(1);

    }
    
}