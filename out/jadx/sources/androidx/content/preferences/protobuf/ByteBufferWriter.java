package androidx.content.preferences.protobuf;

/* JADX INFO: loaded from: classes9.dex */
final class ByteBufferWriter {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f36622a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    private static final Class f36623b;

    /* JADX INFO: renamed from: c */
    private static final long f36624c;

    static {
        Class clsM29337b = m29337b("java.io.FileOutputStream");
        f36623b = clsM29337b;
        f36624c = m29336a(clsM29337b);
    }

    /* JADX INFO: renamed from: a */
    private static long m29336a(Class cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (UnsafeUtil.m30128H()) {
                return UnsafeUtil.m30130J(cls.getDeclaredField("channel"));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: b */
    private static Class m29337b(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
