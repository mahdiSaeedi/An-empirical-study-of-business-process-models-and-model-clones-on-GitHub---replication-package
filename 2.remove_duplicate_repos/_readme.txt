Run scripts in scripts.ipynb in below order:
(1) filter modelsSummary.csv (..\0.modelset) file to contain only filtered models (..\1.filtering\5.filterNonEnglish)
(2) extract repoFreq.csv from it
(3) for each repo find its url and write in repoFreqs_with_url.csv
(4) identify duplicate repos (duplicateRepos.csv)
(5) remove models belonging to duplicate repos from filteredModelsSummary.csv file (filteredModelsSummaryWithoutDupRepos.csv)
(6) remove duplicate repos (duplicateReois.csv) from repoFreqs_with_url.csv -> repoFreqs_with_url_withoutDuplicates.csv
(7) manually add repoFreqs_withoutDuplicates.csv

results:
256 duplicate repos with a total of 1,249 models removed
(27,115 models after filtering - 25,866 after repo deduplication = 1,249 models removed)

originally 5,210 repos minus 256 duplicate repos = 4,954 repos left -> some of these repos are filtered out when fetching repo type info from GitHub.
