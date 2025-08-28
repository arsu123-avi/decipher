public class TestThrows 
{   
    public int divide(int a, int b) throws ArithmeticException
 {  
        int div = a / b;  
        return div;  
    }  
    
    public static void main(String[] args)
 {  
        TestThrows obj = new TestThrows();  
        try
        {  
            obj.divide(45, 0);
            System.out.println("number is divided by zero");  
        }  
        catch (ArithmeticException e)
       {  
            System.out.println("Number cannot be divided by 0");  
        }  
          
        System.out.println("Rest of the code..");  
    }  
}  