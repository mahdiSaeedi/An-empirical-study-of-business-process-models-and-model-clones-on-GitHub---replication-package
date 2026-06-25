package github_processor;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

import org.apache.commons.io.FileUtils;

public class downloadFromGithub {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
//			String l1 ="https://github.com/zeebe-io/zeebe-modeler/blob/6ebc3e3ffb545727795f9fe2f9cdda235c368d94/client/src/app/tabs/bpmn/custom/properties-provider/__tests__/TimerDuration.bpmn";
//			String l2="https://github.com/wederbn/qrm-test/blob/de2106a6434c3cd7787b5430f5f3e890bcb263fe/readout-error/detector.bpmn";
			
		File targetFolder = new File("downloadedFiles/");
		if (!targetFolder.exists())
			targetFolder.mkdirs();
		
		//first clean the directory
		FileUtils.cleanDirectory(targetFolder); 
		
		int counter = 1;
		try{
			
			BufferedReader br = new BufferedReader(new FileReader("URLs.txt"));
		    String line;
		    while ((line = br.readLine()) != null) {		    	
		       // process the line.
		    	//line = line.replace("blob", "raw");
		    	
		    	//line = "https://raw.githubusercontent.com/AREMProyectos/RespositorioProyecto1/master/Entregable%201/XMLParser/TestM.bpmn";
		    	
		    	try {
					URL dl = new URL(line);		
					
					//check if url is valid
				    HttpURLConnection connection = null;       
			        //URL myurl = new URL("http://www.myURL.com");        
			        connection = (HttpURLConnection) dl.openConnection(); 			              
			        connection.setRequestMethod("HEAD");         
			        int code = connection.getResponseCode();        
			        if(code == 404 || code == 400) {
			        	System.out.println(line);
			        	continue; 
			        }			        
					
					String path = dl.getPath();
					String fileName = path.substring(0, path.lastIndexOf("."));
					fileName = fileName.replaceAll("/", "_");
					fileName = fileName.replaceAll("%20", "_");
					String fileExtension = path.substring(path.lastIndexOf(".")+1);
					fileExtension = fileExtension.replace("2", ""); //replace bpmn2 with bpmn 
					//fileName = fileName + "_" + dl.hashCode();
					String fullName = fileName + "." + fileExtension;				
					
					FileUtils.copyURLToFile(dl, new File("downloadedFiles/" + fullName));
					System.out.println(counter++ + "\t" + fileName + " saved!");
		    	}
				catch(Exception e) {
					continue;
				}											
//					counter++;
//					if(counter == 10) {
//						TimeUnit.SECONDS.sleep(10);
//						counter = 0;
//					}
		    }
		}
		catch(Exception e) {
			System.out.println("exception!");
		}
		
		System.out.println("URLs saved!");
		

	}

}
