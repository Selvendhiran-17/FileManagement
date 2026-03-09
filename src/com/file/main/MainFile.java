package com.file.main;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.file.crud.CreateFile;
import com.file.crud.CreateFolder;
import com.file.crud.DeleteFile;
import com.file.crud.ReadFile;
import com.file.crud.RenameFile;
import com.file.crud.ViewFile;
import com.file.crud.WriteFile;

public class MainFile {

	public static void main(String[] args) throws IOException {

		Scanner scanner = new Scanner(System.in);


		while(true) {
			
			System.out.println("""
					Select your option :

					0--->Create folder
					1--->Create file
					2--->Write 
					3--->Read
					4--->Rename
					5--->View File
					6--->Delete File
					7--->Exit
							""");
			
			byte choice = 0;
			
			try {
				choice = scanner.nextByte();
			}
			catch(InputMismatchException e) {
				System.out.println("Input is mismatch ");
			}
			
			if(choice == 0) {
				CreateFolder folder = new CreateFolder();
				folder.folderCreated();
				System.out.println();
			}
			else if(choice == 1) {
				CreateFile create = new CreateFile();
				create.fileCreated();
				System.out.println();
			}
			else if(choice == 2) {
				WriteFile write = new WriteFile();
				write.fileWriter();
				System.out.println();
			}
			else if(choice == 3) {
				ReadFile read = new ReadFile();
				read.fileRead();
				System.out.println();
			}
			else if(choice == 4) {
				RenameFile rename = new RenameFile();
				rename.fileRename();
				System.out.println();
			}
			else if(choice == 5) {
				ViewFile view = new ViewFile();
				System.out.println();
			}
			else if(choice == 6) {
				DeleteFile  delete = new DeleteFile();
			}
			else {
				System.out.println("Exit");
				scanner.close();
				break;
			}
			
		}
	}
}
