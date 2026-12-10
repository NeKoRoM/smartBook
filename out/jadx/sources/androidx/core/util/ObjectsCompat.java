package androidx.core.util;

import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class ObjectsCompat {
    /* JADX INFO: renamed from: a */
    public static boolean m27654a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: b */
    public static int m27655b(Object... objArr) {
        return Objects.hash(objArr);
    }

    /* JADX INFO: renamed from: c */
    public static Object m27656c(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public static Object m27657d(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m27658e(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }
}
