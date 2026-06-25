(1) generate reposWithOwner_all.csv as below:
fullRepoName, modelCount, repoType (user, organization)
using
	EXPERIMENT2\2.remove_duplicate_repos\repoFreqs_withoutDuplicates.csv

(2) manually remove lines with error in reposWithOwner_all.csv and save as reposWithOwner.csv
-> there are 74 repos having 305 models with error
-> in total 4,880 repos left (final repo count after deduplication of repos and removing unavailable ones.)

(3) do plotting
-repo_types_and_model_distribution.pdf shows boxplot for different repo types
-we used OriginPro 2023b for the plotting

Note:
org-owned models: 6313 (24% of all models)
user-owned models: 19248 (74% of all models)