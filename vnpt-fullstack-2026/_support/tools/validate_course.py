"""Read-only checks for course navigation, dependency contracts and source references."""
from pathlib import Path
import argparse, json, re, unicodedata
from urllib.parse import unquote

def anchors(text):
    found=set(re.findall(r'<a\s+id="([^"]+)"',text))
    seen={}
    for heading in re.findall(r'^#{1,6}\s+(.+?)\s*#*$',text,re.M):
        slug=re.sub(r'<[^>]+>','',heading).lower().replace('`','')
        slug=''.join(c for c in slug if c.isalnum() or c in '_- ')
        slug=slug.replace(' ','-')
        count=seen.get(slug,0);seen[slug]=count+1
        found.add(slug+(f'-{count}' if count else ''))
    return found

def main():
    parser=argparse.ArgumentParser()
    parser.add_argument('--initial',action='store_true',help='also check that learner templates are still blank')
    args=parser.parse_args()
    root=Path(__file__).resolve().parents[2]
    data=json.loads((root/'_support/catalog.json').read_text(encoding='utf-8'))
    errors=[]; entries=data['lessons']; by_id={e['id']:e for e in entries}
    if len(by_id)!=len(entries):errors.append('Duplicate lesson ID')
    visiting=set();visited=set()
    def visit(key):
        if key in visiting:errors.append('Dependency cycle: '+key);return
        if key in visited:return
        if key not in by_id:errors.append('Unknown prerequisite: '+key);return
        visiting.add(key)
        for upstream in by_id[key]['prerequisites']+by_id[key].get('any_of',[]):visit(upstream)
        visiting.remove(key);visited.add(key)
    def required_before(key):
        required=set()
        pending=[key]
        while pending:
            item=pending.pop()
            if item in required or item not in by_id:
                continue
            required.add(item)
            pending.extend(by_id[item]['prerequisites'])
        return required

    catalog_lines=(root/'CATALOG.md').read_text(encoding='utf-8').splitlines()
    for entry in entries:
        visit(entry['id'])
        for field in ('lesson','answer'):
            if not (root/entry[field]).is_file():errors.append('Missing '+entry[field])
        if entry['kind']=='gate' and not entry['recall']:errors.append('Gate without recall '+entry['id'])
        lesson=(root/entry['lesson']).read_text(encoding='utf-8')
        if entry.get('brief_revision')=='1.1':
            key=entry['id']
            catalog_line=next((line for line in catalog_lines if line.startswith('| ['+key+' ')), '')
            upstream=entry['prerequisites']+entry.get('any_of',[])
            prior=next((line for line in lesson.splitlines() if line.startswith('Tiên quyết:')), '')
            for source in (prior,catalog_line.split(' | ')[2] if ' | ' in catalog_line else ''):
                if re.findall(r'\[(S\d{2}-L\d{2})\]',source)!=upstream:
                    errors.append('Stale prerequisites '+key)
                if bool(entry.get('any_of'))!=('Một hoặc nhiều bài' in source):
                    errors.append('Stale prerequisite choice '+key)
            for path in entry['readings']:
                if '('+path+')' not in lesson or '('+path.removeprefix('../')+')' not in catalog_line:
                    errors.append('Stale reading '+key+': '+path)
            for path in [entry['answer'],entry['walkthrough'],entry['hint_file'],*entry['contracts']]:
                if '(../'+path+')' not in lesson:errors.append('Stale lesson link '+key+': '+path)
            following=entry.get('next_suggested')
            options=entry.get('next_options',[])
            if (following and options) or len(options)!=len(set(options)):
                errors.append('Ambiguous next lesson '+key)
            for candidate in ([following] if following else options):
                if candidate not in by_id or candidate==key or '('+candidate+'.md)' not in lesson:
                    errors.append(f'Stale next lesson {key} -> {candidate}')
                elif following:
                    # An unconditional suggestion must work for every route to this lesson.
                    completed=required_before(key)
                    target=by_id[candidate]
                    choices=set(target.get('any_of',[]))
                    if choices and choices.isdisjoint(completed):
                        errors.append(f'Conditional next lesson {key} -> {candidate} needs one of {sorted(choices)}')
                    missing=set(target['prerequisites'])-completed
                    if missing:
                        errors.append(f'Conditional next lesson {key} -> {candidate} needs {sorted(missing)}')
            answer=(root/entry['answer']).read_text(encoding='utf-8')
            for marker in ('Q1','LAB1','CHECK1','RECALL1'):
                tag=key+'-'+marker
                if lesson.count('**'+tag+'**')!=1 or tag not in answer:
                    errors.append('Missing or repeated activity '+tag)
            if f"| {entry['tier']} / {entry['target']} |" not in catalog_line:
                errors.append('Stale target in catalog table '+entry['id'])
            for field in ('task','environment','question','fixture','expected','criteria','recall'):
                value=entry.get(field,'')
                if not value or value not in lesson:errors.append('Missing/stale '+field+' '+entry['id'])
            if len(entry.get('practice_steps',[]))<3:errors.append('Incomplete steps '+entry['id'])
            for step in entry.get('practice_steps',[]):
                if step not in lesson:errors.append('Stale step '+entry['id'])
            if len(entry.get('hints',[]))!=3 or len(set(entry.get('hints',[])))!=3:
                errors.append('Hints are not three distinct levels '+entry['id'])
            walkthrough=entry.get('walkthrough','').split('#')[0]
            if not walkthrough or not (root/walkthrough).is_file():errors.append('Missing walkthrough '+entry['id'])
            if '**'+entry['id']+'-RECALL1' not in lesson:errors.append('Missing recall ID '+entry['id'])
        if args.initial:
            answer=(root/entry['answer']).read_text(encoding='utf-8')
            for marker in ('Q1','LAB1','CHECK1'):
                part=answer.split(entry['id']+'-'+marker+':',1)
                if len(part)!=2:errors.append('Answer ID missing '+entry['id']);continue
                remainder=part[1].split('\n\n',1)[0].strip()
                if remainder:errors.append('Nonblank initial answer '+entry['id'])
    revised=[e for e in entries if e.get('brief_revision')=='1.1']
    if revised:
        if len(revised)!=len(entries):errors.append('Partial brief revision')
        for field in ('question','fixture','recall'):
            if len({e[field] for e in revised})!=len(revised):errors.append('Repeated lesson-specific '+field)
        hints_text=(root/'_support/HINTS.md').read_text(encoding='utf-8')
        for entry in revised:
            section=hints_text.partition('## '+entry['id']+'\n')[2].partition('\n## ')[0]
            panels=re.findall(r'<details><summary>.*?</summary>\s*(.*?)\s*</details>',section,re.S)
            if panels!=entry['hints']:errors.append('Stale hint '+entry['id'])
        if hints_text.count('<details>')!=3*len(revised):errors.append('Incorrect hint panel count')
    markdown=[p for p in root.rglob('*.md') if not any(part in {'node_modules','target','dist','.angular','__pycache__'} for part in p.relative_to(root).parts)]
    markdown += [root.parent/'README.md',root.parent/'AGENTS.md',root.parent/'.agents/skills/java-backend-socratic/SKILL.md']
    link_count=0
    for path in markdown:
        text=path.read_text(encoding='utf-8')
        if '\ufffd' in text:errors.append('Unicode replacement '+str(path))
        if text.count('```')%2:errors.append('Unbalanced fences '+str(path))
        if any(line.rstrip()!=line for line in text.splitlines()):errors.append('Trailing spaces '+str(path))
        # Code fences contain example URLs rather than documentation navigation.
        visible=re.sub(r'```.*?```','',text,flags=re.S)
        for target in re.findall(r'(?<!!)\[[^\]]*\]\(([^\s)]+)\)',visible):
            if re.match(r'^[a-zA-Z][a-zA-Z0-9+.-]*:',target):continue
            link_count+=1
            filename,_,fragment=unquote(target).partition('#')
            dest=(path.parent/filename).resolve() if filename else path
            if not dest.exists():errors.append(f'{path.relative_to(root.parent)}: missing {target}')
            elif fragment and dest.is_file() and dest.suffix=='.md':
                if fragment not in anchors(dest.read_text(encoding='utf-8')):errors.append(f'{path.relative_to(root.parent)}: missing anchor {target}')
    print(json.dumps({'lessons':len(entries),'revised_briefs':len(revised),'hint_levels':3*len(revised),'stages':len({e['stage'] for e in entries}),'markdown_files':len(markdown),'local_links':link_count,'errors':errors},ensure_ascii=False,indent=2))
    raise SystemExit(bool(errors))

if __name__=='__main__':main()
