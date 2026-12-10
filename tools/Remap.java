import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/**
 * Renames and relocates classes of a jar according to a TSV mapping
 * (old binary name \t new binary name) using ASM ClassRemapper.
 * Also rewrites string constants that hold old dotted/binary class names.
 */
public class Remap {
    public static void main(String[] args) throws Exception {
        String in = args[0], mapFile = args[1], out = args[2], report = args[3];
        Map<String, String> map = new HashMap<>();
        for (String line : Files.readAllLines(Paths.get(mapFile), StandardCharsets.UTF_8)) {
            if (line.isBlank()) continue;
            String[] p = line.split("\t");
            if (p.length >= 2 && !p[0].equals(p[1])) map.put(p[0], p[1]);
        }
        SimpleRemapper remapper = new SimpleRemapper(map) {
            @Override
            public Object mapValue(Object value) {
                if (value instanceof String s) {
                    String d = map.get(s.replace('.', '/'));
                    if (d != null) return d.replace('/', '.');
                }
                return super.mapValue(value);
            }
        };
        int renamed = 0, kept = 0;
        PrintWriter rep = new PrintWriter(new OutputStreamWriter(new FileOutputStream(report), StandardCharsets.UTF_8));
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(in));
             ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(out))) {
            ZipEntry e;
            while ((e = zis.getNextEntry()) != null) {
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] buf = new byte[8192];
                int n;
                while ((n = zis.read(buf)) > 0) bos.write(buf, 0, n);
                String entryName = e.getName();
                if (!entryName.endsWith(".class")) {
                    zos.putNextEntry(new ZipEntry(entryName));
                    zos.write(bos.toByteArray());
                    zos.closeEntry();
                    continue;
                }
                String oldName = entryName.substring(0, entryName.length() - 6);
                String newName = map.getOrDefault(oldName, oldName);
                ClassReader cr = new ClassReader(bos.toByteArray());
                ClassWriter cw = new ClassWriter(0);
                ClassRemapper cr2 = new ClassRemapper(cw, remapper);
                try {
                    cr.accept(cr2, 0);
                } catch (Throwable t) {
                    rep.println("FAILED\t" + oldName + "\t" + t);
                    zos.putNextEntry(new ZipEntry(entryName));
                    zos.write(bos.toByteArray());
                    zos.closeEntry();
                    continue;
                }
                zos.putNextEntry(new ZipEntry(newName + ".class"));
                zos.write(cw.toByteArray());
                zos.closeEntry();
                if (newName.equals(oldName)) kept++; else { renamed++; rep.println("RENAMED\t" + oldName + "\t" + newName); }
            }
        }
        rep.close();
        System.out.println("renamed=" + renamed + " kept=" + kept + " -> " + out);
    }
}
