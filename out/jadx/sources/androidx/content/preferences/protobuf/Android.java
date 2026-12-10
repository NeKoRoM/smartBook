package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes12.dex */
final class Android {

    /* JADX INFO: renamed from: a */
    private static final Class f36578a = m29145a("libcore.io.Memory");

    /* JADX INFO: renamed from: b */
    private static final boolean f36579b;

    static {
        f36579b = m29145a("org.robolectric.Robolectric") != null;
    }

    /* JADX INFO: renamed from: a */
    private static Class m29145a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    static Class m29146b() {
        return f36578a;
    }

    /* JADX INFO: renamed from: c */
    static boolean m29147c() {
        return (f36578a == null || f36579b) ? false : true;
    }
}
