package nl.tue.set.samos.main;

import java.awt.Toolkit;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.commons.io.FileUtils;

import nl.tue.set.samos.common.enums.STRUCTURE;

public class BatchCloneDetection {

	//before type-A removal paths
//	static String basePath = "data/batch2/";
//	static String baseModelsPath = "data/batch2/models/";
//	static String baseFeaturesPath = "data/batch2/features/";
//	static String baseVsmPath = "data/batch2/vsm/";
	
	//after type-A removal paths
//	static String basePath = "data/batch/afterTypeARemoval/";
//	static String baseModelsPath = "data/batch/afterTypeARemoval/models/";
//	static String baseFeaturesPath = "data/batch/afterTypeARemoval/features/";
//	static String baseVsmPath = "data/batch/afterTypeARemoval/vsm/";
	
	//paths for partial subprocess clone detection
	static String basePath = "data/batch_subprocess/";
	static String baseModelsPath = "data/batch_subprocess/models/";
	static String baseFeaturesPath = "data/batch_subprocess/features/";
	static String baseVsmPath = "data/batch_subprocess/vsm/";
	
	
	static String[] listOfClusterFolders;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		File modelsFolder = new File(baseModelsPath.toString());
		//File[] listOfFolders = new File(baseModelDir).listFiles(File::isDirectory);
		
		listOfClusterFolders = modelsFolder.list(new FilenameFilter() {
			  @Override
			  public boolean accept(File current, String name) {
			    return new File(current, name).isDirectory();
			  }
			});
		
		try {
			
//			extractFeaturesForAll();			
			buildVsmForAll(STRUCTURE.BIGRAM);
//			buildVsmForSelection(STRUCTURE.BIGRAM);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Toolkit.getDefaultToolkit().beep();

	}
	
	private static void extractFeaturesForAll() throws Exception {
		//first clear the base feature directory		
		File folder = new File(baseFeaturesPath);
	    if (! folder.exists()){
	    	folder.mkdir();
	    }
		FileUtils.cleanDirectory(folder);
		
		
		for(String f: listOfClusterFolders) {
			
			File clusterPath = new File(baseModelsPath + "/" + f + "/");						
			String featurePath = baseFeaturesPath + f;

			//feature extraction for each cluster			
			extractFeaturesForCluster(clusterPath.getPath(), featurePath);
		}
	}
	
	private static void buildVsmForAll(STRUCTURE s) throws Exception {
		//first clear the base vsm directory		
		File folder = new File(baseVsmPath);
	    if (! folder.exists()){
	    	folder.mkdir();
	    }
		FileUtils.cleanDirectory(folder);
		
		//writer for the logging
		File fout = new File(basePath + "vsmLog.txt");
		FileOutputStream fos = new FileOutputStream(fout);		
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(fos));
		
		for(String f: listOfClusterFolders) {
			
			File clusterPath = new File(baseModelsPath + "/" + f + "/");						
			String featurePath = baseFeaturesPath + f;
		
			System.out.println("#######################################");
			//System.out.println("\nRunning Build VSM for cluster " + f);
			try {
				//BuildVSM for each cluster
				buildVsmForCluster(featurePath, baseVsmPath + f + "/", s);
			}
			catch(Exception e) {
				bw.write("exception occured in " + featurePath + "\n");				
				bw.write(e.getMessage() + "\n");				
				bw.write("===========================================\n");
			}
		}
		
		bw.close();
	}
	
	//this function is used to build vsm for a given clusters list
	private static void buildVsmForSelection(STRUCTURE s) throws Exception {
		//first clear the base vsm directory		
		//File folder = new File(baseVsmPath);
	    //if (! folder.exists()){
	    //	folder.mkdir();
	    //}
		//FileUtils.cleanDirectory(folder);
		
		String missingFoldersPath = "data/temp/missingSubfolders.txt";
		try (BufferedReader br = new BufferedReader(new FileReader(missingFoldersPath))) {
		    String cluster;
		    while ((cluster = br.readLine()) != null) {
		       // process the line.
		    	
				//writer for the logging
				File fout = new File(basePath + "vsmLog.txt");
				FileOutputStream fos = new FileOutputStream(fout);		
				BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(fos));
				
				
				//File clusterPath = new File(baseModelsPath + "/" + cluster + "/");						
				String featurePath = baseFeaturesPath + cluster;
			
				System.out.println("#######################################");
				//System.out.println("\nRunning Build VSM for cluster " + f);
				try {
					//BuildVSM for each cluster
					buildVsmForCluster(featurePath, baseVsmPath + "temp/" + cluster + "/", s);
				}
				catch(Exception e) {
					bw.write("exception occured in " + featurePath + "\n");				
					bw.write(e.getMessage() + "\n");				
					bw.write("===========================================\n");
				}
				
				
				bw.close();		    	
		    	
		    }
		}
		
		

	}
	
	private static void extractFeaturesForCluster(String clusterPath, String featurePath) {
		try {			
			ExtractFeatures.extractFeatures(clusterPath, featurePath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private static void buildVsmForCluster(String featurePath, String vsmPath, STRUCTURE s) {
		try {				
			BuildVSM.cloneDetectionForBatchProcessing(featurePath, vsmPath, s);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
