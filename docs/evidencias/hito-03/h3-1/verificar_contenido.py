"""Inspección estática H3.1. No ejecuta Android ni acredita pruebas de dispositivo.

Desde la raíz: python docs/evidencias/hito-03/h3-1/verificar_contenido.py
"""
import hashlib
import json
import re
from datetime import datetime, timezone
from pathlib import Path
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[4]
OUTPUT = Path(__file__).resolve().parent
ASSETS = ROOT / "app/src/main/assets/content"


def read_json(name):
    return json.loads((ASSETS / name).read_text(encoding="utf-8"))


def nonempty(value):
    assert isinstance(value, str) and value.strip(), repr(value)


units = read_json("learning_units.json")["units"]
data = read_json("learning_lessons.json")
lessons, references = data["lessons"], data["references"]
curriculum = read_json("curriculum_units.json")["units"]
assert len(units) == 8
assert len(lessons) == 24
unit_ids = {u["id"] for u in units}
reference_ids = {r["id"] for r in references}
curriculum_ids = {u["id"] for u in curriculum}
assert len(unit_ids) == 8
assert len({l["id"] for l in lessons}) == 24
assert len(reference_ids) == len(references)
for index, unit in enumerate(units, start=1):
    assert unit["number"] == index
    for key in ("id", "title", "introduction", "icon"):
        nonempty(unit[key])
    assert unit["curriculum_ids"] and set(unit["curriculum_ids"]) <= curriculum_ids
    assert unit["objectives"]
    for objective in unit["objectives"]:
        nonempty(objective)
    children = sorted((l for l in lessons if l["unit_id"] == unit["id"]), key=lambda l: l["order"])
    assert [l["order"] for l in children] == [1, 2, 3]
for lesson in lessons:
    assert lesson["unit_id"] in unit_ids
    assert lesson["validation_status"] == "sources_consulted_pending_review"
    for key in ("id", "title", "objective", "introduction", "example", "summary"):
        nonempty(lesson[key])
    for key in ("fundamentals", "key_concepts", "reference_ids"):
        assert lesson[key]
        for value in lesson[key]:
            nonempty(value)
    assert set(lesson["reference_ids"]) <= reference_ids
    assert lesson["sections"]
    for section in lesson["sections"]:
        nonempty(section["title"])
        nonempty(section["text"])
for reference in references:
    for key in ("id", "title", "organization", "url", "consulted_on"):
        nonempty(reference[key])
    assert reference["url"].startswith("https://")

tests = []
for source in sorted((ROOT / "app/src/androidTest").rglob("*Test.java")):
    names = re.findall(r"@Test\s+public\s+void\s+(\w+)\s*\(", source.read_text(encoding="utf-8"))
    tests.append({"file": source.relative_to(ROOT).as_posix(), "count": len(names), "methods": names})
assert sum(t["count"] for t in tests) == 41
assert any("returningToScrolledUnitListRefreshesTheDetachedHeaderTotal" in t["methods"] for t in tests)

xml_files = sorted((ROOT / "app/src/main").rglob("*.xml"))
for source in xml_files:
    ET.parse(source)

protected_files = ["build.gradle.kts", "app/build.gradle.kts", "gradle/libs.versions.toml",
                   "gradle/wrapper/gradle-wrapper.properties", "gradle/gradle-daemon-jvm.properties"]
report = {
    "checked_at_utc": datetime.now(timezone.utc).isoformat(),
    "scope": "Inspección estática con Python estándar; no prueba el parser org.json ni la ejecución Android",
    "units": len(units), "lessons": len(lessons), "lessons_per_unit": 3,
    "references": len(references), "pending_review_lessons": len(lessons),
    "unique_ids_valid_relations_required_fields": "passed",
    "xml_well_formed_files": len(xml_files),
    "instrumented_tests_discovered": sum(t["count"] for t in tests),
    "instrumented_tests_executed": 0, "instrumented_inventory": tests,
    "units_inventory": [{"id": u["id"], "title": u["title"],
                         "lessons": [{"id": l["id"], "title": l["title"]}
                                     for l in lessons if l["unit_id"] == u["id"]]} for u in units],
    "protected_sha256": {name: hashlib.sha256((ROOT / name).read_bytes()).hexdigest() for name in protected_files},
    "android_runtime_acceptance": "pending_environment",
}
(OUTPUT / "contenido-estatico.json").write_text(json.dumps(report, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
print(f"Inspección estática correcta: {len(units)} unidades, {len(lessons)} lecciones, {len(references)} referencias, {len(xml_files)} XML.")
print("41 casos instrumentados inventariados; ninguno ejecutado en esta revisión.")
