import java.util.Scanner;

float parsedFunc() {
 float e = 0;
 return e;
}

void main() {
 try {
  float inputPaid1 = parsedFunc();
  float inputPaid2 = parsedFunc();

  Scanner scan = new Scanner(System.in);

  IO.println(Upper("Enter Calculation 1: "));
  inputPaid1 = scan.nextFloat();
  IO.println(inputPaid1);

  IO.println(Upper("Enter Calculation 2: "));
  inputPaid2 = scan.nextFloat();
  IO.println(inputPaid2);

  StringBuilder buildStrings = new StringBuilder()
   .append("Your Hourly Payment is: ")
   .append(calculations(inputPaid1, inputPaid2));

  System.out.println(buildStrings);

  scan.close();
 } catch (Exception ce) {
  System.out.println(ce.getMessage());
 }
}

String Upper(String uppMessage) {
 return uppMessage.toUpperCase();
}

float calculations(float a, float c) {
 return a * c;
}
