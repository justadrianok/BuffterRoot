# Quest Modding — ADB wireless pairing helper
# Run in Windows PowerShell after installing Android SDK Platform-Tools.
$ErrorActionPreference = "Stop"

function Read-Endpoint([string]$Prompt) {
    while ($true) {
        $value = (Read-Host $Prompt).Trim()
        if ($value -match '^[A-Za-z0-9.\-]+:\d{1,5}$') {
            $port = [int]($value.Split(':')[-1])
            if ($port -ge 1 -and $port -le 65535) { return $value }
        }
        Write-Host "Enter an address in IP:PORT format, for example 192.168.1.25:37123." -ForegroundColor Yellow
    }
}

Write-Host ""
Write-Host "QUEST MODDING — ADB WIRELESS PAIRING" -ForegroundColor Cyan
Write-Host "This pairs ADB only. It does not root the headset or change firmware."
Write-Host "Only Quest 2, Quest 3, and Quest 3S will be accepted."
Write-Host ""

$adb = Get-Command adb -ErrorAction SilentlyContinue
if (-not $adb) {
    Write-Host "ADB was not found. Install Android SDK Platform-Tools and add its folder to PATH." -ForegroundColor Red
    Write-Host "Official download: https://developer.android.com/tools/releases/platform-tools"
    Read-Host "Press Enter to close"
    exit 1
}

$pairEndpoint = Read-Endpoint "Enter the IP address and PAIRING port shown under Wireless debugging > Pair device with pairing code"
$pairCode = (Read-Host "Enter the 6-digit pairing code").Trim()
if ($pairCode -notmatch '^\d{6}$') {
    Write-Host "The pairing code must contain exactly 6 digits." -ForegroundColor Red
    Read-Host "Press Enter to close"
    exit 1
}

Write-Host ""
Write-Host "Pairing with $pairEndpoint ..." -ForegroundColor Cyan
& $adb.Source pair $pairEndpoint $pairCode
if ($LASTEXITCODE -ne 0) {
    Write-Host "ADB pairing failed. Check that the code and pairing port are current and that both devices are on the same Wi-Fi network." -ForegroundColor Red
    Read-Host "Press Enter to close"
    exit 1
}

Write-Host ""
$connectEndpoint = Read-Endpoint "Enter the headset IP address and CONNECT port shown on the main Wireless debugging screen"
Write-Host "Connecting to $connectEndpoint ..." -ForegroundColor Cyan
& $adb.Source connect $connectEndpoint
if ($LASTEXITCODE -ne 0) {
    Write-Host "ADB connect command failed." -ForegroundColor Red
    Read-Host "Press Enter to close"
    exit 1
}

Write-Host ""
$deviceList = & $adb.Source devices
$connected = $false
foreach ($line in $deviceList) {
    if ($line -match ('^' + [regex]::Escape($connectEndpoint) + '\s+device(?:\s|$)')) {
        $connected = $true
        break
    }
}

if (-not $connected) {
    Write-Host "ADB pairing completed, but this endpoint is not listed as connected." -ForegroundColor Yellow
    & $adb.Source devices -l
    Read-Host "Press Enter to close"
    exit 1
}

# Confirm the connected endpoint is actually a supported Meta Quest headset.
$deviceCode = (& $adb.Source -s $connectEndpoint shell getprop ro.product.device 2>$null | Select-Object -First 1).Trim()
$model = (& $adb.Source -s $connectEndpoint shell getprop ro.product.model 2>$null | Select-Object -First 1).Trim()
$brand = (& $adb.Source -s $connectEndpoint shell getprop ro.product.brand 2>$null | Select-Object -First 1).Trim()

Write-Host "Detected device: $brand $model ($deviceCode)"
switch ($deviceCode.ToLowerInvariant()) {
    "hollywood" { $questName = "Meta Quest 2" }
    "eureka"    { $questName = "Meta Quest 3" }
    "panther"   { $questName = "Meta Quest 3S" }
    default {
        Write-Host "STOP: This does not identify as a supported Quest 2, Quest 3, or Quest 3S." -ForegroundColor Red
        Write-Host "Disconnecting this ADB endpoint so the helper does not treat another device as your headset."
        & $adb.Source disconnect $connectEndpoint
        Read-Host "Press Enter to close"
        exit 1
    }
}

Write-Host ""
Write-Host "SUCCESS: Connected to $questName." -ForegroundColor Green
Write-Host "ADB pairing does not grant root access. Root must be verified separately."
Write-Host ""
Read-Host "Press Enter to close"
