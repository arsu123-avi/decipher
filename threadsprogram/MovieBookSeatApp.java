class BookTheaterSeat
{
int total_seats=10;
 void bookSeats(int seats)
{
System.out.println("hy: " +Thread.currentThread().getName());
System.out.println("hy: " +Thread.currentThread().getName());
System.out.println("hy: " +Thread.currentThread().getName());
System.out.println("hy: " +Thread.currentThread().getName());
System.out.println("hy: " +Thread.currentThread().getName());

synchronized(this)
{
if(total_seats>=seats)
{
System.out.println(seats+"seat successfully booked");
total_seats=total_seats-seats;
System.out.println("seat left:" +total_seats);
}
else
{
System.out.println(seats+"seats are booked yet");
System.out.println("seat left:" +total_seats);
}
}
System.out.println("hy:" +Thread.currentThread().getName());
System.out.println("hy:" +Thread.currentThread().getName());
System.out.println("hy:" +Thread.currentThread().getName());
System.out.println("hy:" +Thread.currentThread().getName());
} 
}
class MovieBookSeatApp extends Thread
{
static BookTheaterSeat b;
int seats;
public void run()
{
b.bookSeats(seats);
}
public static void main(String[] args)
{
b=new BookTheaterSeat();
MovieBookSeatApp th1=new MovieBookSeatApp();
th1.seats=7;
th1.start();
MovieBookSeatApp th2=new MovieBookSeatApp();
th2.seats=6;
th2.start(); 
}
}


