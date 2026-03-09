package com.file.crud;

import java.io.File;
import java.io.IOException;

public class DeleteFile {
	public DeleteFile() throws IOException{

		CreateFile fileCreated = new CreateFile();
		
		File file = new File(CreateFile.file.getPath());
		System.out.println(file.getPath());
		
		if(file.exists()==true) {

			if(RenameFile.isRenamed==true) {
				RenameFile.isRenamed=false;
				file.delete();
			}
			else {
				file.delete();
			}
			System.out.println("File is deleted...");

		}
		else
		{
			System.out.println("folder is empty");
		}
	}
}
