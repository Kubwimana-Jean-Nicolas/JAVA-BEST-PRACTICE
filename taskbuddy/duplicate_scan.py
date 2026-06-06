import os
root = r'c:\JAVA BEST PRACTICE\taskbuddy'
exts = {'.java', '.js', '.vue', '.css', '.md', '.xml', '.json', '.properties', '.html'}
lines = {}
for dirpath, dirnames, filenames in os.walk(root):
    for fn in filenames:
        ext = os.path.splitext(fn)[1].lower()
        if ext in exts:
            path = os.path.join(dirpath, fn)
            try:
                with open(path, 'r', encoding='utf-8') as f:
                    for i, raw in enumerate(f, 1):
                        line = raw.rstrip('\n').strip()
                        if not line:
                            continue
                        if len(line) > 200:
                            continue
                        lines.setdefault(line, set()).add((path, i))
            except Exception:
                pass
for line, occ in sorted(lines.items(), key=lambda kv: (-len(kv[1]), kv[0]))[:200]:
    if len(occ) > 5:
        print(f'COUNT={len(occ)} LINE={line}')
        for path, i in sorted(list(occ))[:20]:
            print('  ', path, i)
