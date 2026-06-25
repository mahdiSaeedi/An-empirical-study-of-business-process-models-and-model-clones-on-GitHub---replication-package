package auxiliary;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.MutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.eclipse.bpmn2.Definitions;
import org.eclipse.bpmn2.DocumentRoot;
import org.eclipse.bpmn2.util.Bpmn2ResourceFactoryImpl;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.xmi.XMLResource;

public class WhichToolUsedForModeling {
	
	private static List<Pair<String, String>> tool_model_list = new ArrayList();
	private static String tool_model_list_path = "data/EXPERIMENT2/3.model_characterization/tool analysis/tool_modelList.txt";

	//total counters
	static int totalCounter=0;
	static int unclassified = 0;
	
	//tool counters
	static int bpmn2_modeler = 0;
	static int bonitasoft = 0;
	static int activiti = 0;
	static int flowable = 0;
	static int bpmn_io = 0;
	static int camunda = 0;
	static int signavio = 0;
	//static int jboss = 0;
	static int drools = 0;
	static int trisotech = 0;
	static int Yaoqiang = 0;
	static int promtools = 0;
	static int bizagi = 0;
	static int oracle = 0;
	static int activecomponents = 0;
	static int automatiko = 0;
	static int ibm = 0;
	static int caseagile = 0;
	static int itp_commerce = 0;
	static int adonis = 0;
	static int bpminspire = 0;
	static int genmymodel = 0;
	static int heflo = 0;
	static int jBPM_Designer = 0;
	static int visual_paradigm = 0;	
	static int scheer_pas = 0;
	static int compileflow = 0;
	static int aris = 0;
	static int enterprise_architect = 0;
		
	//boolean vars to set if a tool is found for a given model
	static boolean bpmn2_modeler_bool = false;
	static boolean bonitasoft_bool= false;
	static boolean activiti_bool= false;
	static boolean flowable_bool= false;
	static boolean bpmn_io_bool= false;
	static boolean camunda_bool= false;
	static boolean signavio_bool= false;
	//static boolean jboss_bool= false;
	static boolean drools_bool= false;
	static boolean trisotech_bool= false;
	static boolean Yaoqiang_bool= false;
	static boolean promtools_bool= false;
	static boolean bizagi_bool= false;
	static boolean oracle_bool= false;
	static boolean activecomponents_bool= false;
	static boolean automatiko_bool= false;
	static boolean ibm_bool= false;
	static boolean caseagile_bool= false;
	static boolean itp_commerce_bool= false;
	static boolean bpminspire_bool= false;
	static boolean genmymodel_bool= false;
	static boolean heflo_bool= false;	
	static boolean adonis_bool= false;
	static boolean jBPM_Designer_bool= false;
	static boolean visual_paradigm_bool= false;
	static boolean scheer_pas_bool = false;
	static boolean compileflow_bool = false;
	static boolean aris_bool = false;
	static boolean enterprise_architect_bool = false;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		String baseDir = "data/temp/";
//		String modelsDir = baseDir + "models/";
		
//		String baseDir = "data/EXPERIMENT/7.1.toolUsedForModeling/";			
//		String modelsDir = baseDir + "_unknown/";

		String baseDir = "data/EXPERIMENT2/3.model_characterization/models/";	
		String modelsDir = baseDir + "resultModels/";  //to read		
		String toolStatisticsFilePath = "data/EXPERIMENT2/3.model_characterization/tool analysis/tool counts.txt";		
		
		
		//for all models in the dir, check:
		//if a model has more than X% non-ascii labels
		//remove the model
		
		File folder = new File(modelsDir);
		File[] listOfFiles = folder.listFiles();
		int counter = 0;
		
		
		try{
//			String file = "data/auxiliary/unclassifiedModelHeaders.txt";
//			String file = "data/temp/tools/unclassifiedModelHeaders.txt";
			String file = "data/EXPERIMENT2/3.model_characterization/tool analysis/unclassifiedModelHeaders.txt"; //to write
			File fout = new File(file);
			FileOutputStream fos = new FileOutputStream(fout);		
			BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(fos));
			
			
			//write csv file wiht model name and the list of tools for it
			String model_toolList_file = "data/EXPERIMENT2/3.model_characterization/tool analysis/model_toolList.txt";  //to write
			File model_toolList_fout = new File(model_toolList_file);
			FileOutputStream model_toolList_fos = new FileOutputStream(model_toolList_fout);		
			BufferedWriter model_toolList_bw = new BufferedWriter(new OutputStreamWriter(model_toolList_fos));
			
		
			for(File f: listOfFiles) {							
				
	//			totalCounter = 0;
				
				//resetToolCounters();
				resetBoolFlags();
				
				if((counter % 1000) == 0) {
					System.out.println(counter + ":" + listOfFiles.length);
				}
				counter++;
			
				String path = f.getPath();
			
				URI uri = URI.createURI(path);			
		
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
				
				
				String targetDir_prefixMap_key = "";
				String targetDir_prefixMap_value = "";
				String targetDir_schemaMap_key = "";
				String targetDir_schemaMap_value = "";
				String targetDir_Exporter = "";
				String targetDir_TargetNamespace = "";
				
				
				// This is the root element of the XML document
				//DocumentRootImpl root = (DocumentRoot) resource.getContents().get(0);
				Map <String, String> prefixMap = ((DocumentRoot) resource.getContents().get(0)).getXMLNSPrefixMap();			
				Map <String, String> schemaMap = ((DocumentRoot) resource.getContents().get(0)).getXSISchemaLocation();
				
				
				//xml header checkings
				for (Map.Entry<String,String> entry : prefixMap.entrySet()) {				
					targetDir_prefixMap_key = getTargetPath(baseDir, f.getName(), entry.getKey());										
				}
				
				for (Map.Entry<String,String> entry : prefixMap.entrySet()) {				
					targetDir_prefixMap_value = getTargetPath(baseDir, f.getName(), entry.getValue());										
				}
							
				//if(targetDir == "") {		
				for (Map.Entry<String,String> entry : schemaMap.entrySet()) {					
					targetDir_schemaMap_key = getTargetPath(baseDir, f.getName(), entry.getKey());										
				}
				
				for (Map.Entry<String,String> entry : schemaMap.entrySet()) {					
					targetDir_schemaMap_value = getTargetPath(baseDir, f.getName(), entry.getValue());										
				}
				//}
				
				Definitions d = (Definitions) resource.getContents().get(0).eContents().get(0);
				//if(targetDir == "") {	
					targetDir_Exporter = getTargetPath(baseDir, f.getName(), d.getExporter());
				//}
				
				//if(targetDir == "") {	
					targetDir_TargetNamespace = getTargetPath(baseDir, f.getName(), d.getTargetNamespace());
				//}
					
					
				updateCounters();	
				
				
				//write to model_toolList csv
				String toolList = getToolListForCurrentFile();
				String row = f.getName() + "#" + "\"" + toolList + "\"";
				model_toolList_bw.write(row);
				model_toolList_bw.write("\n");
	
//				if((targetDir_prefixMap_key == "") && (targetDir_prefixMap_value == "") && (targetDir_schemaMap_key == "") && (targetDir_schemaMap_value == "") && (targetDir_Exporter == "") && (targetDir_TargetNamespace == "")){
				if(allFlagsFalse()){
					unclassified++;
					
					
					for (Map.Entry<String,String> entry : prefixMap.entrySet()) {				
						bw.write(entry.getKey() + "\n");						
					}
					
					for (Map.Entry<String,String> entry : prefixMap.entrySet()) {				
						bw.write(entry.getValue() + "\n");								
					}								
						
					for (Map.Entry<String,String> entry : schemaMap.entrySet()) {					
						bw.write(entry.getKey() + "\n");										
					}
					
					for (Map.Entry<String,String> entry : schemaMap.entrySet()) {					
						bw.write(entry.getValue() + "\n");										
					}							
						
					bw.write(d.getExporter() + "\n");											
					bw.write(d.getTargetNamespace() + "\n");				
					
					bw.write("\n");
				}	
				
				
					
	//			String targetDir = "";
	//			if(targetDir_prefixMap != "")
	//				targetDir = targetDir_prefixMap;
	//			else if(targetDir_schemaMap != "")
	//				targetDir = targetDir_schemaMap;
	//			else if(targetDir_Exporter != "")
	//				targetDir = targetDir_Exporter;
	//			else if(targetDir_TargetNamespace != "")
	//				targetDir = targetDir_TargetNamespace;				
	//				
	//			if(targetDir == "") {
	//				continue;
	//			}
				
				//check if only a single tool's counter has increased, move the file under that tool
	//			if(isSingleToolDetected() == false) {
	//				continue;
	//			}
				
				try{     
					//Path source = Paths.get(f.getPath());
					//Files.move(source, source.resolveSibling("NonENGLISH_" + f.getName()));
					
	//				Path sourcePath = Paths.get(modelsDir + f.getName());
	//				Path targetPath = Paths.get(targetDir + f.getName());
	//			    		   
	//				Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
					
					//Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES);
								
	
				}  
				catch(Exception e){  
					e.printStackTrace();  
				}  
							
			} //loop end
		
			
			bw.close();
			model_toolList_bw.close();
		}		
		catch(Exception e) {
			
		}
		
		
		printCounters(toolStatisticsFilePath);
		
		write_tool_model_list();
		
		System.out.println("\ndone!");
	}
	
	private static String getTargetPath(String baseDir, String modelName, String entryValue) {
		
		String targetDir = "";
		
		if(entryValue != null) {
			
			if(entryValue.toLowerCase().contains("bpmn2.modeler") || entryValue.toLowerCase().contains("eclipse.bpmn2")) {
				targetDir = baseDir + "eclipse.bpmn2.modeler/";	
//				bpmn2_modeler++;
//				totalCounter++;
				bpmn2_modeler_bool = true;		
				Pair<String, String> newPair = new MutablePair<>("bpmn2_modeler", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("bonitasoft")) {
				targetDir = baseDir + "bonitasoft/";
//				bonitasoft++;
//				totalCounter++;
				bonitasoft_bool = true;
				Pair<String, String> newPair = new MutablePair<>("bonitasoft", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("activiti.org")) {
				targetDir = baseDir + "activiti/";
//				activiti++;
//				totalCounter++;
				activiti_bool = true;
				Pair<String, String> newPair = new MutablePair<>("activiti", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("flowable.org")) {
				targetDir = baseDir + "flowable/";
//				flowable++;
//				totalCounter++;
				flowable_bool = true;
				Pair<String, String> newPair = new MutablePair<>("flowable", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("bpmn.io")) {
				targetDir = baseDir + "bpmn.io/";
//				bpmn_io++;
//				totalCounter++;
				bpmn_io_bool = true;
				Pair<String, String> newPair = new MutablePair<>("bpmn_io", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("camunda")) {
				targetDir = baseDir + "camunda/";
//				camunda++;
//				totalCounter++;
				camunda_bool = true;
				Pair<String, String> newPair = new MutablePair<>("camunda", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("signavio.com") || entryValue.toLowerCase().contains("sap.com") ||entryValue.toLowerCase().contains("effektif") ) {
				targetDir = baseDir + "signavio/";
//				signavio++;
//				totalCounter++;
				signavio_bool = true;
				Pair<String, String> newPair = new MutablePair<>("signavio", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
//			if(entryValue.toLowerCase().contains("jboss")) {
//				targetDir = baseDir + "jboss/";
////				jboss++;
////				totalCounter++;
//				jboss_bool = true;
//			}
			if(entryValue.toLowerCase().contains("drools")) {
				targetDir = baseDir + "drools/";
//				trisotech++;
//				totalCounter++;
				drools_bool = true;
				Pair<String, String> newPair = new MutablePair<>("drools", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}	
			if(entryValue.toLowerCase().contains("trisotech.com")) {
				targetDir = baseDir + "trisotech/";
//				trisotech++;
//				totalCounter++;
				trisotech_bool = true;
				Pair<String, String> newPair = new MutablePair<>("trisotech", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}	
			if(entryValue.toLowerCase().contains("bpmn.sourceforge.net") || entryValue.toLowerCase().contains("Yaoqiang")) {
				targetDir = baseDir + "Yaoqiang/";
//				Yaoqiang++;
//				totalCounter++;
				Yaoqiang_bool = true;
				Pair<String, String> newPair = new MutablePair<>("Yaoqiang", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}	
			if(entryValue.toLowerCase().contains("promtools.org")) {
				targetDir = baseDir + "prom/";
//				promtools++;
//				totalCounter++;
				promtools_bool = true;
				Pair<String, String> newPair = new MutablePair<>("promtools", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}	
			if(entryValue.toLowerCase().contains("bizagi")) {
				targetDir = baseDir + "bizagi/";
//				bizagi++;
//				totalCounter++;
				bizagi_bool = true;
				Pair<String, String> newPair = new MutablePair<>("bizagi", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}	
			if(entryValue.toLowerCase().contains("oracle")) {
				targetDir = baseDir + "oracle/";
//				oracle++;
//				totalCounter++;
				oracle_bool = true;
				Pair<String, String> newPair = new MutablePair<>("oracle", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}	
			if(entryValue.toLowerCase().contains("activecomponents")) {
				targetDir = baseDir + "activecomponents/";
//				activecomponents++;
//				totalCounter++;
				activecomponents_bool = true;
				Pair<String, String> newPair = new MutablePair<>("activecomponents", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}	
			if(entryValue.toLowerCase().contains("automatiko")) {
				targetDir = baseDir + "automatiko/";
//				automatiko++;
//				totalCounter++;
				automatiko_bool = true;
				Pair<String, String> newPair = new MutablePair<>("automatiko", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}	
			if(entryValue.toLowerCase().contains("ibm")) {
				targetDir = baseDir + "ibm/";
//				ibm++;
//				totalCounter++;
				ibm_bool = true;
				Pair<String, String> newPair = new MutablePair<>("ibm", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}	
			if(entryValue.toLowerCase().contains("caseagile")) {
				targetDir = baseDir + "caseagile/";
//				caseagile++;
//				totalCounter++;
				caseagile_bool = true;
				Pair<String, String> newPair = new MutablePair<>("caseagile", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("itp-commerce")) {
				targetDir = baseDir + "itp-commerce/";
//				itp_commerce++;
//				totalCounter++;
				itp_commerce_bool = true;
				Pair<String, String> newPair = new MutablePair<>("itp_commerce", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			
			if(entryValue.toLowerCase().contains("bpminspire")) {
				targetDir = baseDir + "bpminspire/";
//				itp_commerce++;
//				totalCounter++;
				bpminspire_bool = true;
				Pair<String, String> newPair = new MutablePair<>("bpminspire", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("genmymodel")) {
				targetDir = baseDir + "genmymodel/";
//				itp_commerce++;
//				totalCounter++;
				genmymodel_bool = true;
				Pair<String, String> newPair = new MutablePair<>("genmymodel", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("heflo")) {
				targetDir = baseDir + "heflo/";
//				itp_commerce++;
//				totalCounter++;
				heflo_bool = true;
				Pair<String, String> newPair = new MutablePair<>("heflo", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			
			if(entryValue.toLowerCase().contains("adonis") || entryValue.toLowerCase().contains("boc-group")) {
				targetDir = baseDir + "adonis/";
//				itp_commerce++;
//				totalCounter++;
				adonis_bool = true;
				Pair<String, String> newPair = new MutablePair<>("adonis", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("bpminspire")) {
				targetDir = baseDir + "bpminspire/";
//				itp_commerce++;
//				totalCounter++;
				bpminspire_bool = true;
				Pair<String, String> newPair = new MutablePair<>("bpminspire", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("jbpm designer") || entryValue.toLowerCase().contains("jbpmn.java.net")) {
				targetDir = baseDir + "jBPM_Designer/";
//				itp_commerce++;
//				totalCounter++;
				jBPM_Designer_bool = true;
				Pair<String, String> newPair = new MutablePair<>("jBPM_Designer", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("visual-paradigm")) {
				targetDir = baseDir + "visual-paradigm/";
//				itp_commerce++;
//				totalCounter++;
				visual_paradigm_bool = true;
				Pair<String, String> newPair = new MutablePair<>("visual_paradigm", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			
			if(entryValue.toLowerCase().contains("e2e.ch")) {
				targetDir = baseDir + "scheer_pas/";
//				itp_commerce++;
//				totalCounter++;
				scheer_pas_bool = true;
				Pair<String, String> newPair = new MutablePair<>("scheer_pas", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("compileflow.alibaba")) {
				targetDir = baseDir + "compileflow/";
//				itp_commerce++;
//				totalCounter++;
				compileflow_bool = true;
				Pair<String, String> newPair = new MutablePair<>("compileflow", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("softwareag.com")) {
				targetDir = baseDir + "aris/";
//				itp_commerce++;
//				totalCounter++;
				aris_bool = true;
				Pair<String, String> newPair = new MutablePair<>("aris", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
			if(entryValue.toLowerCase().contains("sparxsystems.com")) {
				targetDir = baseDir + "enterprise_architect/";
//				itp_commerce++;
//				totalCounter++;
				enterprise_architect_bool = true;
				Pair<String, String> newPair = new MutablePair<>("enterprise_architect", modelName);
				if(!isPairInList(newPair))
					tool_model_list.add(newPair);
			}
		}
		
		return targetDir;
		
	}
	
	private static void updateCounters() {
		if(bpmn2_modeler_bool == true)
			bpmn2_modeler++;
		if(bonitasoft_bool == true)
			bonitasoft++;
		if(activiti_bool == true)
			activiti++;
		if(flowable_bool == true)
			flowable++;
		if(bpmn_io_bool == true)
			bpmn_io++;
		if(camunda_bool == true)
			camunda++;
		if(signavio_bool == true)
			signavio++;
//		if(jboss_bool == true)
//			jboss++;
		if(drools_bool == true)
			drools++;
		if(trisotech_bool == true)
			trisotech++;
		if(Yaoqiang_bool == true)
			Yaoqiang++;
		if(promtools_bool == true)
			promtools++;
		if(bizagi_bool == true)
			bizagi++;
		if(oracle_bool == true)
			oracle++;
		if(activecomponents_bool == true)
			activecomponents++;
		if(automatiko_bool == true)
			automatiko++;
		if(ibm_bool == true)
			ibm++;
		if(caseagile_bool == true)
			caseagile++;
		if(itp_commerce_bool == true)
			itp_commerce++;
		
		if(bpminspire_bool == true)
			bpminspire++;
		if(genmymodel_bool == true)
			genmymodel++;
		if(heflo_bool == true)
			heflo++;
		
		if(adonis_bool == true)
			adonis++;
		if(jBPM_Designer_bool == true)
			jBPM_Designer++;
		if(visual_paradigm_bool == true)
			visual_paradigm++;
		
		if(scheer_pas_bool == true)
			scheer_pas++;
		if(compileflow_bool == true)
			compileflow++;
		if(aris_bool == true)
			aris++;
		if(enterprise_architect_bool == true)
			enterprise_architect++;
	}
	
	private static void printCounters(String filePath) {
		System.out.println("\n\n");
		System.out.println("BPMN2 Modeler: " + bpmn2_modeler);
		System.out.println("Bonitasoft: " + bonitasoft);
		System.out.println("Activiti: " + activiti);
		System.out.println("Flowable: " + flowable);
		System.out.println("BPMN.io: " + bpmn_io);
		System.out.println("Camunda: " + camunda);
		System.out.println("Signavio: " + signavio);
//		System.out.println("Jboss: " + jboss);
		System.out.println("Drools flow: " + drools);
		System.out.println("Trisotech: " + trisotech);
		System.out.println("Yaoqiang: " + Yaoqiang);
		System.out.println("Promtools: " + promtools);
		System.out.println("Bizagi: " + bizagi);
		System.out.println("Oracle: " + oracle);
		System.out.println("Activecomponents: " + activecomponents);
		System.out.println("Automatiko: " + automatiko);
		System.out.println("IBM: " + ibm);
		System.out.println("Caseagile: " + caseagile);
		System.out.println("ITP Commerce: " + itp_commerce);
		
		System.out.println("Bpminspire: " + bpminspire);
		System.out.println("Genmymodel: " + genmymodel);
		System.out.println("Heflo: " + heflo);
		
		System.out.println("Adonis: " + adonis);
		System.out.println("jBPM Designer: " + jBPM_Designer);
		System.out.println("Visual Paradigm: " + visual_paradigm);
		
		System.out.println("scheer_pas: " + scheer_pas);
		System.out.println("compileflow: " + compileflow);
		System.out.println("aris: " + aris);
		System.out.println("enterprise_architect: " + enterprise_architect);
				
		System.out.println("unclassified: " + unclassified);
		//System.out.println("totalCounter: " + totalCounter);
		
		//write to file
		try {
			String file = filePath; //to write
			File fout = new File(file);
			FileOutputStream fos;
			fos = new FileOutputStream(fout);
			BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(fos));
			
			bw.write("BPMN2 Modeler (JBoss): " + bpmn2_modeler + "\n");
			bw.write("Bonitasoft: " + bonitasoft + "\n");
			bw.write("Activiti: " + activiti + "\n");
			bw.write("Flowable: " + flowable + "\n");
			bw.write("bpmn.io (Camunda): " + bpmn_io + "\n");
			bw.write("Camunda: " + camunda + "\n");
			bw.write("SAP Signavio: " + signavio + "\n");
			bw.write("Drools (JBoss): " + drools + "\n");
			bw.write("Trisotech: " + trisotech + "\n");
			bw.write("Yaoqiang: " + Yaoqiang + "\n");
			bw.write("ProM: " + promtools + "\n");
			bw.write("Bizagi: " + bizagi + "\n");
			bw.write("Oracle BPM: " + oracle + "\n");
			bw.write("Activecomponents: " + activecomponents + "\n");
			bw.write("Automatiko: " + automatiko + "\n");
			bw.write("IBM: " + ibm + "\n");
			bw.write("Caseagile: " + caseagile + "\n");
			bw.write("ITP Commerce: " + itp_commerce + "\n");
			bw.write("BPM Inspire: " + bpminspire + "\n");
			bw.write("Genmymodel: " + genmymodel + "\n");
			bw.write("Heflo: " + heflo + "\n");
			bw.write("ADONIS: " + adonis + "\n");
			bw.write("jBPM Designer: " + jBPM_Designer + "\n");
			bw.write("Visual Paradigm: " + visual_paradigm + "\n");
			bw.write("Scheer PAS: " + scheer_pas + "\n");
			bw.write("Compileflow: " + compileflow + "\n");
			bw.write("ARIS: " + aris + "\n");
			bw.write("Enterprise Architect: " + enterprise_architect + "\n");
			bw.write("unclassified: " + unclassified + "\n");	
			
			bw.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		
	}
	
	private static void resetToolCounters() {
		bpmn2_modeler = 0;
		bonitasoft = 0;
		activiti = 0;
		flowable = 0;
		bpmn_io = 0;
		camunda = 0;
		signavio = 0;
//		jboss = 0;
		drools = 0;
		trisotech = 0;
		Yaoqiang = 0;
		promtools = 0;
		bizagi = 0;
		oracle = 0;
		activecomponents = 0;
		automatiko = 0;
		ibm = 0;
		caseagile = 0;
		itp_commerce = 0;
		
		bpminspire = 0;
		genmymodel = 0;
		heflo = 0;
		
		adonis = 0;		
		jBPM_Designer = 0;	
		visual_paradigm = 0;
		
		scheer_pas = 0;	
		compileflow = 0;	
		aris = 0;
		enterprise_architect = 0;		
	}
	
	private static boolean allFlagsFalse() {
		
		if((!bpmn2_modeler_bool) &&
				(!bonitasoft_bool) &&
				(!activiti_bool) &&
				(!flowable_bool) &&
				(!bpmn_io_bool) &&
				(!camunda_bool) &&
				(!signavio_bool) &&
//				(!jboss_bool) &&
				(!drools_bool) &&
				(!trisotech_bool) &&
				(!Yaoqiang_bool) &&
				(!promtools_bool) &&
				(!bizagi_bool) &&
				(!oracle_bool) &&
				(!activecomponents_bool) &&
				(!automatiko_bool) &&
				(!ibm_bool) &&
				(!caseagile_bool) &&
				(!itp_commerce_bool) &&
				(!bpminspire_bool) &&
				(!genmymodel_bool) &&
				(!heflo_bool) &&
				(!adonis_bool) &&
				(!bpminspire_bool) &&
				(!jBPM_Designer_bool) &&
				(!visual_paradigm_bool) &&
				(!scheer_pas_bool) &&
				(!compileflow_bool) &&
				(!aris_bool) &&
				(!enterprise_architect_bool)
				){			
			
			return true;
		}
		else
			return false;
	}
	
	private static void resetBoolFlags() {
		bpmn2_modeler_bool = false;
		bonitasoft_bool = false;
		activiti_bool = false;
		flowable_bool = false;
		bpmn_io_bool = false;
		camunda_bool = false;
		signavio_bool = false;
//		jboss_bool = false;
		drools_bool = false;
		trisotech_bool = false;
		Yaoqiang_bool = false;
		promtools_bool = false;
		bizagi_bool = false;
		oracle_bool = false;
		activecomponents_bool = false;
		automatiko_bool = false;
		ibm_bool = false;
		caseagile_bool = false;
		itp_commerce_bool = false;
		
		bpminspire_bool = false;
		genmymodel_bool = false;
		heflo_bool = false;
		
		adonis_bool = false;		
		jBPM_Designer_bool = false;
		visual_paradigm_bool = false;	
		
		scheer_pas_bool = false;
		compileflow_bool = false;
		aris_bool = false;
		enterprise_architect_bool = false;
	
	}
	
	private static boolean isSingleToolDetected() {
		
		int detectedToolCount = 0;
		
		if(bpmn2_modeler > 0)
			detectedToolCount++;
		if(bonitasoft > 0)
			detectedToolCount++;
		if(activiti > 0)
			detectedToolCount++;
		if(flowable > 0)
			detectedToolCount++;
		if(bpmn_io > 0)
			detectedToolCount++;
		if(camunda > 0)
			detectedToolCount++;
		if(signavio > 0)
			detectedToolCount++;
//		if(jboss > 0)
//			detectedToolCount++;
		if(drools > 0)
			detectedToolCount++;
		if(trisotech > 0)
			detectedToolCount++;
		if(Yaoqiang > 0)
			detectedToolCount++;
		if(promtools > 0)
			detectedToolCount++;
		if(bizagi > 0)
			detectedToolCount++;
		if(oracle > 0)
			detectedToolCount++;
		if(activecomponents > 0)
			detectedToolCount++;
		if(automatiko > 0)
			detectedToolCount++;
		if(ibm > 0)
			detectedToolCount++;
		if(caseagile > 0)
			detectedToolCount++;
		if(itp_commerce > 0)
			detectedToolCount++;
		
		if(bpminspire > 0)
			detectedToolCount++;	
		if(genmymodel > 0)
			detectedToolCount++;
		if(heflo > 0)
			detectedToolCount++;

		if(adonis > 0)
			detectedToolCount++;
		if(jBPM_Designer > 0)
			detectedToolCount++;
		if(visual_paradigm > 0)
			detectedToolCount++;
		
		if(scheer_pas > 0)
			detectedToolCount++;
		if(compileflow > 0)
			detectedToolCount++;
		if(aris > 0)
			detectedToolCount++;
		if(enterprise_architect > 0)
			detectedToolCount++;
		
		if(detectedToolCount > 1)
			return false;
		else
			return true;
	}	
	
	private static String getToolListForCurrentFile() {
		String toolList = "";
		
		if(bpmn2_modeler_bool)
			toolList += "BPMN2 Modeler (JBoss),";
		if(bonitasoft_bool)
			toolList += "Bonitasoft,";
		if(activiti_bool)
			toolList += "Activiti,";
		if(flowable_bool)
			toolList += "Flowable,";
		if(bpmn_io_bool)
			toolList += "bpmn.io (Camunda),";
		if(camunda_bool)
			toolList += "Camunda,";
		if(signavio_bool)
			toolList += "SAP Signavio,";
		if(drools_bool)
			toolList += "Drools (JBoss),";
		if(trisotech_bool)
			toolList += "Trisotech,";
		if(Yaoqiang_bool)
			toolList += "Yaoqiang,";
		if(promtools_bool)
			toolList += "ProM,";
		if(bizagi_bool)
			toolList += "Bizagi,";
		if(oracle_bool)
			toolList += "Oracle BPM,";
		if(activecomponents_bool)
			toolList += "Activecomponents,";
		if(automatiko_bool)
			toolList += "Automatiko,";
		if(ibm_bool)
			toolList += "IBM,";
		if(caseagile_bool)
			toolList += "Caseagile,";
		if(itp_commerce_bool)
			toolList += "ITP Commerce,";
		if(bpminspire_bool)
			toolList += "BPM Inspire,";
		if(genmymodel_bool)
			toolList += "Genmymodel,";
		if(heflo_bool)
			toolList += "Heflo,";
		if(adonis_bool)
			toolList += "ADONIS,";
		if(jBPM_Designer_bool)
			toolList += "jBPM Designer,";
		if(visual_paradigm_bool)
			toolList += "Visual Paradigm,";
		if(scheer_pas_bool)
			toolList += "Scheer PAS,";
		if(compileflow_bool)
			toolList += "Compileflow,";
		if(aris_bool)
			toolList += "ARIS,";
		if(enterprise_architect_bool)
			toolList += "Enterprise Architect,";

		if(toolList.length()>1)
			toolList = toolList.substring(0, toolList.length()-1);
		return toolList;		
	}
	
	private static boolean isPairInList(Pair<String, String> pairToCheck) {
		for (Pair<String, String> pair : tool_model_list) {
            if (pair.getKey().equals(pairToCheck.getKey()) && pair.getValue().equals(pairToCheck.getValue())) {
                return true;                
            }
        }
		return false;
	}
	
	private static void write_tool_model_list() {
		// Filter out null pairs
        tool_model_list = tool_model_list.stream()
            .filter(pair -> pair.getKey() != null && pair.getValue() != null)
            .collect(Collectors.toList());

        // Create a map to group item2 values by item1
        Map<String, List<String>> groupedValues = new HashMap<>();
        for (Pair<String, String> pair : tool_model_list) {
            String item1 = pair.getKey();
            String item2 = pair.getValue();

            groupedValues.computeIfAbsent(item1, k -> new ArrayList<>()).add(item2);
        }

        // Write the results to a file
        try (FileWriter writer = new FileWriter(tool_model_list_path)) {
            for (String item1 : groupedValues.keySet()) {
                List<String> item2Values = groupedValues.get(item1);
                String joinedItem2 = String.join(",", item2Values);
                writer.write(item1 + "#" + joinedItem2 + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
	}
}













