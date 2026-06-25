package auxiliary;

import java.awt.Toolkit;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;

import org.eclipse.bpmn2.Definitions;
import org.eclipse.bpmn2.FlowElement;
import org.eclipse.bpmn2.Process;
import org.eclipse.bpmn2.RootElement;
import org.eclipse.bpmn2.SubProcess;
import org.eclipse.bpmn2.Task;
import org.eclipse.bpmn2.util.Bpmn2ResourceFactoryImpl;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.xmi.XMLResource;

public class Detect_nonBPMN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sourceDir = "data/EXPERIMENT2/1.filtering/1.filterNon_BPMN/models/";	
		String targetDir = "data/EXPERIMENT2/1.filtering/1.filterNon_BPMN/nonBPMN/";
		tryParse(sourceDir, targetDir);		
		System.out.println("done");
	}
	private static void tryParse(String sourceDir, String targetDir) {
		File folder = new File(sourceDir);
		File[] listOfFiles = folder.listFiles();
		int counter = 1;
		
		try{
			for(File f: listOfFiles) {		
				String path = f.getPath();		
				URI uri = URI.createURI(path);			
				
				Bpmn2ResourceFactoryImpl resFactory = new Bpmn2ResourceFactoryImpl();
				Resource resource = resFactory.createResource(uri);
				
				HashMap<Object, Object> options = new HashMap<Object, Object>();
				options.put(XMLResource.OPTION_DEFER_IDREF_RESOLUTION, true);
					
				try {
					//try to load the resource
					resource.load(options);					
				}
				catch(Exception e){					
				}	
						
				try {					
					//This is the root element of the XML document
					Definitions d = (Definitions) resource.getContents().get(0).eContents().get(0);					
				}
				catch(Exception e){
					//the file is not parsable -> not a bpmn file
					Path sourcePath = Paths.get(sourceDir + f.getName());
					Path targetPath = Paths.get(targetDir + f.getName());				    		   
					Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
					System.out.println("invalid " + counter++ + " " + path);					
				}				
				
			}
		}		
		catch(Exception e){  
			e.printStackTrace();  
		} 
		

	}
		
}
