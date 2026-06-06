# Windows Setup Guide

## Prerequisites Installation

### 1. Install Java 17

**Option A: Using Chocolatey (if installed)**
```powershell
choco install openjdk17
```

**Option B: Manual Installation**
1. Download from: https://adoptium.net/temurin/releases/?version=17
2. Run the installer
3. Accept default installation path

**Verify Installation**
```powershell
java -version
javac -version
```
Should show: `openjdk version "17.x.x"`

### 2. Install Maven

**Option A: Using Chocolatey**
```powershell
choco install maven
```

**Option B: Manual Installation**
1. Download from: https://maven.apache.org/download.cgi (Binary zip archive)
2. Extract to: `C:\apache-maven-3.9.x`
3. Add to System Environment Variables:
   - Variable Name: `MAVEN_HOME`
   - Variable Value: `C:\apache-maven-3.9.x`
4. Add to PATH:
   - Variable Name: `PATH`
   - Append: `;%MAVEN_HOME%\bin`

**Verify Installation** (restart PowerShell after updating PATH)
```powershell
mvn -version
```
Should show Maven version

### 3. Install Node.js

**Option A: Using Chocolatey**
```powershell
choco install nodejs
```

**Option B: Manual Installation**
1. Download from: https://nodejs.org/ (LTS version)
2. Run the installer
3. Accept default settings

**Verify Installation**
```powershell
node --version
npm --version
```
Should show: `v18.x.x` or higher for Node, `v9.x.x` or higher for npm

## Environment Setup

### Set System Environment Variables

1. **Open System Environment Variables**:
   - Press `Windows + X` → System
   - Click "Advanced system settings"
   - Click "Environment Variables" button
   - Under "User variables" and "System variables"

2. **Add/Update variables**:

| Variable | Value | Example |
|----------|-------|---------|
| `JAVA_HOME` | JDK installation path | `C:\Program Files\Eclipse Adoptium\jdk-17.0.x\` |
| `MAVEN_HOME` | Maven installation path | `C:\apache-maven-3.9.x` |
| `PATH` | Append Java and Maven bin paths | `%JAVA_HOME%\bin;%MAVEN_HOME%\bin` |

3. **Restart PowerShell/Command Prompt** after making changes

## Quick Setup Script

Run this PowerShell script to setup everything:

```powershell
# Check if Chocolatey is installed
if (Get-Command choco -ErrorAction SilentlyContinue) {
    Write-Host "Chocolatey found. Installing tools..."
    choco install openjdk17 -y
    choco install maven -y
    choco install nodejs -y
} else {
    Write-Host "Chocolatey not found. Please install tools manually:"
    Write-Host "1. Java 17: https://adoptium.net/"
    Write-Host "2. Maven: https://maven.apache.org/"
    Write-Host "3. Node.js: https://nodejs.org/"
}

# Verify installations
Write-Host "Verifying installations..."
java -version
mvn -version
node --version
npm --version
```

## Verify All Prerequisites

```powershell
# Test all installations
Write-Host "Java version:"
java -version

Write-Host "`nJavaC version:"
javac -version

Write-Host "`nMaven version:"
mvn -version

Write-Host "`nNode version:"
node --version

Write-Host "`nNPM version:"
npm --version
```

All should show appropriate versions without errors.

## Start Development

Once all prerequisites are installed:

### Terminal 1 (Backend)
```powershell
cd 'c:\JAVA BEST PRACTICE\test\fullstack-project\backend'
mvn clean install
mvn spring-boot:run
```

### Terminal 2 (Frontend)
```powershell
cd 'c:\JAVA BEST PRACTICE\test\fullstack-project\frontend'
npm install
npm run dev
```

### Open Browser
```
http://localhost:5173
```

## Troubleshooting Windows

### Maven command not recognized
1. Verify Maven is installed: `mvn -version`
2. Add Maven bin to PATH:
   - Open System Environment Variables
   - Find PATH variable
   - Add: `C:\apache-maven-3.9.x\bin`
3. Restart PowerShell

### Port 8080 or 5173 already in use
**Find and kill process on Windows:**
```powershell
# Find process on port 8080
netstat -ano | findstr :8080

# Kill process (replace PID with actual process ID)
taskkill /PID <PID> /F
```

### Java version mismatch
Ensure Java 17 is being used:
```powershell
# Check current Java
java -version

# Set JAVA_HOME if needed
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.x\"
```

### npm install fails
```powershell
# Clear npm cache
npm cache clean --force

# Delete node_modules and package-lock.json
Remove-Item node_modules -Recurse -Force
Remove-Item package-lock.json -Force

# Reinstall
npm install
```

### Git credentials issues
If behind corporate firewall:
```powershell
# Configure git
git config --global http.sslVerify false
npm config set strict-ssl false
```

## Performance Tips

- Keep both services (backend and frontend) in separate terminals
- Close unused applications to free RAM
- Use PowerShell 7+ for better performance
- VSCode is recommended for development

## Next Steps

1. Follow QUICKSTART.md for basic usage
2. Check README.md for detailed documentation
3. Explore the code structure
4. Modify components as needed

**Everything should now be ready for development!** 🎉
