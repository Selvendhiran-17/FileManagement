package com.file.crud;

import java.io.File;

public class ViewFile {
	
	public ViewFile(){
		
		try {
			
		File file = new File("C:\\TASKS\\FileManagement\\Folder");
		System.out.println("File name list :");
		
		for(File list:file.listFiles()) {
			System.out.println(list.getName());
		}
		
		}
	    catch(NullPointerException e) {
	    	System.out.println("Create folder and file fist..!");
	    }
		
	}

}
