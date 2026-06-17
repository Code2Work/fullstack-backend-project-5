#!/usr/bin/env bash
# Kütüphane Ödünç Sistemi — Test Çalıştırıcı (Mac / Linux)
# JUnit jar'ını indirir, derler, testleri çalıştırır.
# Skoru Kaizu'ya GÖNDEREN kısım Java tarafındadır (tests/C2WScoreReporter.java) —
# testler bitince otomatik POST eder. Burada ekstra bir şey yapmana gerek yok.

JUNIT_VERSION="1.10.2"
JUNIT_JAR="lib/junit-platform-console-standalone-${JUNIT_VERSION}.jar"
JUNIT_URL="https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/${JUNIT_VERSION}/junit-platform-console-standalone-${JUNIT_VERSION}.jar"

# 1. JUnit JAR yoksa indir
if [ ! -f "$JUNIT_JAR" ]; then
    echo "→ JUnit kütüphanesi indiriliyor (~6 MB, tek seferlik)..."
    mkdir -p lib
    if command -v curl >/dev/null 2>&1; then
        curl -sSL -o "$JUNIT_JAR" "$JUNIT_URL"
    elif command -v wget >/dev/null 2>&1; then
        wget -q -O "$JUNIT_JAR" "$JUNIT_URL"
    else
        echo "❌ curl veya wget bulunamadı. JUnit JAR'ı manuel indir: $JUNIT_URL"
        exit 1
    fi
    echo "✓ JUnit indirildi."
fi

# 2. Derle (src + tests + reporter → bin)
echo "→ Kaynak ve testler derleniyor..."
rm -rf bin
mkdir -p bin
if ! javac -d bin -cp "$JUNIT_JAR" $(find src -name "*.java") $(find tests -name "*.java"); then
    echo "❌ Derleme hatası — yukarıdaki mesajlara bak."
    exit 1
fi

# 3. Reporter'ın otomatik kaydı için META-INF/services'i classpath köküne (bin) kopyala
cp -r tests/META-INF bin/

# 4. Testleri çalıştır — C2WScoreReporter testler bitince skoru otomatik gönderir
echo "→ Testler çalışıyor..."
echo ""
java -jar "$JUNIT_JAR" --class-path bin --scan-class-path --details=tree --disable-banner
