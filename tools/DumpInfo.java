import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.zip.*;

/** Dumps structural metadata for every class in a jar as TSV (one line per class). */
public class DumpInfo {
    public static void main(String[] args) throws Exception {
        String in = args[0];
        String out = args[1];
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(out), StandardCharsets.UTF_8));
        pw.println("class\tsuper\tinterfaces\tflags\tenumConsts\tstrings\tnfields\tmethods\tname");
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(in))) {
            ZipEntry e;
            while ((e = zis.getNextEntry()) != null) {
                if (!e.getName().endsWith(".class")) continue;
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] buf = new byte[8192];
                int n;
                while ((n = zis.read(buf)) > 0) bos.write(buf, 0, n);
                ClassReader cr = new ClassReader(bos.toByteArray());
                ClassNode cn = new ClassNode();
                cr.accept(cn, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                List<String> enumConsts = new ArrayList<>();
                int f = cn.access;
                if ((f & Opcodes.ACC_ENUM) != 0) {
                    for (FieldNode fn : cn.fields) {
                        if ((fn.access & Opcodes.ACC_ENUM) != 0) enumConsts.add(fn.name);
                    }
                }
                // collect distinct string constants, longest first, max 40
                LinkedHashSet<String> strs = new LinkedHashSet<>();
                for (MethodNode mn : cn.methods) {
                    for (AbstractInsnNode insn : mn.instructions) {
                        if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                            if (s.length() >= 3 && s.length() < 120 && !s.startsWith("<UNRESOLVED")) strs.add(s);
                        }
                    }
                }
                List<String> sl = new ArrayList<>(strs);
                sl.sort((a, b) -> Integer.compare(b.length(), a.length()));
                if (sl.size() > 12) sl = sl.subList(0, 12);
                String joined = String.join(" | ", sl).replace("\t", " ").replace("\n", " ");
                String ifaces = String.join(",", cn.interfaces);
                pw.println(cn.name + "\t" + (cn.superName == null ? "" : cn.superName) + "\t" + ifaces + "\t" + f
                        + "\t" + String.join(",", enumConsts) + "\t" + cn.methods.size() + "\t" + cn.fields.size()
                        + "\t" + joined.replace("|", "/") + "\t" + cn.name.substring(cn.name.lastIndexOf('/') + 1));
            }
        }
        pw.close();
        System.out.println("wrote " + out);
    }
}
