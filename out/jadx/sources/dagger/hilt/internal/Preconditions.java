package dagger.hilt.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class Preconditions {
    /* JADX INFO: renamed from: a */
    public static Object m143786a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static Object m143787b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m143788c(boolean z2, String str, Object... objArr) {
        if (!z2) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }
}
