interface calculator2
{
    int add(int a,int b);
}


public class Program2
{
        public static void main(String[] args)
        {
            calculator2 addition= (a,b) -> a+b;
            int result=addition.add(10,20);
            calculator2 substraction=(a,b) -> a-b;
            int result1=substraction.add(30,20);
            calculator2 multiplication=(a,b) -> a*b;
            int result2=multiplication.add(12,13);
            System.out.println(result);
            System.out.println(result1);
            System.out.println(result2);
        }
    }
