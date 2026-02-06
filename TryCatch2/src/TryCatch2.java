import java.util.Scanner;
// Several lines added from home 2/1

public class TryCatch2
	{
		static Scanner userInput = new Scanner(System.in);
		static double[] noMemory = new double[10];
		static String wrong = "wrong";
		static double exampleDouble = 2.0;
		// The "Number" object has not been created, but it is used to show a ClassCastException
		// A ClassCast exception occurs when the code attempts to cast an object to a class or type of which that object is not an instance
		static Number value = Integer.valueOf(300);
		public static void main(String[] args)
			{
				try
					{
						// noMemory[943] = 27;
						// noMemory[0] = (27/0);
						// int alsoWrong = Integer.parseInt(wrong);
						// Double d = (Double) value; // This will cause a ClassCastException because the "Integer" object is not a "double" instance variable of the "Double" class
						Double a = (Double) exampleDouble; // This works because "exampleDouble" is an instance variable of the "Double" class
						System.out.println(exampleDouble);
						System.out.println(noMemory[2]);
					}
				catch (ArrayIndexOutOfBoundsException exc)
					{
					System.out.println("That input is out of bounds.");
					}
				catch (ArithmeticException exc)
					{
					System.out.println("That is an illegal mathematical operation.");
					}
				catch (NumberFormatException exc)
					{
					System.out.println("That String value cannot be parsed into an integer.");
					}
				catch (ClassCastException exc)
					{
					System.out.println("You have attempted to cast an object to a class or type of which it is not an instance variable.");
					}

			}

	}