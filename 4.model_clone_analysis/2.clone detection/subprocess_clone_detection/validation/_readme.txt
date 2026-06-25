(1) count total number of pairs in hclust_result_typeC_newFormat.csv

(2) generate 69 (given total pair size and conf0.90 and error0.10) random sample pairs from hclust_result_typeC_newFormat.csv where each pair is chosen from a different cluster

(3) copy sample models to samplePairs_30thr

(4) (manual) create ratingResult_30thr.csv with the unified ratings of the two raters, after resolving disagreements

(5) 30thr - typeC clones - combine rating results for human and clone detection tool into a file -> will be used to calculate the precision/recall metrics
	output: cloneDetectionResults_human_and_tool_30thr.csv
	
(6) 30thr - typeC clones - calculate precison, recall, and f1-measure



