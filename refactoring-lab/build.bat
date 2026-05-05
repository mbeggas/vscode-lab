@echo off
REM Compile main source
javac -d bin\main src\main\java\com\example\refactoring\*.java

REM Download JUnit if not exists
if not exist lib (
    mkdir lib
)

if not exist lib\junit-4.13.2.jar (
    powershell -Command "(New-Object Net.WebClient).DownloadFile('https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar', 'lib\junit-4.13.2.jar')"
)

if not exist lib\hamcrest-core-1.3.jar (
    powershell -Command "(New-Object Net.WebClient).DownloadFile('https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar', 'lib\hamcrest-core-1.3.jar')"
)

REM Compile tests
javac -cp bin\main;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar -d bin\test src\test\java\com\example\refactoring\*.java

REM Run tests
java -cp bin\main;bin\test;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore com.example.refactoring.CalculatorTest com.example.refactoring.OrderProcessorTest

pause
