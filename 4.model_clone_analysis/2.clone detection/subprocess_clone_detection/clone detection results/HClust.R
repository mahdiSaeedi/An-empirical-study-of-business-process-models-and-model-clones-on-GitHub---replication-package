base <- "...\\4.model_clone_analysis\\2.clone detection\\subprocess_clone_detection\\clone detection results\\"
distance_matrix <- read.csv(paste(base, "distMatrix.csv", sep=""), header=FALSE)   
names <- read.csv(paste(base, "vsm files\\names.csv", sep=""), header=FALSE) 

# Remove the first row and column of the distMatrix
distance_matrix <- distance_matrix[-1, -1]

# Convert distance matrix to similarity matrix
#similarity_matrix <- 1 - distance_matrix

# Perform hierarchical clustering using complete linkage
hclust_result <- hclust(as.dist(distance_matrix), method = "complete")

# Cut the dendrogram to form clusters based on a distance threshold of 0.3
clusters_typeC <- cutree(hclust_result, h = 0.3)
# Assuming 'names' is the vector containing the names of the data points
# Create a data frame with data points and their cluster assignments
cluster_data_typeC <- data.frame(Data_Point = names, Cluster = clusters_typeC)
# "clusters" now contains the cluster assignments for each model
#View(clusters)
write.csv(cluster_data_typeC, file="...\\4.model_clone_analysis\\2.clone detection\\subprocess_clone_detection\\clone detection results\\hclust_result_typeC_completeLinkage.csv")


# Cut the dendrogram to form clusters based on a distance threshold of 0
clusters_typeA <- cutree(hclust_result, h = 0)
# Assuming 'names' is the vector containing the names of the data points
# Create a data frame with data points and their cluster assignments
cluster_data_typeA <- data.frame(Data_Point = names, Cluster = clusters_typeA)
# "clusters" now contains the cluster assignments for each model
#View(clusters)
write.csv(cluster_data_typeA, file="...\\4.model_clone_analysis\\2.clone detection\\subprocess_clone_detection\\clone detection results\\hclust_result_typeA_completeLinkage.csv")

# pltree(clusters_typeC, cex = 0.6, hang = -1, main = "Dendrogram of agnes") 

print("done!")