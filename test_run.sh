#!/bin/bash

echo "🎲 Testing Snake and Ladder Game Implementation"
echo "=============================================="

# Create output directory
mkdir -p out

# Compile all Java files
echo "📦 Compiling Java files..."
find src -name "*.java" -print0 | xargs -0 javac -d out -cp out

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    
    echo ""
    echo "🎮 Running Snake and Ladder Game..."
    echo "=================================="
    
    # Run the application
    java -cp out com.snakeladder.SnakeLadderApplication
    
    echo ""
    echo "🏁 Game execution completed!"
else
    echo "❌ Compilation failed!"
    echo "Please check the Java files for syntax errors."
fi
