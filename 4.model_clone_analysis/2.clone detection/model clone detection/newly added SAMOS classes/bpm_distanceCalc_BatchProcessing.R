library(vegan)
library(bigmemory)
library(Matrix)
library(dbscan)
library(stringr)

#==========================
#calculate distance       |
#==========================

constructNormalizedManhattan <- function(data, dataFix, sizeVector){
  # special case when dimension is 1, matrix is erroneously loaded as transposed
  if (dim(data)[2] == 1 & dim(dataFix)[2] == 1) {
    data <- t(t(as.matrix(data)))
    dataFix <- t(t(as.matrix(dataFix)))
  }
  size <- dim(data)[1]
  distanceMatrix <- matrix(0,nrow = size, ncol = size)
  #baseManhattanMatrix <- as.matrix(stats::dist(data, method="manhattan"))
  #maxDistance <- max(as.vector(baseManhattanMatrix))
  
  #setDT(dataFix)
  dataMatrix <- as.matrix(data)
  dataMatrixFix <- as.matrix(dataFix)
  
  whVector <- vector("list", size)
  for (i in c(1:size)) {
    print(i)
    xtime <- Sys.time()
    whVector[[i]] <- which(dataMatrixFix[i,] >= 1)
    print(Sys.time() - xtime)
  }
  lengthVector <- vector("double", size)
  for (i in c(1:size))
    lengthVector[i] <- length(whVector[[i]])
  for (i in c(1:size)) 
    distanceMatrix[i,i] = 0
  for (i in c(1:(size-1))){
    print(i)
    lhs <- dataMatrix[i,]
    lhsFix <- dataMatrixFix[i,]
    #lwh <- which(lhsFix >= 1)
    lwh <- whVector[[i]]
    #lengthLHS <- length(lwh)
    lengthLHS <- lengthVector[i]
    #start.time <- Sys.time()
    for(j in c((i+1):size)){
      sizeTotal <- sizeVector[i] + sizeVector[j]
      if (sizeTotal > 0 & lengthLHS > 0){
        #distanceMatrix[i,j] <- baseManhattanMatrix[i,j] / (sizeVector[i] + sizeVector[j])
        #distanceMatrix[i,j] <- baseManhattanMatrix[i,j] / max(max(baseManhattanMatrix[i,]), max(baseManhattanMatrix[j,]))
        #rhs <- test1[j,]
        #rhsFix <- test1Fix[j,]
        #wh <- which(lhs == rhs & (lhs < 1 & rhs < 1))
        #rwh <- which(rhsFix >= 1)
        #rwh <- whVector[[j]]
        #lengthRHS <- length(rwh)
        #lengthRHS <- lengthVector[j]
        if (lengthVector[j] == 0) {
          distanceMatrix[i,j] <- 1
          distanceMatrix[j,i] <- 1
        }
        else {
          #xtime <- Sys.time()
          #miniVSM <- rbind(lhs, rhs)[,c(lwh, rwh)]
          #miniVSM <- test1[c(i,j),c(lwh,rwh)]
          #print(Sys.time() - xtime)
          #xtime <- Sys.time()
          #print(paste(i, j, ""))
          distanceMatrix[i,j] <- vegdist(dataMatrix[c(i,j),c(lwh,whVector[[j]])], method="bray")
          #print(Sys.time() - xtime)
          distanceMatrix[j,i] <- distanceMatrix[i,j]
        }
        #print(j) #print(distanceMatrix[i,j])
      }
      else {
        distanceMatrix[i,j] <- 1
        distanceMatrix[j,i] <- 1
      }
    }
    #print(Sys.time() - start.time)
  }
  return(distanceMatrix);
} 

#==========================
#dbscan clustering        |
#==========================

# getClones <- function(hc1, cutThreshold){
getClones <- function(distObj, threshold){
  
  # cut
  #ct1.1 <- cutree(hc1, h=cutThreshold)
  db <- dbscan(distObj, eps = threshold, minPts = 2)
  
  # set the main labels 
  #ct <- ct1.1
  ct <- db$cluster
  
  if (sum(ct) == 0) return(NULL);
  
  # turn into data frame
  df <- as.data.frame(ct)
  
  # add row names(indices) as the second column
  df[,2] <- rownames(df) # original names
  
  # take subset w.r.t cluster labels and outliers
  nonSingletonClusters <- which(table(ct) > 1)
  nonSingletonMask <- is.element(df$ct, as.numeric(names(nonSingletonClusters)))
  nonOutlierClusters <- which(ct > 0)
  nonOutlierMask <- is.element(df$V2, nonOutlierClusters)
  df_clusters <- subset(df, nonSingletonMask & nonOutlierMask)
  
  # order w.r.t. cluster label
  df_clusters_ordered <- df_clusters[order(df_clusters[1]),]
  
  # df_clusters_ordered_colSums <- df_clusters_ordered
  #rs <- rowSums(testBase) # instead of test1, to get exactly the sizes
  rs <- sizes[,1]
  #f_rs <- function(x) {return(rs[df_clusters_ordered[as.character(x),1]]);}
  f_rs <- function(x) {return(rs[as.integer(x)]);}
  df_clusters_ordered_rowSums <- df_clusters_ordered
  df_clusters_ordered_rowSums[,3] <- sapply(df_clusters_ordered[,2], f_rs)
  
  # optional when want to write names instead of indices
  #df_clusters_ordered_rowSums[,2] <- sapply(df_clusters_ordered_rowSums[,2], function(x) names[1,as.integer(x)])
  df_clusters_ordered_rowSums[,2] <- sapply(df_clusters_ordered_rowSums[,2], function(x) names[as.integer(x),1]) # ->this is the line to turn on
  
  # aggregate
  #agr <- aggregate(df_clusters_ordered$"V2", by=list(ClusterLabel=df_clusters_ordered$"ct"), FUN=paste)
  agr1 <- aggregate(df_clusters_ordered_rowSums$"V2", by=list(ClusterLabel=df_clusters_ordered_rowSums$"ct"), FUN=paste1)
  agr2 <- aggregate(df_clusters_ordered_rowSums$"V3", by=list(ClusterLabel=df_clusters_ordered_rowSums$"ct"), FUN=mean)
  
  agr3 <- agr1
  agr3[,3] <- agr2[,2]
  
  agr3_ordered <- agr3[order(-agr3[3]),]
  
  return(agr3_ordered)
}

#======================================================================================
# PATHS DEFINISION


base <- "..."
vsm_dir <- ".../vsm/"
clones_dir <- ".../clones/"

dir_list <- list.dirs(vsm_dir, full.names = FALSE, recursive = FALSE) 

logPath <- paste(base,"R_Log.txt", sep = "")
fileConnection<-file(logPath)
write("", logPath, append = FALSE)

for(clusterLabel in dir_list){
  
  skip_to_next <- FALSE
  
  tryCatch({

    clusterPath <- paste(vsm_dir, clusterLabel, "/", sep = "")
    
    setwd(clusterPath)
    
    #UNIGRAM
    #test1 <- read.big.matrix(paste(base, "tdm-ATTRIBUTED-UNIGRAM-RAW-NO_IDF-RELAXED_TYPE-REDUCED_SYNONYM-SYN90-FIX-CTX_STRICT-FREQ_SUM.csv", sep=""), header=TRUE, type='double')
    #test1Fix <- read.big.matrix(paste(base, "tdm-ATTRIBUTED-UNIGRAM-RAW-NO_IDF-STRICT_TYPE-NO_SYNONYM-NO_WORDNET-FIX-CTX_STRICT-FREQ_SUM.csv", sep=""), header=TRUE, type='double')
    
    #test1 <- read.big.matrix(paste(base, "tdm-ATTRIBUTED-UNIGRAM-WEIGHT_1-NO_IDF-RELAXED_TYPE-REDUCED_SYNONYM-SYN90-FIX-CTX_STRICT-FREQ_SUM.csv", sep=""), header=TRUE, type='double')
    #test1Fix <- read.big.matrix(paste(base, "tdm-ATTRIBUTED-UNIGRAM-RAW-NO_IDF-STRICT_TYPE-NO_SYNONYM-NO_WORDNET-FIX-CTX_STRICT-FREQ_SUM.csv", sep=""), header=TRUE, type='double')
    
    #test1 <- read.csv(paste(clusterPath, "tdm-ATTRIBUTED-UNIGRAM-WEIGHT_1-NO_IDF-RELAXED_TYPE-REDUCED_SYNONYM-SYN90-FIX-CTX_STRICT-FREQ_SUM.csv", sep=""), header=TRUE)
    #test1Fix <- read.csv(paste(clusterPath, "tdm-ATTRIBUTED-UNIGRAM-RAW-NO_IDF-STRICT_TYPE-NO_SYNONYM-NO_WORDNET-FIX-CTX_STRICT-FREQ_SUM.csv", sep=""), header=TRUE)
    
    
    #BIGRAM
    #test1 <-read.csv(paste(clusterPath, "tdm-ATTRIBUTED-BIGRAM-RAW-NO_IDF-RELAXED_TYPE-REDUCED_SYNONYM-SYN90-FIX-CTX_LINEAR-FREQ_SUM.csv", sep=""), header=TRUE)                               #raw,freq_sum
    test1Fix <- read.csv("tdm-ATTRIBUTED-BIGRAM-RAW-NO_IDF-STRICT_TYPE-NO_SYNONYM-NO_WORDNET-FIX-CTX_STRICT-FREQ_SUM.csv", header=TRUE)                            #raw,freq_sum
    test1 <- read.csv("tdm-ATTRIBUTED-BIGRAM-RAW-NO_IDF-RELAXED_TYPE-REDUCED_SYNONYM-SYN90-FIX-CTX_LINEAR-FREQ_SUM.csv", header=TRUE)  #weight_1,freq_sum
    
    #test1 <- read.big.matrix(paste(clusterPath, "tdm-ATTRIBUTED-BIGRAM-RAW-NO_IDF-RELAXED_TYPE-REDUCED_SYNONYM-SYN90-FIX-CTX_LINEAR-FREQ_SUM.csv", sep=""), header=TRUE, type='double')       #raw,freq_sum
    #test1 <- read.big.matrix(paste(clusterPath, "tdm-ATTRIBUTED-BIGRAM-RAW-NO_IDF-RELAXED_TYPE-NO_SYNONYM-SYN80-FIX-CTX_LINEAR-FREQ_SUM.csv", sep=""), header=TRUE, type='double')             #raw,freq_sum,no_syn
    #test1 <- read.big.matrix(paste(clusterPath, "tdm-ATTRIBUTED-BIGRAM-RAW-NO_IDF-RELAXED_TYPE-REDUCED_SYNONYM-SYN80-FIX-CTX_LINEAR-FREQ_MAX.csv", sep=""), header=TRUE, type='double')       #raw,freq_max
    #test1 <- read.big.matrix(paste(clusterPath, "tdm-ATTRIBUTED-BIGRAM-WEIGHT_1-NO_IDF-RELAXED_TYPE-REDUCED_SYNONYM-SYN90-FIX-CTX_LINEAR-FREQ_SUM.csv", sep=""), header=TRUE, type='double')  #weight_1,freq_sum
    #test1 <- read.big.matrix(paste(clusterPath, "tdm-ATTRIBUTED-BIGRAM-WEIGHT_1-NO_IDF-RELAXED_TYPE-REDUCED_SYNONYM-SYN80-FIX-CTX_LINEAR-FREQ_MAX.csv", sep=""), header=TRUE, type='double')   #weight_1freq_max
    
    #test1Fix <- read.big.matrix(paste(clusterPath, "tdm-ATTRIBUTED-BIGRAM-RAW-NO_IDF-STRICT_TYPE-NO_SYNONYM-NO_WORDNET-FIX-CTX_STRICT-FREQ_SUM.csv", sep=""), header=TRUE, type='double')     #raw,freq_sum
    #test1Fix <- read.big.matrix(paste(clusterPath, "tdm-ATTRIBUTED-BIGRAM-RAW-NO_IDF-STRICT_TYPE-NO_SYNONYM-NO_WORDNET-FIX-CTX_STRICT-FREQ_MAX.csv", sep=""), header=TRUE, type='double')      #raw,freq_max
    #test1Fix <- read.big.matrix(paste(clusterPath, "tdm-ATTRIBUTED-BIGRAM-WEIGHT_1-NO_IDF-STRICT_TYPE-NO_SYNONYM-NO_WORDNET-FIX-CTX_STRICT-FREQ_SUM.csv", sep=""), header=TRUE, type='double') #weight_1,freq_sum
    
    sizes <- read.csv("sizes.csv", sep="", header=FALSE) 
    names <- read.csv("names.csv", sep="", header=FALSE) 
    
    #----------------------------------------------------------------
    
    paste1 <- function(x){return(paste0(x,sep=" ", collapse=""));}
    
    
    #build distance matrix
    mnh <- constructNormalizedManhattan(test1, test1Fix, sizes[,1])
    
    
    #build similarity matrix
    sim_matrix <- apply(mnh, c(1,2),function(x) 1-x)
    #View(as.matrix(sim_matrix))
     
    
    # clones1 <- getClones(as.dist(mnh), 0.00)
    # clones2 <- getClones(as.dist(mnh), 0.10)
    # clones3 <- getClones(as.dist(mnh), 0.30)
    
    #==========================
    #remove contained clones  |
    #==========================
    
    #before clustering, remove contained clones by assigning a distance of 1 to them
    maskedMnh <- mnh
    # containmentMatrix <- read.csv(paste(base, "containmentMatrix.csv", sep=""),  header=FALSE)
    # 
    # for(i in 1:nrow(maskedMnh)) {
    #   for(j in 1:ncol(maskedMnh)) {
    #     if(containmentMatrix[i,j] == 1){
    #       maskedMnh[i,j] = 1
    #     }
    #   }
    # }
    
    
    #==========================
    #hierarchical clustering  |
    #==========================
    
    #hc1 <- hclust(as.dist(maskedMnh), method = 'average')
    
    # cut
    #ct1.1 <- cutree(hc1, h=0.00)
    #ct1.2 <- cutree(hc1, h=0.10)
    #ct1.3 <- cutree(hc1, h=0.30)
    
    
    #==========================
    #dbscan clustering        |
    #==========================
    
    #View(as.matrix(containmentMatrix))
    #View(as.matrix(maskedMnh))
    
    
    # rename rows and column indexes of the distance matrix by the names from names var
    # Assign names to rows and columns
    rownames(maskedMnh) <- names$V1
    colnames(maskedMnh) <- names$V1
    
    # View(as.matrix(maskedMnh))
    # View(as.matrix(mnh))
    
    
    
    clones_0 <- getClones(as.dist(maskedMnh), 0.00)
    #clones_02 <- getClones(as.dist(maskedMnh), 0.02)
    #clones_03 <- getClones(as.dist(maskedMnh), 0.03)
    #clones_05 <- getClones(as.dist(maskedMnh), 0.05)
    #clones_08 <- getClones(as.dist(maskedMnh), 0.08)
    #clones_10 <- getClones(as.dist(maskedMnh), 0.10)
    #clones_12 <- getClones(as.dist(maskedMnh), 0.12)
    #clones_15 <- getClones(as.dist(maskedMnh), 0.15)
    #clones_20 <- getClones(as.dist(maskedMnh), 0.20)
    #clones_25 <- getClones(as.dist(maskedMnh), 0.25)
    clones_30 <- getClones(as.dist(maskedMnh), 0.30)
    #clones_35 <- getClones(as.dist(maskedMnh), 0.35)
    #clones_40 <- getClones(as.dist(maskedMnh), 0.40)
    #clones_45 <- getClones(as.dist(maskedMnh), 0.45)
    #clones_50 <- getClones(as.dist(maskedMnh), 0.50)
    #clones_55 <- getClones(as.dist(maskedMnh), 0.55)
    #clones_60 <- getClones(as.dist(maskedMnh), 0.60)
    
    # to get samples:
    #df <- as.data.frame(clones1)
    # set.seed(2)
    #clones1_sample <- df[sample(nrow(df), size = 10), ]
    
    # set difference for data frames
    # clones2_subset <- subset(clones2, !(clones2$x %in% clones1$x))
    # clones3_subset <- subset(clones3, !(clones3$x %in% clones2$x) & !(clones3$x %in% clones1$x))
    
    # View(as.matrix(mnh))
    
    # View(clones1)
    # View(clones2)
    # View(clones3)
    
    #View(clones_0)
    #View(clones_02)
    #View(clones_03)
    #View(clones_05)
    #View(clones_08)
    #View(clones_12)
    #View(clones_10)
    #View(clones_15)
    #View(clones_20)
    #View(clones_25)
    #View(clones_30)
    #View(clones_35)
    #View(clones_40)
    #View(clones_45)
    #View(clones_50)
    # View(clones_55)
    #View(clones_60)
    
    
    dir.create(file.path(clones_dir, clusterLabel))
    setwd(file.path(clones_dir, clusterLabel))
    
    th_0 <- paste(clones_dir, clusterLabel, "\\", "threshold_0_Clones.csv", sep = "")
    #th_0 <- paste("d:\\temp\\clones\\1\\", "threshold_0_Clones.csv", sep = "")
    write.csv(clones_0[, 2], th_0)
    
    th_30 <- paste(clones_dir, clusterLabel, "\\", "threshold_30_Clones.csv", sep = "")
    #th_30 <- paste("d:\\temp\\clones\\1\\", "threshold_30_Clones.csv", sep = "")
    write.csv(clones_30[, 2], th_30)
    
    # Add names as the first row (header)
    row.names(sim_matrix) <- names$V1
    # Add names as col names starting from the second column
    # colnames(sim_matrix)[2:ncol(sim_matrix)] <- names$V1
    sim_matrix <- rbind(names$V1, sim_matrix)
    
    # Add names as the first row (header)
    # row.names(sim_matrix) <- names$V1
    
    # Add names as col names starting from the second column
    # colnames(sim_matrix) <- c("", names$V1)
    
    # write sim matrix to file
    # Remove the first row and column of the simMatrix
    # sim_matrix <- as.matrix(sim_matrix)
    # sim_matrix <- sim_matrix[-1, -1, drop = FALSE]
    
    simMatrixFile <- paste(clones_dir, clusterLabel, "/", "simMatrix.csv", sep = "")
    write.table(sim_matrix, simMatrixFile, sep = ",", row.names = TRUE, col.names = FALSE)
    
    
    
    
    
    
    # db <- dbscan(as.dist(mnh), eps = 0.10, minPts = 2)
    
    # dbscan::kNNdistplot(as.dist(mnh), k = 5)
    # abline(h = 0.15, lty = 2)
    
    # Plot DBSCAN results
    # hullplot(x, db, main = "DBSCAN")
    
    print(paste("wrote results for cluster label", clusterLabel, sep = " "))
    print("=======================================")
  
  }, error=function(e){
    #cat("ERROR :",conditionMessage(e), "\n")
    write(c("error in ", clusterLabel, conditionMessage(e)),logPath,append=TRUE, sep = "\n")
    skip_to_next <<- TRUE
  })
  
  if(skip_to_next) { next }
  
  write(c("wrote results for cluster label ", clusterLabel),logPath,append=TRUE, sep = "\n")
}  

print("Done!")

close(fileConnection)


