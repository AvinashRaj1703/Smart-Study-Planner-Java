#!/bin/bash
# ==============================================================================
# JDK 21 LTS Installer & Permanent Environment Setup for macOS (Apple Silicon & Intel)
# ==============================================================================

set -e

ARCH=$(uname -m)
if [ "$ARCH" = "arm64" ]; then
    JDK_URL="https://download.visualstudio.microsoft.com/download/pr/e2393a1d-1011-45c9-a507-46b696f6f2a4/b2d69f18bf10f46d04f3da5f273692a8/microsoft-jdk-21.0.6-macos-aarch64.tar.gz"
    JDK_NAME="jdk-21.0.6+7"
else
    JDK_URL="https://download.visualstudio.microsoft.com/download/pr/4996fbcd-caea-4d00-bb62-094191d4e0e6/85be4a9efebbc4097f48039d9aa8c6bd/microsoft-jdk-21.0.6-macos-x64.tar.gz"
    JDK_NAME="jdk-21.0.6+7"
fi

JVM_DIR="$HOME/Library/Java/JavaVirtualMachines"
JDK_TARGET_DIR="$JVM_DIR/$JDK_NAME"
TAR_FILE="/tmp/jdk21_installer.tar.gz"

echo "[1/5] Creating user JavaVirtualMachines directory..."
mkdir -p "$JVM_DIR"

echo "[2/5] Downloading Microsoft OpenJDK 21 LTS for macOS ($ARCH)..."
curl -L -f -o "$TAR_FILE" "$JDK_URL"

echo "[3/5] Extracting OpenJDK 21 into $JVM_DIR..."
rm -rf "$JDK_TARGET_DIR"
tar -xzf "$TAR_FILE" -C "$JVM_DIR/"
rm -f "$TAR_FILE"

echo "[4/5] Removing Gatekeeper quarantine attribute..."
xattr -r -d com.apple.quarantine "$JDK_TARGET_DIR" 2>/dev/null || true

JDK_HOME="$JDK_TARGET_DIR/Contents/Home"

echo "[5/5] Configuring permanent environment variables in ~/.zshrc & ~/.zshenv..."
ZSHRC="$HOME/.zshrc"
ZSHENV="$HOME/.zshenv"

ENV_LINE_1="export JAVA_HOME=\"$JDK_HOME\""
ENV_LINE_2='export PATH="$JAVA_HOME/bin:$PATH"'

# Update ~/.zshrc
touch "$ZSHRC"
sed -i '' '/export JAVA_HOME=/d' "$ZSHRC" 2>/dev/null || true
sed -i '' '/export PATH="\$JAVA_HOME\/bin:\$PATH"/d' "$ZSHRC" 2>/dev/null || true
echo "" >> "$ZSHRC"
echo "# Java JDK Environment" >> "$ZSHRC"
echo "$ENV_LINE_1" >> "$ZSHRC"
echo "$ENV_LINE_2" >> "$ZSHRC"

# Update ~/.zshenv
touch "$ZSHENV"
sed -i '' '/export JAVA_HOME=/d' "$ZSHENV" 2>/dev/null || true
sed -i '' '/export PATH="\$JAVA_HOME\/bin:\$PATH"/d' "$ZSHENV" 2>/dev/null || true
echo "" >> "$ZSHENV"
echo "# Java JDK Environment" >> "$ZSHENV"
echo "$ENV_LINE_1" >> "$ZSHENV"
echo "$ENV_LINE_2" >> "$ZSHENV"

echo ""
echo "=========================================================================="
echo " SUCCESS: OpenJDK 21 LTS installed and configured successfully!"
echo " Location: $JDK_HOME"
echo " Verification:"
"$JDK_HOME/bin/java" -version
"$JDK_HOME/bin/javac" -version
echo "=========================================================================="
