@REM ----------------------------------------------------------------------------
@REM Maven Start Up Batch script (Maven Wrapper)
@REM
@REM Required ENV vars:
@REM   JAVA_HOME - location of a JDK home dir
@REM ----------------------------------------------------------------------------
@echo off
setlocal

set MAVEN_WRAPPER_JAR="%~dp0.mvn\wrapper\maven-wrapper.jar"
set MAVEN_WRAPPER_PROPERTIES="%~dp0.mvn\wrapper\maven-wrapper.properties"

@REM Detect the Java command to use
if defined JAVA_HOME (
    set JAVACMD="%JAVA_HOME%\bin\java.exe"
) else (
    set JAVACMD=java
)

@REM Download wrapper jar if missing
if not exist %MAVEN_WRAPPER_JAR% (
    %JAVACMD% -classpath %CLASSPATH% ^
        "-Dmaven.multiModuleProjectDirectory=%~dp0" ^
        "-Dmaven.wrapper.launcher.source=download" ^
        org.apache.maven.wrapper.MavenWrapperMain %*
    goto end
)

%JAVACMD% ^
  -classpath %MAVEN_WRAPPER_JAR% ^
  "-Dmaven.multiModuleProjectDirectory=%~dp0" ^
  org.apache.maven.wrapper.MavenWrapperMain %*

:end
endlocal
