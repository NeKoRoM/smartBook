package org.apache.commons.lang3;

import com.unity3d.ads.core.data.model.exception.GatewayException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.apache.commons.lang3.arch.Processor;

/* JADX INFO: loaded from: classes6.dex */
public class ArchUtils {

    /* JADX INFO: renamed from: a */
    private static final Map f185271a = new HashMap();

    static {
        m162999d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m162997b(String str, Processor processor) {
        Map map = f185271a;
        if (!map.containsKey(str)) {
            map.put(str, processor);
            return;
        }
        throw new IllegalStateException("Key " + str + " already exists in processor map");
    }

    /* JADX INFO: renamed from: c */
    private static void m162998c(final Processor processor, String... strArr) {
        Stream.of((Object[]) strArr).forEach(new Consumer() { // from class: org.apache.commons.lang3.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ArchUtils.m162997b((String) obj, processor);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private static void m162999d() {
        m163004i();
        m163005j();
        m163000e();
        m163001f();
        m163002g();
        m163003h();
    }

    /* JADX INFO: renamed from: e */
    private static void m163000e() {
        m162998c(new Processor(Processor.Arch.BIT_32, Processor.Type.IA_64), "ia64_32", "ia64n");
    }

    /* JADX INFO: renamed from: f */
    private static void m163001f() {
        m162998c(new Processor(Processor.Arch.BIT_64, Processor.Type.IA_64), "ia64", "ia64w");
    }

    /* JADX INFO: renamed from: g */
    private static void m163002g() {
        m162998c(new Processor(Processor.Arch.BIT_32, Processor.Type.PPC), "ppc", "power", "powerpc", "power_pc", "power_rs");
    }

    /* JADX INFO: renamed from: h */
    private static void m163003h() {
        m162998c(new Processor(Processor.Arch.BIT_64, Processor.Type.PPC), "ppc64", "power64", "powerpc64", "power_pc64", "power_rs64");
    }

    /* JADX INFO: renamed from: i */
    private static void m163004i() {
        m162998c(new Processor(Processor.Arch.BIT_32, Processor.Type.X86), "x86", "i386", "i486", "i586", "i686", "pentium");
    }

    /* JADX INFO: renamed from: j */
    private static void m163005j() {
        m162998c(new Processor(Processor.Arch.BIT_64, Processor.Type.X86), "x86_64", "amd64", "em64t", GatewayException.GATEWAY_RESPONSE_DEPTH_UNIVERSAL);
    }
}
