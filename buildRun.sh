#!/bin/zsh
javac -cp .:gson-2.13.1.jar AssemblyTutorial.java &&\
javac -cp .:gson-2.13.1.jar Transcript.java &&\
java -cp .:gson-2.13.1.jar AssemblyTutorial &&\
