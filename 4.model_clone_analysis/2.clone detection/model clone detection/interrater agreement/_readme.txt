(1) count total number of pairs in clusterSummary-0thr.csv

(2) generate 69 (given total pair size and conf0.90 and error0.10) random sample pairs from clusterSummary-0thr.csv where each pair is chosen from a different cluster_cloneClass

(3) generate clusterSummary-30-0thr.csv which is clusterSummary-30thr.csv minus clusterSummary-0thr.csv

(4) count total number of pairs in clusterSummary-0thr.csv

(5) generate 69 (given total pair size and conf0.90 and error0.10) random sample pairs from clusterSummary-30-0thr.csv where each pair is chosen from a different cluster_cloneClass

(6) copy sample models to samplePairs_0thr

(7) copy sample models to samplePairs_30-0thr

(8) 0-threshold (type-A clones) - combine rating results for human and clone detection tool into a file -> will be used to calculate the precision/recall metrics
	output: cloneDetectionResults_human_and_tool_0thr.csv
(9) 0thr - typeA clones - calculate precison, recall, and f1-measure
	
(10) 30thr minus 0thr - typeC-minus-typeA clones - combine rating results for human and clone detection tool into a file -> will be used to calculate the precision/recall metrics
	output: cloneDetectionResults_human_and_tool_30-0thr.csv
(11) 30thr minus 0thr - typeC-minus-typeA clones - calculate precison, recall, and f1-measure

-"model clone detection - inter rater agreement.xlsx" contains the rating results done by both raters for TypeA and TypeC-minus-TypeA clones and the corresponding Kappa scores.
-create ratingResult_0thr.csv and ratingResult_30-0thr.csv by adding agreement results by the raters.

Notes:
copiedInput folder contains clusterSummary-0thr.csv which was copied from "../scripts/clone detection results/"
selected random sample paris are stored in below folders:
samplePairs_0thr -> pairs from type-A clones
samplePairs_30-0thr -> pairs from type-C minus type-A clones

*Note that some models in our model set may not open in any BPMN editor while they're still parsable by the clone detection tool. This may occur due to the issues with visualization part of the diagram, or it may be due to validity issues with part of the model, or possibly because of using external references within the model not accessible to the model.
