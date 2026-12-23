"""Writes TestNG results to the GitHub job summary and lists the failures."""
import os
import xml.etree.ElementTree as ET
from pathlib import Path

report = Path("target/surefire-reports/testng-results.xml")
if not report.exists():
    raise SystemExit("No test report found")

root = ET.parse(report).getroot()
count = {k: root.get(k, "0") for k in ("passed", "failed", "skipped")}
failures = [
    (m.findtext("exception/message") or "No message").strip().splitlines()[0][:220]
    for m in root.iter("test-method")
    if m.get("status") == "FAIL" and m.get("is-config") != "true"
]

text = "Passed: {passed}, failed: {failed}, skipped: {skipped}".format(**count)
print(f"::notice title=Test results::{text}")
if failures:
    print("::error title=Failed tests::" + "%0A".join(f.replace("%", "%25") for f in failures))

with open(os.environ["GITHUB_STEP_SUMMARY"], "a", encoding="utf-8") as summary:
    summary.write(f"### Test results\n\n{text}\n\n")
    summary.writelines(f"- {f}\n" for f in failures)
