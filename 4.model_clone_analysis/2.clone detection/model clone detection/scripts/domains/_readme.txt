(1) generate clusterSummaryWithDomain.csv
extend clusterSummaryExtended.csv with domain col
use:
modelsWithDomain.txt copied from EXPERIMENT2\3.model_characterization\domain classification\
modelsWithUnknownDomain.txt copied from EXPERIMENT2\3.model_characterization\domain classification\

(3) generate domainAnalysisResult.csv as below
domain,cluster_cloneClass_Count,modelCloneCount
use:
clusterSummaryWithDomain.csv

domainAnalysisResult contains the table with domain info in the paper.

(4) generate domainsForModelsAndModelClones.csv as below
domain,modelCount,modelCloneCount

(5) do plotting
