# install-java.ps1
# Run PowerShell as Administrator

# 1. Define variables
$jdkVersion = "21"   # Change if you want a different version
$downloadUrl = "https://github.com/adoptium/temurin${jdkVersion}-binaries/releases/latest/download/OpenJDK${jdkVersion}U-jdk_x64_windows_hotspot.msi"
$installerPath = "$env:TEMP\openjdk.msi"
$javaInstallDir = "C:\Java\jdk-$jdkVersion"

Write-Host "Downloading OpenJDK $jdkVersion..."
Invoke-WebRequest -Uri $downloadUrl -OutFile $installerPath

# 2. Install JDK silently
Write-Host "Installing JDK..."
Start-Process msiexec.exe -Wait -ArgumentList "/i `"$installerPath`" INSTALLDIR=`"$javaInstallDir`" /qn"

# 3. Set JAVA_HOME system environment variable
Write-Host "Setting JAVA_HOME..."
[System.Environment]::SetEnvironmentVariable("JAVA_HOME", $javaInstallDir, "Machine")

# 4. Add JAVA_HOME\bin to system PATH
$oldPath = [System.Environment]::GetEnvironmentVariable("Path", "Machine")
if ($oldPath -notlike "*%JAVA_HOME%\bin*") {
    $newPath = "$oldPath;%JAVA_HOME%\bin"
    [System.Environment]::SetEnvironmentVariable("Path", $newPath, "Machine")
}

Write-Host "Java installation complete!"
Write-Host "Please restart your terminal or run 'refreshenv' to use Java immediately."
