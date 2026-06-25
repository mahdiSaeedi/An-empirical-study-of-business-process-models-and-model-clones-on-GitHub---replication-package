use below script for fetching commit info:
get_commits_info_from_github.ipynb

-add commit info (firstCommit, lastCommit, commitNumber, error) to ../2.remove_duplicate_repos/filteredModelsSummaryWithoutDupRepos.csv
	-> models_withCommits_all.csv
	(the commit info for 363 models was not fetched.)
	-> models_withCommits.csv 
	(the above file contains only models with commits -> models with commit error were removed.)

