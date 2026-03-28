$ErrorActionPreference = "Stop"

$jdkHome = "C:\Program Files\Microsoft\jdk-17.0.18.8-hotspot"
$env:JAVA_HOME = $jdkHome
$env:Path = "$jdkHome\bin;$env:Path"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectRoot

& "C:\Users\gabri\Desktop\EBAC_Beck_end\modulo33\apache-maven-3.9.14\bin\mvn.cmd" "-Dmaven.repo.local=C:\Users\gabri\Desktop\EBAC_Beck_end\modulo38\.m2-vendas" "-DskipTests" "clean" "package"
