package filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileWriter myWriter = new FileWriter("C:\\Files_In_Java\\Vanshika1.txt");
			myWriter.write("Welcome to Coforge...! Parties or not happy..! Why?...\n Problem I don't know ....It will resolve sooner  ");
			myWriter.close();
			System.out.println("Successfully wrote to file.");
		}

	catch (IOException e)
	{
			System.out.println("An Error occured.");
              e.printStackTrace();

             }
     }
}
