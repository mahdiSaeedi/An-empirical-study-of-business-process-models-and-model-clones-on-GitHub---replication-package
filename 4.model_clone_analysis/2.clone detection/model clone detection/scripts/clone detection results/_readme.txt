(1) remove cluster folders for which no clones were found
97 clusters removed -> 1730 clusters left

(2) generate clusterSummary-0thr.csv and clusterSummary-30thr.csv (both as intermediate results) in below format:
cluster, cloneClass, clonesList

(3) generate clusterSummaryExtended_short.csv in below format:
cluster,cloneClass,modelIndex,isDuplicate

(4) add fullRepoName and commit info to clusterSummaryExtended_short.csv -> clusterSummaryExtended.csv
cluster,cloneClass,modelIndex,isDuplicate,fullRepoName,firstCommit,lastCommit,commitNumber
use: 
...\EXPERIMENT2\3.model_characterization\evolution and ownership\model commit info\models_withCommits_all.csv with below info
modelIndex,branch,path,fullRepoName,firstCommit,lastCommit,commitNumber,error
(the file models_withCommits_all.csv is copied from the above path to current dir)

-> for 341 models (clusterSummaryExtended.csv), their commit info is not available but the models were included in the clone detection as they're in the dataset.

-below file contains clusters for which the clone detection found no clones. these are removed.
clusters with no clones.txt