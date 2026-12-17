param(
    [Parameter(Mandatory)][ValidateSet('v1','v2','bad')][string]$Candidate,
    [ValidateSet('v1','v2')][string]$Previous = 'v1'
)
$ErrorActionPreference = 'Stop'
function Start-LabBuild([string]$Build) {
    $env:LAB_BUILD = $Build
    docker compose -p vnpt-release-lab up -d --force-recreate web
    if ($LASTEXITCODE -ne 0) { throw "Compose failed for $Build" }
    for ($i = 0; $i -lt 10; $i++) {
        $reply = curl.exe -fs --max-time 2 http://127.0.0.1:18088/
        if ($LASTEXITCODE -eq 0 -and "$reply" -ceq "ready $Build") { return }
        Start-Sleep -Milliseconds 500
    }
    throw "Smoke check failed for $Build"
}

$oldValue = $env:LAB_BUILD
Push-Location $PSScriptRoot
try {
    foreach ($item in @($Candidate, $Previous)) {
        if (!(Test-Path -LiteralPath "./$item.html" -PathType Leaf)) { throw "Missing $item" }
    }
    try {
        Start-LabBuild $Candidate
        Write-Host "Accepted $Candidate"
    } catch {
        Write-Warning "$_"
        Start-LabBuild $Previous
        throw "Rejected $Candidate. Restored $Previous."
    }
} finally {
    $env:LAB_BUILD = $oldValue
    Pop-Location
}
