"""Run every SOLID demo so the whole POC can be verified with one command."""

import pathlib
import runpy

ROOT = pathlib.Path(__file__).parent
DEMOS = [
    "single_responsibility/bad.py",
    "single_responsibility/good.py",
    "open_closed/bad.py",
    "open_closed/good.py",
    "liskov_substitution/bad.py",
    "liskov_substitution/good.py",
    "interface_segregation/bad.py",
    "interface_segregation/good.py",
    "dependency_inversion/bad.py",
    "dependency_inversion/good.py",
]

for demo in DEMOS:
    print(f"\n{'=' * 12} {demo} {'=' * 12}")
    runpy.run_path(str(ROOT / demo), run_name="__main__")
