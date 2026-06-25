(1)
-generate model_repotype_creationTime.csv as below:
modelIndex, repo type, creation time

using:
	3.model_characterization\evolution and ownership\tool usage per repo type\model_repo_repotype.csv
	modelIndex,fullRepoName,repoType

	3.model_characterization\evolution and ownership\model commit info\models_withCommits.csv
	modelIndex,branch,path,fullRepoName,firstCommit,lastCommit,commitNumber,error

Note: 
-models_withCommits.csv  used here excludes models unavailable at the time of API call.
-same is for model_repo_repotype.csv which does not have unavailable repos

(2) aggregate yearly results based on repo type (user, organization)
(3) do plotting

