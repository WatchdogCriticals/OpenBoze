import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.zip.*;

/** Dumps <init> string literals and dev/boze/client/m.* category statics for every class. */
public class DumpCtors {
    public static void main(String[] args) throws Exception {
        String in = args[0];
        String out = args[1];
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream(out), StandardCharsets.UTF_8));
        pw.println("class\tctorStrings\tcategory");
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(in))) {
            ZipEntry e;
            while ((e = zis.getNextEntry()) != null) {
                if (!e.getName().endsWith(".class")) continue;
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] buf = new byte[8192];
                int n;
                while ((n = zis.read(buf)) > 0) bos.write(buf, 0, n);
                ClassNode cn = new ClassNode();
                new ClassReader(bos.toByteArray()).accept(cn, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                List<String> strs = new ArrayList<>();
                String cat = "";
                for (MethodNode mn : cn.methods) {
                    if (!mn.name.equals("<init>")) continue;
                    for (AbstractInsnNode insn : mn.instructions) {
                        if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof String s) {
                            if (strs.size() < 5) strs.add(s);
                        } else if (insn instanceof FieldInsnNode fi && fi.owner.equals("dev/boze/client/m")) {
                            cat = fi.name;
                        }
                    }
                }
                String joined = String.join("\u001f", strs).replace("\t", " ").replace("\n", "\\n");
                pw.println(cn.name + "\t" + joined + "\t" + cat);
            }
        }
        pw.close();
        System.out.println("wrote " + out);
    }
}
