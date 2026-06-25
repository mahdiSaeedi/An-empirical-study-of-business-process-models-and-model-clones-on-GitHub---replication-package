package modelLanguageDetection;

import static com.github.pemistahl.lingua.api.Language.ARABIC;
import static com.github.pemistahl.lingua.api.Language.CHINESE;
import static com.github.pemistahl.lingua.api.Language.DUTCH;
import static com.github.pemistahl.lingua.api.Language.ENGLISH;
import static com.github.pemistahl.lingua.api.Language.FINNISH;
import static com.github.pemistahl.lingua.api.Language.FRENCH;
import static com.github.pemistahl.lingua.api.Language.GERMAN;
import static com.github.pemistahl.lingua.api.Language.HINDI;
import static com.github.pemistahl.lingua.api.Language.INDONESIAN;
import static com.github.pemistahl.lingua.api.Language.ITALIAN;
import static com.github.pemistahl.lingua.api.Language.JAPANESE;
import static com.github.pemistahl.lingua.api.Language.LATIN;
import static com.github.pemistahl.lingua.api.Language.PERSIAN;
import static com.github.pemistahl.lingua.api.Language.PORTUGUESE;
import static com.github.pemistahl.lingua.api.Language.RUSSIAN;
import static com.github.pemistahl.lingua.api.Language.SPANISH;
import static com.github.pemistahl.lingua.api.Language.UNKNOWN;

import java.awt.Toolkit;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.nio.file.StandardCopyOption;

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

import com.github.pemistahl.lingua.api.Language;
import com.github.pemistahl.lingua.api.LanguageDetector;
import com.github.pemistahl.lingua.api.LanguageDetectorBuilder;

public class Lingua_labelBased {
	
	public static void main(String[] args) throws Exception {
	
	    // Specify the path to the text file
	    String filePath = "data/EXPERIMENT2/1.filtering/5.filterByRepeatingTerms/resultModels.txt"; // Replace with the actual path
	    String nonEnglishModelsPath = "data/EXPERIMENT2/1.filtering/5.filterNonEnglish/removedModels.txt";
	    String englishModelsPath = "data/EXPERIMENT2/1.filtering/5.filterNonEnglish/resultModels.txt";
//	    String sourceModelsPath = "data/EXPERIMENT2/1.filtering/5.filterByRepeatingTerms/filtered_models";
//	    String targetModelsPath = "data/EXPERIMENT2/1.filtering/6.filterNonEnglish/filtered_models";
	
	    // Read and process the file
	    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
	    	
	    	File fout_ne = new File(nonEnglishModelsPath);
			FileOutputStream fos_ne = new FileOutputStream(fout_ne);		
			BufferedWriter bw_ne = new BufferedWriter(new OutputStreamWriter(fos_ne));
			
			File fout_e = new File(englishModelsPath);
			FileOutputStream fos_e = new FileOutputStream(fout_e);		
			BufferedWriter bw_e = new BufferedWriter(new OutputStreamWriter(fos_e));
			
			int counter = 1;
	        String line;
	        while ((line = br.readLine()) != null) {
	        	System.out.println(counter++);
	            // Ignore lines starting with '#' (comments)
	            if (!line.startsWith("#")) {
	                String[] parts = line.trim().split("#");
	                if (parts.length == 2) {
	                	String modelName = parts[0];
	                    String modelLabels = parts[1];
	                    if (areAllLabelsNonEnglish(modelLabels)) {
	                        //System.out.println(modelLabels);
	                    	bw_ne.write(modelName + "#" + modelLabels);
	                		bw_ne.newLine();
	                    }
	                    else {//English models	                    	
	                    	bw_e.write(modelName + "#" + modelLabels);
	                		bw_e.newLine();
	                		
	                		// Specify the source file path
//	                        Path sourceFilePath = Path.of(sourceModelsPath, modelName); // Replace with the actual source file path
//	                        // Specify the destination folder path
//	                        Path destinationFolderPath = Path.of(targetModelsPath); // Replace with the actual destination folder path
//	                        // Use Files.copy to copy the file to the destination folder
//	                        Path destinationFilePath = destinationFolderPath.resolve(sourceFilePath.getFileName());
//	                        Files.copy(sourceFilePath, destinationFilePath, StandardCopyOption.REPLACE_EXISTING);

	                    }
	                }
	            }
	        }
	        bw_ne.close();
	        bw_e.close();
	    }
	    
	    System.out.println("process completed!");
	}
	
	private static boolean areAllLabelsNonEnglish(String labels) throws Exception {
	    String[] labelArray = labels.split(";");
	    List<String> nonEnglishLabels = new ArrayList<>();
			
	    // Detect the language of each label
	    for (String label : labelArray) {
	    	final LanguageDetector detector = LanguageDetectorBuilder.fromLanguages(ENGLISH, PERSIAN, DUTCH,SPANISH,ARABIC,CHINESE, FINNISH,FRENCH, GERMAN,HINDI, INDONESIAN,ITALIAN,JAPANESE, LATIN,PORTUGUESE,RUSSIAN,UNKNOWN).build();
			final Language result = detector.detectLanguageOf(label);	
	
	        // If the detected language is not English, add it to the list
	        if (!"ENGLISH".equals(result.toString())) {
	            nonEnglishLabels.add(label);
	        }
	    }
	
	    // Check if all labels are non-English
	    return nonEnglishLabels.size() == labelArray.length;
	}
	
}
