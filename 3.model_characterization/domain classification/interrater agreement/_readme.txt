-the sample set includes 250 randomly selected models (~1% of the modelset).
-the file "unified human ratings after resolving discrepancies.csv" includes both chatgpt and unified human ratings for the sample set.
-the file "GPT4 classification - ratings.csv" includes the classification result of chatgpt, and each of the two authors.
-scripts.ipynb is used to calculate the Kappa score

-the rating is based on below labels:
	Agree with at least one of the classification by GPT4?  
	Yes - if GPT4 gives a superset of classifications; 
	No - if gpt4 gives a non-matching classification 
	Partially - if some part of classification is in the classification by gpt4 but part of classification is not (applicable only for those with more than one domain)