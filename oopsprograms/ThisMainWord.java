public class ThisMainWord
 {
  int modelYear;
  String modelName;
  String mode1Type;
  public Main(String modelName,String mode1Type)
 { 
    this(2020, modelName, mode1Type);
  }
  public Main(int modelYear, String modelName, String mode1Type)
 {
    this.modelYear = modelYear;
    this.modelName = modelName;
    this.mode1Type = mode1Type;
  }
  public void printInfo()
 {
    System.out.println(modelYear + " " + modelName + " " +mode1Type);
  }

  public static void main(String[] args)
 {
    Main car1 = new Main("Corvette", "diesel");
    Main car2 = new Main(1969, "Mustang", "patrol");
    car1.printInfo();
car1.printInfo();
  }
}
