(1) find the models with subprocess -> search for file content of modelset after filtering for keyword "subprocess"
-7331 models found
-8392 subprocesses detected in these models

(2) apply filtering on subprocesses:
	-remove subprocesses with no acitivity element ->  608 subprocesses removed
	-remove non-English subprocesses -> 2244 subprocesses removed
	-remove subprocess whose all activity lebels are <=2 chars -> 869 subprocesses removed
Below file contains activity labels for all subprocesses, one subprocess per line.
If a subprocess is removed, it has a preceding tag on the line.
removedSubprocesses.txt

-> removed subprocesses: 3721

-> 4667 subprocesses left after filtering

(3)  run clone detection in subprocess-level on the obtained models
