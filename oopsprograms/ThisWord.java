public class ThisWord
 {
  int modelYear;
  String modelName;
  String mode1Type;
  String mode1colour;
  public ThisWord(String modelName,String mode1Type,String mode1colour)
 { 
    this(2010, modelName, mode1Type, mode1colour);
  }
  public ThisWord(int modelYear, String modelName, String mode1Type, String mode1colour)
 {
    this.modelYear = modelYear;
    this.modelName = modelName;
    this.mode1Type = mode1Type;
    this.mode1colour= mode1colour;
  }
  public void printInfo()
 {
    System.out.println(modelYear + " " + modelName + " " +mode1Type + " " +mode1colour);
  }

  public static void main(String[] args)
 {
    ThisWord car1 = new ThisWord("Corvette", "diesel", "black");
    ThisWord car2 = new ThisWord(1969, "Mustang", "patrol","red");
    car1.printInfo();
car2.printInfo();
  }
}
