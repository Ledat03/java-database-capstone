#!/usr/bin/env python3
"""Run after pushing to your public repo, with GitHub CLI authenticated."""
from pathlib import Path
import re, subprocess
content = Path("user_stories.md").read_text()
for title, body in re.findall(r"^### (.+)\n\n(.*?)(?=^### |^## |\Z)", content, re.M | re.S):
    subprocess.run(["gh", "issue", "create", "--title", title, "--body", body.strip()], check=True)
