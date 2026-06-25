Run scripts.ipynb in below order:

(1) get list of distinct activity labels by frequency (labelFreqs.csv)
(2)
	-(manual) sort them descending; get labels with at least 10 frequency (labelsFreq-min10Freq.csv)
	-manual label classification
	-using the assigned labels, define domains (domainList.csv)
	-model classification
		-use script under folder "classification by chatgpt"
		-copy the results (modelsWithDomain.txt) back to this folder

(3) generate domainClassificationSummary.csv
it contains the table for domain classification summary in the paper.

(4) get the list of models covered by the top-5 domains (models_of_top5_domains.txt)

Note: latext table folder contains the generated table in the paper.