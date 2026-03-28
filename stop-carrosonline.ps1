$ErrorActionPreference = "Stop"

$ports = 8081, 8444, 9991
$connections = Get-NetTCPConnection -LocalPort $ports -ErrorAction SilentlyContinue |
	Select-Object -ExpandProperty OwningProcess -Unique

foreach ($processId in $connections) {
	Stop-Process -Id $processId -Force -ErrorAction SilentlyContinue
}
