#!/bin/bash

# Java code runner script
# Usage: ./run.sh ClassName.java
# or: ./run.sh (compiles and runs the file in the current directory if only one .java file exists)

if [ -z "$1" ]; then
    echo "Usage: ./run.sh ClassName.java"
    exit 1
fi

FILE="$1"

# Check if file exists
if [ ! -f "$FILE" ]; then
    echo "Error: File '$FILE' not found"
    exit 1
fi

# Extract just the class name (filename without .java)
CLASSNAME="${FILE##*/}"
CLASSNAME="${CLASSNAME%.java}"

# Get the directory where the file is
DIR="$(cd "$(dirname "$FILE")" && pwd)"

echo "Compiling: $FILE"
javac "$FILE" || exit 1

echo "Running: $CLASSNAME"
cd "$DIR"
java "$CLASSNAME"
