class AutomationPromotion
{
void show(int a)
{
System.out.println(1);
}
void show(String a)
{
System.out.println(2);
}
public static void main(String[] args)
{
AutomationPromotion obj= new AutomationPromotion();
obj.show('a');
}
}