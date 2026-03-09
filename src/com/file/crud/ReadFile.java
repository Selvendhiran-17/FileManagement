package com.file.crud;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {

    File file;
	String path;

	public void fileRead() {

		try {

			if(RenameFile.isRenamed==false) 
				path = CreateFile.file.getPath();
			else 
				path = RenameFile.renamedFile.getPath();

			file = new File(path);
			BufferedReader buffered = new BufferedReader(new FileReader(file));

			System.out.println("File Reading...");
			String line = buffered.readLine();
			
			while(line!=null) {
				System.out.println(line);
				line = buffered.readLine();
			}
			
			buffered.close();

		}
		catch(NullPointerException e) {
			System.out.println("Create folder and file fist..!");
		}
		catch(FileNotFoundException e) {
			System.out.println("File not found...!");
		}
		catch(IOException e) {
			System.out.println("File not found...!");
		}
	}
}
