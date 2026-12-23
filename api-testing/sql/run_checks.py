"""Runs the SQL checks against an in-memory SQLite database."""
import sqlite3
from pathlib import Path

folder = Path(__file__).parent
db = sqlite3.connect(":memory:")
db.executescript((folder / "setup.sql").read_text(encoding="utf-8"))
for block in (folder / "data_checks.sql").read_text(encoding="utf-8").split("-- CHECK ")[1:]:
    title, query = block.split("\n", 1)
    print(f"CHECK {title}")
    for row in db.execute(query):
        print("   ", row)
