(1) generate cloneClass_repoCount.csv as below
cloneClass,repoCount
use:
../clone detection results/clusterSummaryExtended.csv

(2) generate cloneClass_repoCount_grouped.csv as below
repoCount,cloneClassCount
use:
cloneClass_repoCount.csv

(3) do plotting

Notes:
-2109 total number of clone classes
-913 (~43%) of them contain clones which belong to only 1 repo
-1196 (~57) of thme contain clones which belong to more than 1 repo
-525 is the max number of repos contributing to a single clone class