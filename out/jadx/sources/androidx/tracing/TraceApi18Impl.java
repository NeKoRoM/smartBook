package androidx.tracing;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
final class TraceApi18Impl {
    /* JADX INFO: renamed from: a */
    public static void m40840a(String str) {
        android.os.Trace.beginSection(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m40841b() {
        android.os.Trace.endSection();
    }
}
