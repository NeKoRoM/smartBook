package org.slf4j.helpers;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.C14170v8;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class MessageFormatter {
    /* JADX INFO: renamed from: a */
    public static final FormattingTuple m165300a(String str, Object[] objArr) {
        Throwable thM165308i = m165308i(objArr);
        if (thM165308i != null) {
            objArr = m165316q(objArr);
        }
        return m165301b(str, objArr, thM165308i);
    }

    /* JADX INFO: renamed from: b */
    public static final FormattingTuple m165301b(String str, Object[] objArr, Throwable th) {
        int i3;
        if (str == null) {
            return new FormattingTuple(null, objArr, th);
        }
        if (objArr == null) {
            return new FormattingTuple(str);
        }
        StringBuilder sb = new StringBuilder(str.length() + 50);
        int i4 = 0;
        int i5 = 0;
        while (i4 < objArr.length) {
            int iIndexOf = str.indexOf(JsonUtils.EMPTY_JSON, i5);
            if (iIndexOf == -1) {
                if (i5 == 0) {
                    return new FormattingTuple(str, objArr, th);
                }
                sb.append((CharSequence) str, i5, str.length());
                return new FormattingTuple(sb.toString(), objArr, th);
            }
            if (m165311l(str, iIndexOf)) {
                if (m165310k(str, iIndexOf)) {
                    sb.append((CharSequence) str, i5, iIndexOf - 1);
                    m165305f(sb, objArr[i4], new HashMap());
                } else {
                    i4--;
                    sb.append((CharSequence) str, i5, iIndexOf - 1);
                    sb.append('{');
                    i3 = iIndexOf + 1;
                }
                i5 = i3;
                i4++;
            } else {
                sb.append((CharSequence) str, i5, iIndexOf);
                m165305f(sb, objArr[i4], new HashMap());
            }
            i3 = iIndexOf + 2;
            i5 = i3;
            i4++;
        }
        sb.append((CharSequence) str, i5, str.length());
        return new FormattingTuple(sb.toString(), objArr, th);
    }

    /* JADX INFO: renamed from: c */
    private static void m165302c(StringBuilder sb, boolean[] zArr) {
        sb.append('[');
        int length = zArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            sb.append(zArr[i3]);
            if (i3 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: d */
    private static void m165303d(StringBuilder sb, byte[] bArr) {
        sb.append('[');
        int length = bArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            sb.append((int) bArr[i3]);
            if (i3 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: e */
    private static void m165304e(StringBuilder sb, char[] cArr) {
        sb.append('[');
        int length = cArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            sb.append(cArr[i3]);
            if (i3 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: f */
    private static void m165305f(StringBuilder sb, Object obj, Map map) {
        if (obj == null) {
            sb.append("null");
            return;
        }
        if (!obj.getClass().isArray()) {
            m165314o(sb, obj);
            return;
        }
        if (obj instanceof boolean[]) {
            m165302c(sb, (boolean[]) obj);
            return;
        }
        if (obj instanceof byte[]) {
            m165303d(sb, (byte[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            m165304e(sb, (char[]) obj);
            return;
        }
        if (obj instanceof short[]) {
            m165315p(sb, (short[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            m165309j(sb, (int[]) obj);
            return;
        }
        if (obj instanceof long[]) {
            m165312m(sb, (long[]) obj);
            return;
        }
        if (obj instanceof float[]) {
            m165307h(sb, (float[]) obj);
        } else if (obj instanceof double[]) {
            m165306g(sb, (double[]) obj);
        } else {
            m165313n(sb, (Object[]) obj, map);
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m165306g(StringBuilder sb, double[] dArr) {
        sb.append('[');
        int length = dArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            sb.append(dArr[i3]);
            if (i3 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: h */
    private static void m165307h(StringBuilder sb, float[] fArr) {
        sb.append('[');
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            sb.append(fArr[i3]);
            if (i3 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: i */
    public static Throwable m165308i(Object[] objArr) {
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                return (Throwable) obj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static void m165309j(StringBuilder sb, int[] iArr) {
        sb.append('[');
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            sb.append(iArr[i3]);
            if (i3 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: k */
    static final boolean m165310k(String str, int i3) {
        return i3 >= 2 && str.charAt(i3 - 2) == '\\';
    }

    /* JADX INFO: renamed from: l */
    static final boolean m165311l(String str, int i3) {
        return i3 != 0 && str.charAt(i3 - 1) == '\\';
    }

    /* JADX INFO: renamed from: m */
    private static void m165312m(StringBuilder sb, long[] jArr) {
        sb.append('[');
        int length = jArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            sb.append(jArr[i3]);
            if (i3 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: n */
    private static void m165313n(StringBuilder sb, Object[] objArr, Map map) {
        sb.append('[');
        if (map.containsKey(objArr)) {
            sb.append("...");
        } else {
            map.put(objArr, null);
            int length = objArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                m165305f(sb, objArr[i3], map);
                if (i3 != length - 1) {
                    sb.append(", ");
                }
            }
            map.remove(objArr);
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: o */
    private static void m165314o(StringBuilder sb, Object obj) {
        try {
            sb.append(obj.toString());
        } catch (Throwable th) {
            Util.m165331d("SLF4J: Failed toString() invocation on an object of type [" + obj.getClass().getName() + C14170v8.i.f104248e, th);
            sb.append("[FAILED toString()]");
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m165315p(StringBuilder sb, short[] sArr) {
        sb.append('[');
        int length = sArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            sb.append((int) sArr[i3]);
            if (i3 != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    /* JADX INFO: renamed from: q */
    public static Object[] m165316q(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        return objArr2;
    }
}
