import os, re, sys

SRC = sys.argv[1]

def find_matching(text, i):
    """i points at '{'. Return index just past the matching '}'."""
    depth = 0
    while i < len(text):
        c = text[i]
        if c == '{':
            depth += 1
        elif c == '}':
            depth -= 1
            if depth == 0:
                return i + 1
        elif c == '"':
            i += 1
            while i < len(text):
                if text[i] == '\\':
                    i += 2
                    continue
                if text[i] == '"':
                    break
                i += 1
        elif c == "'":
            i += 1
            while i < len(text):
                if text[i] == '\\':
                    i += 2
                    continue
                if text[i] == "'":
                    break
                i += 1
        i += 1
    return -1

def strip_fake_handlers(text):
    changed = False
    out = []
    pos = 0
    while True:
        m = re.compile(r'\btry\s*\{').search(text, pos)
        if not m:
            break
        brace = text.index('{', m.start())
        body_end = find_matching(text, brace)
        if body_end < 0:
            break
        rest = text[body_end:]
        cm = re.match(r'\s*catch\s*\(\s*MatchException\s+\w+\s*\)\s*\{', rest)
        if not cm:
            out.append(text[pos:m.start()])
            out.append('try {')  # keep, continue after brace
            pos = brace + 1
            continue
        catch_brace = body_end + rest.index('{', cm.start())
        catch_end = find_matching(text, catch_brace)
        if catch_end < 0:
            break
        # keep the structure only if another catch/finally follows
        tail = re.match(r'\s*(catch|finally)\b', text[catch_end:])
        header = text[m.start():brace]           # 'try' plus whitespace
        body = text[brace + 1:body_end - 1]
        if tail:
            out.append(text[pos:m.start()])
            out.append(header.strip() + ' {')
            out.append('\n'.join(l[4:] if l.startswith('    ') else l for l in body.split('\n')))
            out.append('}')
            pos = catch_end
        else:
            out.append(text[pos:m.start()])
            out.append('\n'.join(l[4:] if l.startswith('    ') else l for l in body.split('\n')))
            pos = catch_end
        changed = True
    out.append(text[pos:])
    return ''.join(out), changed

if __name__ == '__main__':
    files = 0
    for root, dirs, names in os.walk(SRC):
        for fn in names:
            if not fn.endswith('.java'):
                continue
            p = os.path.join(root, fn)
            t = open(p, encoding='utf-8', errors='replace').read()
            if 'MatchException' not in t:
                continue
            orig = t
            for _ in range(40):
                t, ch = strip_fake_handlers(t)
                if not ch:
                    break
            if t != orig:
                open(p, 'w', encoding='utf-8', newline='\n').write(t)
                files += 1
    print('cleaned files:', files)
