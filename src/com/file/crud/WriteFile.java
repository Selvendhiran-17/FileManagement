package com.file.crud;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteFile {
	
	static File file;
	
	public void fileWriter()    {
		 
		Scanner sc = new Scanner(System.in);
		String path = null;
		
		try{
			
		if(RenameFile.isRenamed==false) {
		    path = CreateFile.file.getPath();
		}
		else {
			path = RenameFile.renamedFile.getPath();
		}
		
		file = new File(path);
		
	    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file,true));
	  
	    System.out.println("Start writing...");
	    String sentence = sc.nextLine();
	    
	    bufferedWriter.write(sentence);
	    bufferedWriter.flush();
	    bufferedWriter.close();
	    
	    System.out.println(sentence);
	    
		}
		catch(NullPointerException e) {
			System.out.println("Create folder or file first..!");
		}
		catch(IOException e) {
			System.out.println("Create folder or file first..!");
		}
	}
}
