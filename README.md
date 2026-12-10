# OpenBoze

Deobfuscated source of the Minecraft client **Boze 1.0.27** (`boze-1.0.27_1.jar`).
The jar was protected with **Zelix KlassMaster 22.0.1** (ZKM). All work was static:
no class from the target jar was ever loaded or run.

# Anti-DMCA Mirror
- In case this repo gets deleted, please save this link: https://git.skidsolutions.xyz/WatchdogCriticals/OpenBoze

## How it was made

| Step | Tool | Result |
|---|---|---|
| 1. ZKM string / integer rewrite | `deobf-tools-main/bin/zkm-deobf.jar rewrite` | 11562 strings, 2914 numbers decrypted; 957 fake helpers, 180 fake catch blocks, 4992 opaque jumps and 2870 ZKM runtime methods removed |
| 2. Lambda bridge restore | `zkm-deobf.jar lambdas` | 114 classes fixed |
| 3. Flow clean | `zkm-deobf.jar flow-clean` | residual fake handlers removed |
| 4. Class rename + move | `tools/Remap.java` (ASM 9.9) | 762 classes renamed, 251 modules moved to `dev/boze/client/module/<Category>/` |
| 5. Decompile | CFR 0.152 | 1882 source files |
| 6. Cleanup | `tools/clean.py` | fake `MatchException` handlers unwrapped in 844 files |

Every class name that only differed by letter case (598 pairs, e.g. `mb` / `mB`) got a
unique name. Windows cannot hold both files, so the old tree lost classes.

## Layout

```
OpenBoze/
  dev/boze/client/module/     251 modules, grouped by category
    Combat/ Movement/ Render/ Player/ Misc/ Legit/ Client/ Hud/ Graph/
  dev/boze/client/            core, gui, render, utils, options, events
    Module.java               module base class (was kc)
    OptionBase.java           option base class (was rn)
    ModeOption.java, SliderOption.java, ToggleOption.java, RangeSliderOption.java
    ZkmStringPool.java        ZKM 22 string pool + invokedynamic runtime (was w3)
    ZkmLongKeyNode/Table/Interface.java  ZKM long-key engine (was w2 / w1 / w0)
  dev/boze/client/mixin/      172 mixins (names were not obfuscated)
  dev/boze/api/               public addon API (names were not obfuscated)
  dev/boze/offline/           offline mode support
  assets/boze/                fonts, shaders, textures
  boze.mixins.json            mixin config
  CLASS_MAPPING.tsv           old name -> new name for all 1968 classes
  module_index.json           module id, display name, category, source file
  summary.txt                 CFR class list
  tools/                      scripts and tools used for this build
```

## What is readable now

* Module names, descriptions and every option label come from the decrypted strings.
  Example: `dev/boze/client/module/Legit/AutoMace.java` shows `ModeOption("Rotate", ...)`,
  `SliderOption("Radius", 2.5, 0.5, 6.0, 0.1, ...)`, `ToggleOption("Jump", false, ...)`.
* Class names of modules, options, and API implementations are resolved.
* Comments of the form `/* Could not load the following classes ... */` list the
  Minecraft types that were not available during decompilation.

## What is still obfuscated

* **Member hiding through `invokedynamic`.** ZKM stores method and field references in
  the pooled table inside `ZkmStringPool`. 9150 entries of that table could not be
  decrypted, because the keys are computed by the long-key engine at class-init time.
  Code that used those entries still calls `ZkmStringPool.a("r", args, k1, k2)`.
  This is the largest remaining gap.
* **Method and field names** inside most classes are still `a`, `b`, `c`, or field
  letters such as `z`, `A`, `bb`. Only names kept by the API, mixins and overrides are real.
* **1206 classes** kept their original obfuscated name (with `_` added when two names
  clashed by case). They are listed in `CLASS_MAPPING.tsv`.
* 219 methods could not be decompiled by CFR and are shown as raw bytecode comments.
* The tree does not compile as is: Minecraft 1.21.x, Fabric and the other game
  libraries are not part of this folder.

## Rebuild

```bash
# 1. deobfuscate
bin/zkm.bat rewrite boze.jar work/step1.jar work/strings.txt work/report.txt - - - -
bin/zkm.bat lambdas work/step1.jar work/step2.jar
bin/zkm.bat flow-clean work/step2.jar work/step4.jar
# 2. metadata, mapping, rename
javac -cp lib/* -d out tools/DumpInfo.java tools/DumpCtors.java tools/Remap.java
java -cp "out;lib/*" DumpInfo  work/step2.jar info.tsv
java -cp "out;lib/*" DumpCtors work/step2.jar ctors.tsv
python tools/build_map.py
java -cp "out;lib/*" Remap work/step2.jar mapping.tsv step5.jar remap.tsv
# 3. decompile and clean
java -jar cfr.jar step5.jar --outputdir src
python tools/clean.py src
```

CFR: <https://github.com/leibnitz27/cfr> (0.152). ZKM tools: `deobf-tools-main/`.
