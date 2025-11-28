# Setup script to prepare dev environment for this project (Windows PowerShell)
# - Installs Node.js LTS via winget (if available)
# - Checks for JDK 21 and prompts user to install if missing
# - Runs npm install in frontend/services
# - Runs mvn -DskipTests package to verify build (requires Maven installed)

Write-Host "=== Setup dev environment for TercerEntregaArquitecturaOnion ==="

function Ensure-CommandExists {
    param(
        [string]$cmd,
        [string]$installHint
    )
    $exists = Get-Command $cmd -ErrorAction SilentlyContinue
    if (-not $exists) {
        Write-Host "Command '$cmd' not found. $installHint"
        return $false
    }
    return $true
}

# Install Node via winget if possible
if (-not (Ensure-CommandExists -cmd "node" -installHint "Please install Node.js from https://nodejs.org")) {
    if (Get-Command winget -ErrorAction SilentlyContinue) {
        Write-Host "Installing Node.js LTS via winget..."
        winget install --id OpenJS.NodeJS.LTS -e --accept-package-agreements --accept-source-agreements
        Write-Host "Installed Node.js (if winget succeeded). Please restart PowerShell and re-run this script if necessary."
    } else {
        Write-Host "winget not available. Please install Node.js LTS from https://nodejs.org and re-run this script."
    }
}

# Check npm availability
if (-not (Ensure-CommandExists -cmd "npm" -installHint "Install Node.js to get npm.")) {
    Write-Host "npm not available. Exiting."
    exit 1
}

# Check Java
$javaOk = $false
try {
    $jv = & java -version 2>&1
    if ($jv -match 'version "(\d+)(\.|\d*)') {
        $major = [int]$Matches[1]
        Write-Host "Java version detected: $major"
        if ($major -ge 21) { $javaOk = $true }
    }
} catch {
    Write-Host "Java not found or error detecting version."
}
if (-not $javaOk) {
    Write-Host "Please install JDK 21 (or later) from https://adoptium.net or https://jdk.java.net/21 and ensure 'java' is in PATH."
}

# Run npm install in frontend/services
$frontendPath = Join-Path $PSScriptRoot "frontend\services"
if (Test-Path $frontendPath) {
    Push-Location $frontendPath
    Write-Host "Running npm install in $frontendPath ..."
    npm install
    Pop-Location
} else {
    Write-Host "Frontend services folder not found at $frontendPath"
}

# Run mvn package (skip tests)
if (Ensure-CommandExists -cmd "mvn" -installHint "Install Maven and ensure 'mvn' is in PATH.") {
    Write-Host "Running mvn -DskipTests package at repository root..."
    mvn -DskipTests package
} else {
    Write-Host "Maven not found. Please install Maven if you want to build the Java project." 
}

Write-Host "=== Setup script finished ==="
