"""Check local links, lesson/answer IDs and prerequisite/gate consistency."""
from __future__ import annotations

import json
from pathlib import Path
import re
from urllib.parse import unquote

COURSE = Path(__file__).resolve().parents[2]
REPO = COURSE.parent


def check() -> list[str]:
    errors = []
    raw = json.loads((COURSE/'_support/catalog.json').read_text(encoding='utf-8'))
    lessons = raw['lessons']
    resources = (COURSE/'_support/RESOURCES.md').read_text(encoding='utf-8')
    source_keys = set(re.findall(r'^\| `([^`]+)` \|', resources, re.M))
    ids = [item['id'] for item in lessons]
    if len(set(ids)) != len(ids):
        errors.append('Duplicate lesson IDs in catalog')
    if ids != sorted(ids):
        errors.append('Catalog lesson order is not sequential')
    stages = sorted({item['stage'] for item in lessons})
    for stage in stages:
        rows = [item for item in lessons if item['stage'] == stage]
        if sum(bool(item['gate']) for item in rows) != 1 or not rows[-1]['gate']:
            errors.append(f'{stage}: expected one final stage gate')
        stage_file = COURSE/f'stages/{stage}.md'
        text = stage_file.read_text(encoding='utf-8') if stage_file.is_file() else ''
        for item in rows:
            if f'../lessons/{item["id"]}.md' not in text:
                errors.append(f'{stage}: missing lesson link {item["id"]}')
    for position, item in enumerate(lessons):
        lesson_id = item['id']
        if item['source'] not in source_keys:
            errors.append(f'{lesson_id}: unknown reading source {item["source"]}')
        if item['previous'] != (ids[position-1] if position else None):
            errors.append(f'{lesson_id}: previous-lesson mismatch')
        for dependency in item['dependencies']:
            if dependency not in ids or dependency >= lesson_id:
                errors.append(f'{lesson_id}: missing or forward dependency {dependency}')
        lesson_file = COURSE/f'lessons/{lesson_id}.md'
        answer_file = COURSE/f'answers/{lesson_id}.txt'
        for file in (lesson_file, answer_file):
            if not file.is_file():
                errors.append(f'Missing {file.relative_to(REPO)}')
                continue
            text = file.read_text(encoding='utf-8')
            for code in ('Q1', 'LAB1', 'EN1'):
                if f'{lesson_id}-{code}' not in text:
                    errors.append(f'{file.relative_to(REPO)}: missing {code} ID')
            if file == lesson_file:
                reuse = re.search(r'^Reuse (.*)$', text, re.M)
                shown = set(re.findall(r'\[(S\d{2}-L\d{2})\]', reuse.group(1))) if reuse else set()
                if shown != set(item['dependencies']):
                    errors.append(f'{lesson_id}: visible prerequisite list differs from handoff catalog')
                for heading in (f'{lesson_id}-Q1 — Explain', f'{lesson_id}-LAB1 — Try', 'Check your work'):
                    part = re.search(r'^## '+re.escape(heading)+r'\n(.*?)(?=^## |\Z)', text, re.M|re.S)
                    if not part or not part.group(1).strip():
                        errors.append(f'{lesson_id}: empty/missing section {heading}')
    actual_lessons = {p.stem for p in (COURSE/'lessons').glob('S??-L??.md')}
    actual_answers = {p.stem for p in (COURSE/'answers').glob('S??-L??.txt')}
    if actual_lessons != set(ids) or actual_answers != set(ids):
        errors.append('Catalog, lesson files and answer files do not match')
    documents = list(COURSE.rglob('*.md')) + [REPO/p for p in (
        'README.md', 'AGENTS.md', 'learning-speedrun/README.md', 'practice/README.md',
        '.agents/skills/java-backend-socratic/SKILL.md')]
    for file in documents:
        text = file.read_text(encoding='utf-8-sig')
        for target in re.findall(r'\]\(([^)\n]+)\)', text):
            if re.match(r'^[A-Za-z][A-Za-z0-9+.-]*:', target) or target.startswith('#'):
                continue
            target = unquote(target.split('#', 1)[0].strip('<>'))
            if target and not (file.parent/target).resolve().exists():
                errors.append(f'{file.relative_to(REPO)}: broken local link {target}')
    return errors


if __name__ == '__main__':
    failures = check()
    for failure in failures:
        print(failure)
    if failures:
        raise SystemExit(1)
    data = json.loads((COURSE/'_support/catalog.json').read_text(encoding='utf-8'))
    print(f'OK: {len(data["lessons"])} lesson/answer pairs, stage gates, dependencies and local links.')
