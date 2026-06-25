(1) generate model_repo_repotype.csv as below:
model, repo, repo type
using
-filteredModelsSummaryWithoutDupRepos.csv (..\2.remove_duplicate_repos) with below format
modelIndex,repoOwner,repoName,branch,modelPath
-reposWithOwner.csv (..\3.model_characterization\evolution and ownership\repo types and model distribution) with below format:
fullRepoName, repoType

note: reposWithOwner.csv used here excludes repos unavailable at the time of API call.

(2) generate model_domainList.txt as below format
modelIndex.bpmn#"domain1,domain2"

(3) generate model_domainList_repoType.csv
using 'model_repo_repotype.csv' and 'model_toolList.txt'

(4) generate domains_repoType.csv (repo types (user, organization) as rows, and domains as columns)
using model_domainList_repoType.csv

(5) do plotting