class InheriteP
{
int x;
int y;
int z;
 void write()
{
System.out.println(x);
}
}
class C2 extends InheriteP
{
 void show(int a,int b,int k)
{
x=a;
y=b;
z=k;
System.out.println(z);
System.out.println(y);
}
}
class D2 extends InheriteP
{
void disp(int a, int b, int k)
{
x=a;
y=b;
z=k;
System.out.println(z);
System.out.println(y);
}
}
class Test
{
public static void main(String[] args)
{
C2 obj=new C2();
obj.show(20,19,10);
obj.write();
D2 avi=new D2();
avi.disp(21,32,12);
avi.write();

}
}
