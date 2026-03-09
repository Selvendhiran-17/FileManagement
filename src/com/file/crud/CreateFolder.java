package com.file.crud;

import java.io.File;

public class CreateFolder {

	static File folder; 

	public void folderCreated() {
	
		folder = new File("C:\\TASKS\\FileManagement\\Folder");

		if(folder.exists()==false) {
			folder.mkdirs();
			System.out.println("Folder Created....");
		}

	}
}

