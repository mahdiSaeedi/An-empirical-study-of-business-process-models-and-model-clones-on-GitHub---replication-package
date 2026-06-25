(1) run R script (HClust.R) to run hierarchical clustering on using the distance matrix (distMatrix.csv)
this produces below files:
hclust_result_typeA_completeLinkage.csv
hclust_result_typeC_completeLinkage.csv

(2) convert the above files to more readable file format:
this produces below files:
hclust_result_typeA_completeLinkage.csv
hclust_result_typeC_completeLinkage.csv

(3) generate statistics_hclust.csv as below
cloneClassSize, #cloneClassesWithSize, #typeC_clones, #typeA_clones

(4) do plotting using statistics_hclust.csv

(5) subprocess clones come from how many repos
->950 distinct repos

Notes:
-there are 4284 subprocess clones in total.
4667 subprocesses left after filtering.
4284/4667=~0.92

-there are 748 clusters. 383 clusters ended up with a single element in them.
-in total there are 365 clone classes (more than 1 element in it).
-there are 134 clone classes with size 2 and 231 clone classes (~63% of total) with more than 2 clones
