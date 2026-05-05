#!/usr/bin/env python3
import subprocess
import sys

result = subprocess.run([sys.executable, "-m", "pip", "install", "gradle-cli"], capture_output=True)
if result.returncode != 0:
    print("Could not install gradle-cli, trying alternative...")
