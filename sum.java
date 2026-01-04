public class sum {

    public int add(int n)
    {
        if(n==1)
        {
            return 1;
        }
        else{
            return n + add(n-1);
        }
    }

    public static void main(String[] args) {
        sum s=new sum();
        int result=s.add(5);
        System.out.println("Sum: "+result);
        
    }
    
}
