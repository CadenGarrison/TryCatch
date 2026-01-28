import java.util.Scanner;

public class TryCatch2
	{
				static Scanner userInput = new Scanner(System.in);
				static String[] noMemory = new String[10];
				public static void main(String[] args)
					{
						try
							{
								//noMemory[943] = 27;
								System.out.println(noMemory[2]);
							}
						catch (IndexOutOfBoundsException exc)
							{
							System.out.println("That input is out of bounds.");
							}
						catch (NullPointerException exc)
							{
							System.out.println("That input does not reference a filled index.");
							}

					}

			}

