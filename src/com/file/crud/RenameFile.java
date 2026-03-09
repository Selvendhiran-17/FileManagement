package com.file.crud;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class RenameFile {

	static boolean isRenamed;
	static File renamedFile;

	public void fileRename() throws FileNotFoundException {

		try {

			Scanner scanner = new Scanner(System.in);

			File renameFile = new File(CreateFile.file.getPath());
			System.out.println("Enter your set name");
			String rename = scanner.next();

			renamedFile = new File("C:\\TASKS\\FileManagement\\Folder\\"+rename+".txt");

			System.out.println(renameFile.getPath());
			System.out.println(renamedFile.getPath());

			if(renameFile.exists()==true) {
				isRenamed = true;
				System.out.println("File renamed "+renameFile.renameTo(renamedFile));
			}
			scanner.close();
		}
		catch(NullPointerException e){
			System.out.println("Create folder and file fist..!");
		}

	}

}
