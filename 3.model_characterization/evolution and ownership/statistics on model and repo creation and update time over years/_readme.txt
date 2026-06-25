(1) get the creation time for each repo containing BPMN models
	use repo list from (EXPERIMENT2\2.remove_duplicate_repos\repoFreqs_withoutDuplicates.csv)
(2) get the count of repos per year
	-repoCountPerYear.csv
(3) (manual) search github for repos per year
(4) (manual) get the count of entire repo counts from github per year -> github_entire_repo_count_per_year.csv
	-use following query to get the count of repos for a year: "is:public created:yyyy"
(5) (manual) create percentage_per_year.csv which contains yearly counts for the 4 fields: models created, models updated, repos with bpmn created, all repos on github created
the values are calculated by dividing the counts for a year by the total counts for all years.
(6) (manual) get percentage for model creation and updates per year
	-use creation and last update times over time\output.csv
	-create models_percentage_per_year.csv
(7) do plotting

Notes:
for 150 repos, their creation time was not retrieved as they're not available (Dec 2023).