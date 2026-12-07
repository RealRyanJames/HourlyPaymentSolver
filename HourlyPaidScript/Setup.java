import java.util.Scanner;

public class Setup {

 float parsedFunc() {
  float e = 0;
  return e;
 }

 record Neg(float x, float y) {}

 void printValue(String value) {
  System.out.println(value);
 }

 public void Setups() {
  try {
   float inputPaid1 = parsedFunc();
   float inputPaid2 = parsedFunc();

   FunctionsLabeled label = new FunctionsLabeled();
   Scanner scan = new Scanner(System.in);
   IO.println(label.Upper("Enter Calculation 1: "));
   inputPaid1 = scan.nextFloat();

   IO.println(inputPaid1);

   IO.println(label.Upper("Enter Calculation 2: "));
   inputPaid2 = scan.nextFloat();
   IO.println(inputPaid2);
   Neg neg = new Neg(inputPaid1, inputPaid2);

   if (neg.x() < 1 && neg.y() < 1) {
    printValue("You Cannot Enter Negitive Values");
   }

   StringBuilder buildStrings = new StringBuilder()
    .append("Your Hourly Payment is: ")
    .append(label.calculations(inputPaid1, inputPaid2));

   System.out.println(buildStrings);

   scan.close();
  } catch (Exception ce) {
   System.out.println(ce.getMessage());
  }
 }
}
