package com.file.crud;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class CreateFile {

	static File file;
	
	
	public CreateFile(){

		if(RenameFile.isRenamed==false) 
			file = new File("C:\\TASKS\\FileManagement\\Folder\\file.txt");
		else 
			 file = new File(RenameFile.renamedFile.getPath());

	}

	public void fileCreated(){

		try {
			

			if(file.exists()==false) {
				file.createNewFile();
				System.out.println("File Created...");
			}

		}
		catch(FileNotFoundException e) {
			System.out.println("Create Folder First...!");
		}
		catch(IOException e) {
			System.out.println("Create Folder First...!");
		}
	}

}
