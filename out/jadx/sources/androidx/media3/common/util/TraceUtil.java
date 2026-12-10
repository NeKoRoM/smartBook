package androidx.media3.common.util;

import android.os.Trace;

/* JADX INFO: loaded from: classes5.dex */
@UnstableApi
public final class TraceUtil {
    /* JADX INFO: renamed from: a */
    public static void m32914a(String str) {
        if (Util.f39943a >= 18) {
            m32915b(str);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m32915b(String str) {
        Trace.beginSection(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m32916c() {
        if (Util.f39943a >= 18) {
            m32917d();
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m32917d() {
        Trace.endSection();
    }
}
