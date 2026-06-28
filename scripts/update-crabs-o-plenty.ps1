# ============================================================================
#  Crabs o' Plenty - one-click updater (Windows)
#
#  Downloads the latest Crabs o' Plenty release jar (from GitHub Releases) and
#  the matching Fabric API jar (from Modrinth), and drops them into the
#  Minecraft mods folder - replacing any older copies.
#
#  Run it by double-clicking update-crabs-o-plenty.bat (keep both files together).
# ============================================================================

# ---- EDIT THESE IF NEEDED --------------------------------------------------

# Your GitHub repository that publishes the releases, as "owner/name".
$Repo = "REPLACE_ME/crabmod"

# Minecraft version this mod targets (used to pick the right Fabric API).
$MinecraftVersion = "26.2"

# Where mods go. Default is the normal Minecraft launcher location.
#   Prism Launcher users: in Prism click your instance -> Edit -> Mods ->
#   "View Folder", copy that path, and paste it here in quotes, e.g.:
#   $ModsFolder = "$env:APPDATA\PrismLauncher\instances\Crabs\minecraft\mods"
$ModsFolder = "$env:APPDATA\.minecraft\mods"

# ---------------------------------------------------------------------------

$ErrorActionPreference = "Stop"
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
$ProgressPreference = "SilentlyContinue"   # makes downloads much faster on Windows PowerShell
$headers = @{ "User-Agent" = "crabs-o-plenty-updater" }

function Stop-WithMessage($message) {
    Write-Host ""
    Write-Host "ERROR: $message" -ForegroundColor Red
    Write-Host ""
    Read-Host "Press Enter to close"
    exit 1
}

Write-Host "=== Crabs o' Plenty updater ===" -ForegroundColor Cyan
Write-Host "Mods folder: $ModsFolder"

if ($Repo -like "REPLACE_ME*") {
    Stop-WithMessage "Open update-crabs-o-plenty.ps1 and set `$Repo to your GitHub 'owner/name'."
}

if (-not (Test-Path $ModsFolder)) {
    Write-Host "Mods folder doesn't exist yet - creating it."
    New-Item -ItemType Directory -Path $ModsFolder -Force | Out-Null
}

# 1) Latest Crabs o' Plenty release from GitHub
Write-Host ""
Write-Host "Finding the latest Crabs o' Plenty release..."
try {
    $release = Invoke-RestMethod -Uri "https://api.github.com/repos/$Repo/releases/latest" -Headers $headers
} catch {
    Stop-WithMessage "Couldn't get the latest release for '$Repo'. Make sure the repo is public and has at least one release. ($($_.Exception.Message))"
}
$modAsset = $release.assets |
    Where-Object { $_.name -like "*.jar" -and $_.name -notlike "*-sources*" } |
    Select-Object -First 1
if (-not $modAsset) {
    Stop-WithMessage "Release '$($release.tag_name)' has no mod .jar attached."
}
Write-Host "  -> $($modAsset.name)  (release $($release.tag_name))"

# 2) Matching Fabric API from Modrinth
Write-Host "Finding Fabric API for Minecraft $MinecraftVersion..."
$mrUrl = "https://api.modrinth.com/v2/project/fabric-api/version?game_versions=%5B%22$MinecraftVersion%22%5D&loaders=%5B%22fabric%22%5D"
try {
    $versions = Invoke-RestMethod -Uri $mrUrl -Headers $headers
} catch {
    Stop-WithMessage "Couldn't reach Modrinth for Fabric API. ($($_.Exception.Message))"
}
if (-not $versions -or @($versions).Count -eq 0) {
    Stop-WithMessage "No Fabric API build found for Minecraft $MinecraftVersion."
}
$latest = $versions | Sort-Object -Property date_published -Descending | Select-Object -First 1
$fabricFile = $latest.files | Where-Object { $_.primary } | Select-Object -First 1
if (-not $fabricFile) { $fabricFile = $latest.files | Select-Object -First 1 }
Write-Host "  -> $($fabricFile.filename)"

# 3) Remove old copies so the game doesn't see two versions of the same mod
Write-Host ""
Write-Host "Removing old versions (if any)..."
Get-ChildItem $ModsFolder -Filter "crabs-o-plenty*.jar" -ErrorAction SilentlyContinue | Remove-Item -Force
Get-ChildItem $ModsFolder -Filter "fabric-api*.jar"      -ErrorAction SilentlyContinue | Remove-Item -Force

# 4) Download the fresh jars
Write-Host "Downloading $($modAsset.name)..."
Invoke-WebRequest -Uri $modAsset.browser_download_url -OutFile (Join-Path $ModsFolder $modAsset.name) -Headers $headers
Write-Host "Downloading $($fabricFile.filename)..."
Invoke-WebRequest -Uri $fabricFile.url -OutFile (Join-Path $ModsFolder $fabricFile.filename) -Headers $headers

Write-Host ""
Write-Host "Done! Updated:" -ForegroundColor Green
Write-Host "  $($modAsset.name)"
Write-Host "  $($fabricFile.filename)"
Write-Host ""
Write-Host "Now launch Minecraft with the Fabric $MinecraftVersion profile/instance and enjoy the crabs."
Read-Host "Press Enter to close"
