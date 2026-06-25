-(1)find models with duplicate list of activity labels, and keep only one out o all models with same list of activities for prompting. this is done to avoid repeating same prompt multiple times. 
-(2)run the script to classify all models with their activity labels using chatgpt (gpt-4).
-(3)merge the results of chatgpt (chatGPT_results.csv) with the entire dataset (extractedActivityLabels.txt), so that all the models with duplicate activity labels get same domain classififcation as the ones in modelsToPrompt.txt
-(4)remove "machine learning" from rows that have both "traditional software" and "machine learning" as labels
-(5)get the number of models with more than 1 domain (6857 (~0.27% of the modelset))


prompt.txt -> prompt used for ChatGPT
duplicateModels.txt		-> models with exact same sequnce of activity labels
modelsToPrompt.txt	-> models (after excluding ones with duplicate activity labels) which were prompted for classification by ChatGPT
hallucination cases.txt	-> hallucination cases by ChatGPT
rows_with_SW_and_ML.csv -> models having both Traditional software and Machine learning domains
modelsWithDomain.txt -> the final list of models (after fixing hallucinations and remove Machine learning domain (step4)) along with their domains
											to recreate the modelsWithDomain.txt including hallucinations and without removed Machine learning domain, rerun step 3.