$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $PSScriptRoot
$serverRoot = Join-Path $projectRoot "target\server"
$standalonePath = Join-Path $serverRoot "standalone\configuration\standalone.xml"
$moduleDir = Join-Path $serverRoot "modules\org\postgresql\main"
$jarSource = Join-Path $projectRoot "..\.m2-vendas\org\postgresql\postgresql\42.7.7\postgresql-42.7.7.jar"
$moduleXmlPath = Join-Path $moduleDir "module.xml"

if (!(Test-Path $standalonePath)) {
	throw "standalone.xml nao encontrado em $standalonePath"
}

if (!(Test-Path $jarSource)) {
	throw "Driver PostgreSQL nao encontrado em $jarSource"
}

New-Item -ItemType Directory -Force -Path $moduleDir | Out-Null
Copy-Item -Force $jarSource (Join-Path $moduleDir "postgresql-42.7.7.jar")

$moduleXml = @'
<?xml version="1.0" encoding="UTF-8"?>
<module xmlns="urn:jboss:module:1.1" name="org.postgresql">
    <resources>
        <resource-root path="postgresql-42.7.7.jar"/>
    </resources>
    <dependencies>
        <module name="javax.api"/>
        <module name="javax.transaction.api"/>
    </dependencies>
</module>
'@
Set-Content -Path $moduleXmlPath -Value $moduleXml -Encoding UTF8

$standaloneXml = Get-Content -Path $standalonePath -Raw

if ($standaloneXml -notmatch 'java:/PostGreDS') {
	$datasourceBlock = @'
                <datasource jndi-name="java:/PostGreDS" pool-name="PostgrePool">
                    <connection-url>jdbc:postgresql://localhost:5432/vendas_online</connection-url>
                    <driver>postgres</driver>
                    <security>
                        <user-name>postgres</user-name>
                        <password>Juvenila@1502</password>
                    </security>
                </datasource>
'@
	$standaloneXml = $standaloneXml -replace '(?s)(<datasources>\s*<datasource.*?</datasource>)', "`$1`r`n$datasourceBlock"
}

if ($standaloneXml -notmatch 'driver name="postgres"') {
	$driverBlock = @'
                <driver name="postgres" module="org.postgresql">
                    <driver-class>org.postgresql.Driver</driver-class>
                </driver>
'@
	$standaloneXml = $standaloneXml -replace '(?s)(</drivers>\s*</datasources>)', "$driverBlock`r`n                </drivers>`r`n            </datasources>"
}

if ($standaloneXml -match 'datasource="java:jboss/datasources/ExampleDS"') {
	$standaloneXml = $standaloneXml -replace 'datasource="java:jboss/datasources/ExampleDS"', 'datasource="java:/PostGreDS"'
}

$standaloneXml = $standaloneXml -replace 'jboss.management.http.port:9990', 'jboss.management.http.port:9991'
$standaloneXml = $standaloneXml -replace 'jboss.http.port:8080', 'jboss.http.port:8081'
$standaloneXml = $standaloneXml -replace 'jboss.https.port:8443', 'jboss.https.port:8444'

Set-Content -Path $standalonePath -Value $standaloneXml -Encoding UTF8

Write-Host "WildFly 25 do CarrosOnline configurado em $serverRoot"
