# Kütüphane Ödünç Sistemi — Test Çalıştırıcı (Windows PowerShell)
# JUnit jar'ını indirir, derler, testleri çalıştırır.
# Skoru Kaizu'ya gönderen kısım Java tarafindadir (tests/C2WScoreReporter.java) —
# testler bitince otomatik POST eder.

$JunitVersion = "1.10.2"
$JunitJar = "lib/junit-platform-console-standalone-$JunitVersion.jar"
$JunitUrl = "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/$JunitVersion/junit-platform-console-standalone-$JunitVersion.jar"

if (-not (Test-Path $JunitJar)) {
    Write-Host "-> JUnit indiriliyor (~6 MB, tek seferlik)..."
    New-Item -ItemType Directory -Force -Path lib | Out-Null
    Invoke-WebRequest -Uri $JunitUrl -OutFile $JunitJar -UseBasicParsing
}

Write-Host "-> Kaynak ve testler derleniyor..."
if (Test-Path bin) { Remove-Item -Recurse -Force bin }
New-Item -ItemType Directory -Force -Path bin | Out-Null
$srcFiles = Get-ChildItem -Recurse -Filter *.java -Path src,tests | ForEach-Object { $_.FullName }
& javac -d bin -cp $JunitJar $srcFiles
if ($LASTEXITCODE -ne 0) { Write-Host "X Derleme hatasi." -ForegroundColor Red; exit 1 }

# Reporter'in otomatik kaydi icin META-INF/services'i bin'e kopyala
Copy-Item -Recurse -Force tests/META-INF bin/

Write-Host "-> Testler calisiyor..."
Write-Host ""
& java -jar $JunitJar --class-path bin --scan-class-path --details=tree --disable-banner
