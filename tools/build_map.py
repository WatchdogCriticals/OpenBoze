import os, re, sys, json, csv, collections

ROOT = r"C:\Users\Lorenzo\Documents\Development\Reverse Folder\OpenBoze"
INFO = os.path.join(ROOT, "work/tools/info.tsv")
CTOR = os.path.join(ROOT, "work/tools/ctors.tsv")

info = {}
with open(INFO, encoding="utf-8") as f:
    for row in csv.DictReader(f, delimiter="\t"):
        info[row["class"]] = row
ctors = {}
with open(CTOR, encoding="utf-8") as f:
    for row in csv.DictReader(f, delimiter="\t"):
        ctors[row["class"]] = row

def camel(s):
    s = re.sub(r"[^A-Za-z0-9]+", " ", s).strip()
    parts = s.split()
    out = "".join(p[:1].upper() + p[1:] for p in parts)
    if out and out[0].isdigit():
        out = "N" + out
    return out or None

def ancestors(name):
    seen = set()
    cur = name
    while cur and cur in info and cur not in seen:
        seen.add(cur)
        yield cur
        cur = info[cur]["super"]

CAT = {"Misc": "Misc", "Combat": "Combat", "Movement": "Movement", "Player": "Player",
       "Render": "Render", "World": "World", "Client": "Client", "Legit": "Legit",
       "Hud": "Hud", "Graph": "Graph"}
MODULE_BASE = "dev/boze/client/kc"

# manual overrides (old binary name -> new binary name)
OVERRIDE = {
    "dev/boze/client/kc": "dev/boze/client/Module",          # module base class
    "dev/boze/client/w3": "dev/boze/client/ZkmStringPool",   # ZKM 22 string pool / indy runtime
    "dev/boze/client/w2": "dev/boze/client/ZkmLongKeyNode",
    "dev/boze/client/w1": "dev/boze/client/ZkmLongKeyTable",
    "dev/boze/client/w0": "dev/boze/client/ZkmLongKeyInterface",
    "dev/boze/client/rn": "dev/boze/client/OptionBase",        # option base class
    "dev/boze/client/ry": "dev/boze/client/ModeOption",
    "dev/boze/client/rw": "dev/boze/client/SliderOption",
    "dev/boze/client/rr": "dev/boze/client/ToggleOption",
    "dev/boze/client/rv": "dev/boze/client/RangeSliderOption",
}

mapping = {}
modules = {}
for cls, row in info.items():
    name = row["name"]
    pkg = cls.rsplit("/", 1)[0] if "/" in cls else ""
    mapping[cls] = cls
    if pkg != "dev/boze/client":
        continue
    if cls in OVERRIDE:
        mapping[cls] = OVERRIDE[cls]
        continue
    paths = list(ancestors(cls))
    if MODULE_BASE in paths and cls != MODULE_BASE:
        parts = [p for p in ctors.get(cls, {}).get("ctorStrings", "").split("\u001f") if p]
        cat = ctors.get(cls, {}).get("category", "")
        ident = [p for p in parts if " " not in p and "\\n" not in p and len(p) <= 32]
        disp = ident[0] if ident else (parts[0] if parts else name)
        nm = camel(disp or "") or camel(name)
        sub = CAT.get(cat, (cat[:1].upper() + cat[1:]) if cat else "Misc")
        modules[cls] = {"id": disp.lower(), "name": disp, "cat": sub, "class": nm}
        mapping[cls] = "dev/boze/client/module/" + sub + "/" + nm
        continue
    flags = int(row["flags"] or 0)
    is_enum = bool(flags & 0x4000) and not (flags & 0x0200)  # enum but not interface
    enum_consts = [c for c in row["enumConsts"].split(",") if c]
    ifaces = [i for i in row["interfaces"].split(",") if i]
    newname = None
    if is_enum and enum_consts:
        def common(vals, rev=False):
            v = [x[::-1] for x in vals] if rev else vals
            p = os.path.commonprefix(v)
            return p[::-1] if rev else p
        pre = common(enum_consts)
        suf = re.sub(r"[^A-Za-z0-9]+$", "", common(enum_consts, True))
        if len(suf) >= 4 and suf[0].isupper():
            newname = camel(suf)
        elif len(pre) >= 4 and pre[0].isupper():
            newname = camel(pre)
        else:
            pool = [c for c in enum_consts if c.lower() not in ("none", "off", "default", "custom", "other")]
            base = (pool or enum_consts)[:2]
            newname = "".join(camel(c) for c in base)
        newname = (newname or "Mode") + "Mode"
    if not newname:
        for i in ifaces:
            if i.startswith("dev/boze/api/internal/interfaces/I"):
                newname = i.rsplit("/", 1)[1][1:] + "Impl"
                break
    if not newname:
        newname = name  # keep obfuscated name, disambiguated below
    mapping[cls] = "dev/boze/client/" + newname

# nested classes follow their outer class
for cls in list(mapping):
    if "$" not in cls:
        continue
    outer, suffix = cls.split("$", 1)
    if outer in mapping:
        mapping[cls] = mapping[outer] + "$" + suffix

# disambiguate case-insensitive duplicates (Windows-safe unique names)
final = {}
used = set()
for old in sorted(mapping):
    tgt = mapping[old]
    pkg, base = tgt.rsplit("/", 1)
    cand = base
    n = 1
    while (pkg + "/" + cand).lower() in used:
        cand = base + ("_" if n == 1 else "_" + str(n))
        n += 1
    used.add((pkg + "/" + cand).lower())
    final[old] = pkg + "/" + cand

# final uniqueness check
seen = collections.Counter(v.lower() for v in final.values())
dups = [k for k, c in seen.items() if c > 1]
print("modules:", len(modules), "| renamed:", sum(1 for k, v in final.items() if k != v), "/", len(final))
print("remaining collisions:", len(dups), dups[:5])
print("categories:", dict(collections.Counter(m["cat"] for m in modules.values())))

with open(os.path.join(ROOT, "work/tools/mapping.tsv"), "w", encoding="utf-8") as f:
    for old, new in sorted(final.items()):
        f.write(old + "\t" + new + "\n")
with open(os.path.join(ROOT, "work/tools/modules.json"), "w", encoding="utf-8") as f:
    json.dump({k: {**v, "new": final[k]} for k, v in modules.items()}, f, indent=1)
