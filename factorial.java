public class factorial{

    public int faceoff(int n)
    {
        if(n==0 || n==1)
        {
            return 1;
        }
        else{
            return n*faceoff(n-1);
        }
        
    }

    public static void main(String[] args) {

        factorial f=new factorial();
        int result=f.faceoff(5);
        System.out.println("Factorial: "+result);
        
    }
    
}