Notes:
-Each folder contains a _readme.txt file with instructions on how to run that part of the experiment.
-requirements.txt includes the list of dependencies for running the Python scripts.
-We used Python 3.10.12 for running the scripts in Jupyter notebooks (.ipynb files).
-We used JavaSE-11 (JDK 11) as the execution environment for running Java code.

The folder structure of the package is as follows:
-0.modelset
	|_contains the links to the bpmn files and scripts to download files from github.
-1.filtering
	|_1.filterNon_BPMN
	|_2.filterByElementSize
	|_3.filterByShortLabels
	|_4.filterByRepeatingTerms
	|_5.filterNonEnglish
-2.remove_duplicate_repos
	|_scripts for removing duplicate repos and the result files.
-3.model_characterization
	|_domain classification
	|	|_classification by chatgpt
	|	|_interrater agreement
	|	|	|_calculate f1-score
	|	|_latext table
	|_evolution and ownership
	|	|_creation and last update times over time
	|	|_domain evolution
	|	|_domain per repo type
	|	|_model commit info
	|	|_no of models per repo type
	|	|_repo ownership over time
	|	|_repo types and model distribution
	|	|_statistics on model and repo creation and update time over years
	|	|_tool evolution
	|	|_tool usage per repo type
	|	|_top-n user and organization type repos
	|_models
	|_tool analysis
		|_comparison of tool and domains
-4.model_clone_analysis
	|_1.clustering
	|_2.clone detection
		|_model clone detection
		|	|_clone detection scripts and intermediate files
		|	|_scripts
		|		|_clone detection results
		|		|_clones within or across repos
		|		|_distribution of models based on repos
		|		|_domains
		|		|_Find supersources
		|		|_how many models created and cloned each year
		|		|_how many repos without clones
		|		|_how many type-A and C in each clone class
		|		|_manual repo classification
		|		|_repo vs model count and clone count
		|_subprocess_clone_detection
			|_scripts and intermediate files
