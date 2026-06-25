package featureExtraction;

import java.awt.Toolkit;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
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
		
public class ExtractTaskAndSubprocessLabels {
		
	static String modelLabels;
		
	public static void main(String[] args) {
		
		//folder containing models
		String sourceDir = "data/EXPERIMENT2/3.model_characterization/models/resultModels/";
	
		String targetDir = "data/EXPERIMENT2/3.model_characterization/models/extractedActivityLabels.txt";
		
		boolean withFileName = true;
		extractFeatures(sourceDir, targetDir, withFileName);
		
	}

	private static void extractFeatures(String sourceDir, String targetDir, boolean withFileName) {
		File folder = new File(sourceDir);
		File[] listOfFiles = folder.listFiles();
		int counter = 0;
		
		try{
		File fout = new File(targetDir);
		FileOutputStream fos = new FileOutputStream(fout);
		
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(fos));
		
		
		for(File f: listOfFiles) {		
			modelLabels = "";
			String path = f.getPath();
				
			System.out.println("(" + counter++ + ":" + listOfFiles.length + ")" + "\t" + f.getName());
				
			     					
				getLabelsForModel(f.getPath());
								
		        if (modelLabels.endsWith(";")) {
		            // Remove the last semicolon
		        	modelLabels = modelLabels.substring(0, modelLabels.length() - 1);
		        }
		        
				if(withFileName) {
					bw.write(f.getName() + "#" + modelLabels);
				}
				else {
					bw.write(modelLabels);
				}
				bw.newLine();
				
				//if(counter == 200)
				//	break;
				
			}  
		bw.close();		
		}		
		catch(Exception e){  
			e.printStackTrace();  
		} 
		
		System.out.println("all labels extracted!");
		
		Toolkit.getDefaultToolkit().beep();
	}

	
	private static void getLabelsForModel(String modelPath) {
		URI uri = URI.createURI(modelPath);			

		Bpmn2ResourceFactoryImpl resFactory = new Bpmn2ResourceFactoryImpl();
		Resource resource = resFactory.createResource(uri);

		HashMap<Object, Object> options = new HashMap<Object, Object>();
		options.put(XMLResource.OPTION_DEFER_IDREF_RESOLUTION, true);

		try {
		// Load the resource
			resource.load(options);
		}
		catch(Exception e){			
		}

		// This is the root element of the XML document
		Definitions d = (Definitions) resource.getContents().get(0).eContents().get(0);
		
		
		
		for(RootElement re: d.getRootElements()) {
			if(re instanceof Process) {
				Process p = (Process)re;		

				for(FlowElement fe: p.getFlowElements()) {					
					if(fe instanceof Task) {
						String elementLabel = fe.getName();						
						if(elementLabel == null)
							elementLabel = "";
						if(elementLabel.contains(";"))
							elementLabel = elementLabel.replace(";", " ");
						modelLabels +=  elementLabel + ";";						
					}

					if(fe instanceof SubProcess) {
						String elementLabel = fe.getName();					
						if(elementLabel == null)
							elementLabel = "";
						if(elementLabel.contains(";"))
							elementLabel = elementLabel.replace(";", " ");
						modelLabels +=  elementLabel + ";";		
						
						subprocessActivityCheck((SubProcess)fe);
					}					
				}											
			}
		}
		
		//modelLabels = modelLabels.replace("null", "");		
		modelLabels = modelLabels.replace("\n", " ");
		modelLabels = modelLabels.replace("\r", " ");
		modelLabels = modelLabels.replace("#", " "); //this is done because we use # as a separator

	}
	
	private static void subprocessActivityCheck(SubProcess sp) {
		
		for(FlowElement fe: sp.getFlowElements()) {
			if(fe instanceof Task) {
				String elementLabel = fe.getName();			
				if(elementLabel == null)
					elementLabel = "";
				if(elementLabel.contains(";"))
					elementLabel = elementLabel.replace(";", " ");
				modelLabels +=  elementLabel + ";";
			}
			if(fe instanceof SubProcess) {	
				String elementLabel = fe.getName();				
				if(elementLabel == null)
					elementLabel = "";
				if(elementLabel.contains(";"))
					elementLabel = elementLabel.replace(";", " ");
				modelLabels +=  elementLabel + ";";		
				
				subprocessActivityCheck((SubProcess)fe);
			}
		}
	}

	
	
	
	
}
