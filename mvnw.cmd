@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF)
@REM Maven start up batch script for Windows
@REM ----------------------------------------------------------------------------

@IF "%__MVNW_ARG0_NAME__%"=="" (SET __MVNW_ARG0_NAME__=%~nx0)
@SET __MVNW_CMD__=
@SET __MVNW_ERROR__=
@SET __MVNW_PSMODULEP_SAVE=%PSModulePath%
@SET PSModulePath=

@FOR /F "usebackq tokens=1* delims==" %%A IN (`powershell -noprofile "& {$scriptDir='%~dp0'; $wrapperJar=$scriptDir+'.mvn\wrapper\maven-wrapper.jar'; $wrapperUrl='https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar'; $wrapperProp=$scriptDir+'.mvn\wrapper\maven-wrapper.properties'; if(Test-Path $wrapperProp){$props=Get-Content $wrapperProp; foreach($l in $props){if($l -match 'wrapperUrl=(.+)'){$wrapperUrl=$Matches[1]}}}; if(!(Test-Path $wrapperJar)){$cl=New-Object System.Net.WebClient; $cl.DownloadFile($wrapperUrl,$wrapperJar)}; Write-Output 'MVNW_CMD=java -cp \"'+$wrapperJar+'\" org.apache.maven.wrapper.MavenWrapperMain'}"`) DO @SET %__MVNW_CMD__%%__MVNW_ERROR__%=%%A %%B

@SET PSModulePath=%__MVNW_PSMODULEP_SAVE%
@SET __MVNW_PSMODULEP_SAVE=

@IF NOT "%__MVNW_CMD__%"=="" (%__MVNW_CMD__% %*)
@IF "%__MVNW_CMD__%"=="" (
  @ECHO Unable to initialize Maven Wrapper
  @ECHO Trying direct Java download approach...
  
  @SET "MVNW_DIST_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip"
  @SET "MVNW_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6"
  
  @IF NOT EXIST "%MVNW_HOME%\bin\mvn.cmd" (
    @ECHO Downloading Maven 3.9.6...
    @powershell -noprofile -command "& { $ProgressPreference='SilentlyContinue'; $zip='%TEMP%\maven.zip'; Invoke-WebRequest '%MVNW_DIST_URL%' -OutFile $zip; Expand-Archive $zip '%USERPROFILE%\.m2\wrapper\dists' -Force; Remove-Item $zip }"
  )
  
  @IF EXIST "%MVNW_HOME%\bin\mvn.cmd" (
    @"%MVNW_HOME%\bin\mvn.cmd" %*
  ) ELSE (
    @ECHO Failed to download Maven. Please install Maven manually.
    @EXIT /B 1
  )
)
