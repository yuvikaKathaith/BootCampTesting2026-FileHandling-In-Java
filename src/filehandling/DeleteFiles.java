
package filehandling;

import java.io.File;

public class DeleteFiles {

	public static void main(String[] args) {
		// TODO Auto-generated method
		File myObj = new File("C:\\Files_In_Java\\Vanshika.txt");
		
		if(myObj.delete()) {
			System.out.println("Deleted the file : " + myObj.getName());
		} else {
				System.out.println("File is already deleted.");
		}


	}

}