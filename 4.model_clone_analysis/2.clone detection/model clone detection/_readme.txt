(1) copy models from the clustering phase under models folder

(2) run SAMOS clone detection in batch mode. below folders are added:
(follow the instructions under the folder "new SAMOS classes" to run clone detection using SAMOS)
-features: extracted features of the models
-vsm: build vsm from the features

(3) write clone classes for type-A (threshold 0) and type-C (threshold 0.30) under clones folder


Notes:
-there are 1838 clusters + outlier cluster (-1) = 1839
-we get error for 12 clusters in clone detection (as seen in R_Log.txt)
-> 1839 - 12 = 1827 cluster folders
-97 clusters have no clones
-> 1827 - 97 = 1730 cluters (with clones) left

below are the 12 clusters with error:
clusterID: model count
1140: 2
1197: 3
1383: 3
1491: 3
1492: 3
17: 24
19: 12
20: 12
244: 11
25: 26
27: 26
456: 4
total: 129 models