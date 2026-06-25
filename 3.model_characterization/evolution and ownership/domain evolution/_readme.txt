(1) generate result.csv with below fields:
modelIndex, domain, creation time

	using below files:
		(from 3.model_characterization\evolution and ownership\model commit info\)
		-models_withCommits.csv with below fields:
		modelIndex,branch,path,fullRepoName,firstCommit,lastCommit,commitNumber,error

		(from 3.model_characterization\domain classification\)
		-modelsWithDomain.txt
		-modelsWithUnknownDomain.txt

(2) generate domain_evolution.csv with rows as years and cols as domains.
using result.csv file

Note: for domain evolution, creation time makes more sense than last update time, as models created usually belong to same domain even after iterations.