package org.apache.commons.lang3;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class ObjectUtils {

    /* JADX INFO: renamed from: a */
    public static final Null f185370a = new Null();

    /* JADX INFO: loaded from: classes14.dex */
    public static class Null implements Serializable {
        Null() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m163078a(Object obj, Object obj2) {
        return obj != null ? obj : obj2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m163079b(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c */
    public static String m163080c(Object obj) {
        if (obj == null) {
            return null;
        }
        String name = obj.getClass().getName();
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        StringBuilder sb = new StringBuilder(name.length() + 1 + hexString.length());
        sb.append(name);
        sb.append('@');
        sb.append(hexString);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static void m163081d(StringBuffer stringBuffer, Object obj) {
        Validate.m163128p(obj, "object", new Object[0]);
        String name = obj.getClass().getName();
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        stringBuffer.ensureCapacity(stringBuffer.length() + name.length() + 1 + hexString.length());
        stringBuffer.append(name);
        stringBuffer.append('@');
        stringBuffer.append(hexString);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m163082e(Object obj, Object obj2) {
        return !m163079b(obj, obj2);
    }
}
