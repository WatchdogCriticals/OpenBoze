/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.Identifier
 *  net.minecraft.server.packs.PackLocationInfo
 *  net.minecraft.server.packs.PackResources
 *  net.minecraft.server.packs.PackResources$ResourceOutput
 *  net.minecraft.server.packs.PackType
 *  net.minecraft.server.packs.metadata.MetadataSectionType
 *  net.minecraft.server.packs.resources.IoSupplier
 *  org.jetbrains.annotations.Nullable
 */
package dev.boze.client.instances.impl;

import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.systems.modules.Module;
import java.util.Optional;
import java.util.Set;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.resources.IoSupplier;
import org.jetbrains.annotations.Nullable;

public class PackResourcesImpl
implements PackResources {
    private static final long a = 97786075511182L;

    @Nullable
    public IoSupplier getRootResource(String[] stringArray) {
        return null;
    }

    @Nullable
    public IoSupplier getResource(PackType packType, Identifier identifier) {
        return null;
    }

    public void listResources(PackType packType, String string, String string2, PackResources.ResourceOutput resourceOutput) {
    }

    public Set getNamespaces(PackType packType) {
        return null;
    }

    @Nullable
    public Object getMetadataSection(MetadataSectionType metadataSectionType) {
        return null;
    }

    public PackLocationInfo location() {
        return null;
    }

    public String packId() {
        return "Boze";
    }

    public Optional knownPackInfo() {
        return super.knownPackInfo();
    }

    public void close() {
    }

    static {
        long l = a ^ 0x4C1DADF3E905L;
        if (ZkmStringPool.a("r", (long)-7677000539694418067L, (long)l) != null) {
            ZkmStringPool.a("r", (Object)new Module[1], (long)-7502541891206172943L, (long)l);
        }
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

