import os
root = r'c:\JAVA BEST PRACTICE\taskbuddy'
exts = {'.java', '.js', '.vue', '.css', '.md', '.xml', '.json', '.properties', '.html'}
blocks = {}
for dirpath, dirnames, filenames in os.walk(root):
    for fn in filenames:
        ext = os.path.splitext(fn)[1].lower()
        if ext in exts:
            path = os.path.join(dirpath, fn)
            try:
                with open(path, 'r', encoding='utf-8') as f:
                    lines = [line.rstrip('\n').strip() for line in f if line.strip()]
                for i in range(len(lines) - 2):
                    block = '\n'.join(lines[i:i+3])
                    if len(block) < 30:
                        continue
                    blocks.setdefault(block, set()).add((path, i+1))
            except Exception:
                pass
for block, occ in sorted(blocks.items(), key=lambda kv:(-len(kv[1]), kv[0]))[:50]:
    if len(occ) > 1:
        print(f'COUNT={len(occ)}\n{block}\n---')
        for path, i in sorted(list(occ))[:10]:
            print('  ', path, i)
        print()
