(1) generate cloneReposWithOwners.csv as below
fullRepoName,modelCount,repoType
use:
cloneReposFreq.csv from ../distribution of models based on repos/
reposWithOwner_all.csv copied from EXPERIMENT2\3.model_characterization\evolution and ownership\repo types and model distribution\

notes:
-in total there are 3812 repos with clones (5546 model clones in total)
-there are 2035 (about 53%) repos with a single model clone in the db

(2) filter repos with organization type
-> cloneReposWithOwners_orgType.csv

notes:
3213 user type repos
599 org type repos

(3) manually classify repos into academic/industry/...
-> cloneReposWithOwners_specificType.csv
academic 44 repos (2,422 clones -> ~44%)
industry 335 repos (1,973 clones ~36%)
other 45 (222 clones 0.04%)
unclear 175 (929 clones ~17%)