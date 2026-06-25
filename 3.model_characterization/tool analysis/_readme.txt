(1) run WhichToolUsedForModeling.java
it generates four files:
	-tool counts.txt -> count of occurance of tools in modelset
	-model_toolList.txt -> shows for each model the list of tools found in it
	-unclassifiedModelHeaders.txt ->  includes the header of the models for which no tool name is found
	-tool_modelList.txtx -> for each tool lists all the models in which the tool name was identified
	
WhichToolUsedForModeling.java is used to classify models based on the list of already known tools.

(2) get the list of models covered by top 5 tools (scripts.ipynb)
22169 unique models are covered by top-5 tools.
22169/25866=~0.86

(3) do plotting





Note:
there are also some tool names in model headers that are used for other purposes, like process engines which do not accompany any modeling tool.
http://smartengine.org/schema/process
	-A lightweight business orchestration engine
http://levi.org/bpmn20
	-A Workflow Engine
http://runbpm.org/schema/1.0/bpmn
	-not known
http://dsg.wiai.uniba.de/betsy/bpmn/cancel_Event
	-test suite
http://petals.ow2.org/samples/se-bpmn/vacationProcess
	-Petals ESB is an open-source Enterprise Service Bus 
http://processhub.com/schema/1.0/bpmn
	-not known
http://plg.processmining.it/
	-process mining
http://aist.fh-hagenberg.at/msbpmn
	-model transformation between BPMN 2.0 and HL7® FHIR®
http://creditagency.com/creditCheck
	-not known
http://www.savara.org/policyQuote/PolicyQuoteProcess
	-validation tool
http://jcp.org/en/jsr/detail?id=270
	-not related to process modeling. Java Specification Requests (JSRs)


