package com.file;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FileUtil {
	
	public static void main(String[] args) throws Exception {
		byte[] buffer = new byte[1024];
		
		Account acc = new Account("mohan", "tc palem", 10);		
		System.out.println(acc.toString());
		
		File file =  new File("C:\\File");
		String getAbsolutePath =  file.getAbsolutePath();
		
		String getCanonicalPath =  file.getCanonicalPath();
		
		String getPath =  file.getPath();
		
		String[] fileList =  file.list();
		
		
		for(String fileName: fileList) {
			System.out.println(fileName);
		}
		
		
		try(FileOutputStream os = new FileOutputStream("C:\\File\\account.txt");
				ObjectOutputStream oos = new ObjectOutputStream(os)) {
			
			oos.writeObject(acc);
			
		}
		
		try(FileInputStream os = new FileInputStream("C:\\File\\account.txt");
				ObjectInputStream oos = new ObjectInputStream(os)) {
			
			Object account = oos.readObject();
			Account aa = (Account) account;
			System.out.println(aa.toString());
			
		}
		
		
		
		System.out.println("successfullt stored...");
		
		/*try(FileInputStream io = new FileInputStream("C:\\File\\countrylist.txt")) {
			int i = 0;
			while( (i = io.read()) != -1) {
				char value = (char)i;
				System.out.print(value);
			}
			
		}*/
		
		/*try(BufferedInputStream bi = new BufferedInputStream(new FileInputStream("C:\\File\\countrylist.txt"))) {
			int bytesRead = bi.read(buffer, 0, buffer.length);
            if (bytesRead != -1) {
                System.out.println(new String(buffer, 0, bytesRead));
            }
			
		}*/
		
		try(BufferedReader br = new BufferedReader(new FileReader("C:\\File\\countrylist.txt"))) {
			String data = "";
			String fileValue = "";
			Map<String, Integer> list = new HashMap<>();
			
			/*while((data = br.readLine()) != null ) {
				
				fileValue = data;
				System.out.println(data);
			}
			
			@SuppressWarnings("null")
			String[] array = fileValue.split(" ");
			System.out.println(array);
			
			List<String> listvalues = Arrays.asList(array);
			listvalues.stream().forEach(a-> {
				if(null == list.get(a)) {
					list.put(a, 1);
				} else {
					Integer count = list.get(a);
					list.put(a, count + 1);					
				}
			});
			
			Scanner sc = new Scanner(br);
			while(sc.hasNext()) {
				data = sc.next();
				if(null == list.get(data)) {
					list.put(data, 1);
				} else {
					Integer count = list.get(data);
					list.put(data, count + 1);					
				}
			}
			
			
			
			System.out.println(list); */
			
		}
	}

}
