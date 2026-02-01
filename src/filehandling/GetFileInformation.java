package filehandling;
import java.io.File;

public class GetFileInformation {

	public static void main(String[] args) {
		File myObj = new File("C:\\Files_In_Java\\Vanshika1.txt");
if(myObj.exists()) {
	System.out.println("File Name : " + myObj.getName());
	System.out.println("Absolute Path : " + myObj.getAbsolutePath());
	System.out.println("Writable : " + myObj.canWrite());
	System.out.println("Readable : " + myObj.canRead());
	System.out.println("File size in bytes : " + myObj.length());
}
else {
	System.out.println("The file does not exist.");
}
	}

}