package Skillbuilder;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class MyFilepart2 {	
	
	public static void main(String[] args)
	{
								
		File textFile;
		Scanner input = new Scanner(System.in);
		String response;
		
		textFile = new File("C:\\Users\\38007008\\git\\CS30P2\\Chapter11\\src\\Skillbuilder\\zzz.txt");
		
		if(textFile.exists())
		{
			System.out.println("zzz.txt already exists");
		}
		else
		{
			try
			{
				textFile.createNewFile();
			}
			catch(IOException e)
			{
				System.out.println("File could not be created");
				System.err.println("IOException: "+ e.getMessage());
			}
		}
	
		System.out.println("Do you want to keep or (D)elete the (F)ile?:");
		response = input.nextLine();
		
		if(response.equalsIgnoreCase("D"))
		{
			if(textFile.delete())
			{
				System.out.println("File Deleted.");
			}
			else
			{
				System.out.println("File could not be deleted.");
			}
		}
		else
		{
			System.out.println("File is kept.");
		}				
	
				
	}
}