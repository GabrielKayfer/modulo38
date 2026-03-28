$ErrorActionPreference = "Stop"

$jdkHome = "C:\Program Files\Microsoft\jdk-17.0.18.8-hotspot"
$env:JAVA_HOME = $jdkHome
$env:Path = "$jdkHome\bin;$env:Path"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectRoot

& ".\target\server\bin\standalone.bat" "-c" "standalone.xml"
