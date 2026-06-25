(1) generate domain_tool.txt as below
model#domains#tools
input:
from EXPERIMENT2\3.model_characterization\domain classification, use
	-modelsWithDomain.txt
	-modelsWithUnknownDomain.txt
using WhichToolUsedForModeling.java, generate 
	-model_toolList.txt

(2) generate tools_domains_matrix.csv with tools as rows and cols as domains.

(3) do plotting

Note:
below is the list of top-3 tools for top-5 domains:
machine learning: camunda, drools, activiti
traditional software: activiti, camunda, bpmn.io
business services: activiti, drools, camunda
sales: camunda, bpmn.io, activiti
financial services: drools, sap, activiti