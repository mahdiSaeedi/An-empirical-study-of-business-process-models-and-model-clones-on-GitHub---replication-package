(1) generate model_repo_repotype.csv as below:
model, repo, repo type
using
	-filteredModelsSummaryWithoutDupRepos.csv (EXPERIMENT2\2.remove_duplicate_repos) with below format
	modelIndex,repoOwner,repoName,branch,modelPath
	-reposWithOwner.csv (EXPERIMENT2\3.model_characterization\evolution and ownership\repo types and model distribution) with below format:
	fullRepoName, repoType

Note: reposWithOwner.csv  used here excludes repos unavailable at the time of API call.

(2) generate model_toolList_repoType.csv
using 'model_repo_repotype.csv' and 'model_toolList.txt'

(3) generate tools_repoType.csv, which includes a matrix with rows showing repo type (user, organization), and columns as tool names.
using model_toolList_repoType.csv

(4) do plotting