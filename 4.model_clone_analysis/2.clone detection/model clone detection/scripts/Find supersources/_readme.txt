(1) generate two csv files as below, which contains for each repo the number of clone classes it contributes to.
repo_contributionToHowManyCloneClasses_typeA.csv
repo_contributionToHowManyCloneClasses_typeC.csv
use:
clusterSummaryExtended.csv

(2) generate repo_cloneClassCount_modelCloneCount.csv as below
fullRepoName,cloneClassCount,modelCloneCount
use:
clusterSummaryExtended.csv

this file contains supersources: top-5 repos that contribute to most number of clone classes, and the model clone count they contribute in total.
