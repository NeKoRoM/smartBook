package com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.wN.YFl.tN */
/* JADX INFO: loaded from: classes6.dex */
public class C5823tN {
    private static Object YFl(double d3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(d3 > ((double) number.intValue()));
        }
        if (number instanceof Long) {
            return Boolean.valueOf(d3 > ((double) number.longValue()));
        }
        if (number instanceof Float) {
            return Boolean.valueOf(d3 > ((double) number.floatValue()));
        }
        if (number instanceof Double) {
            return Boolean.valueOf(d3 > number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object YFl(float f3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(f3 > ((float) number.intValue()));
        }
        if (number instanceof Long) {
            return Boolean.valueOf(f3 > ((float) number.longValue()));
        }
        if (number instanceof Float) {
            return Boolean.valueOf(f3 > number.floatValue());
        }
        if (number instanceof Double) {
            return Boolean.valueOf(((double) f3) > number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object YFl(int i3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(i3 > number.intValue());
        }
        if (number instanceof Long) {
            return Boolean.valueOf(((long) i3) > number.longValue());
        }
        if (number instanceof Float) {
            return Boolean.valueOf(((float) i3) > number.floatValue());
        }
        if (number instanceof Double) {
            return Boolean.valueOf(((double) i3) > number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object YFl(long j3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(j3 > ((long) number.intValue()));
        }
        if (number instanceof Long) {
            return Boolean.valueOf(j3 > number.longValue());
        }
        if (number instanceof Float) {
            return Boolean.valueOf(((float) j3) > number.floatValue());
        }
        if (number instanceof Double) {
            return Boolean.valueOf(((double) j3) > number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    public static Object YFl(Object obj, Number number) {
        if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
            return YFl(((Number) obj).intValue(), number);
        }
        if (obj instanceof Long) {
            return YFl(((Long) obj).longValue(), number);
        }
        if (obj instanceof Float) {
            return YFl(((Float) obj).floatValue(), number);
        }
        if (obj instanceof Double) {
            return YFl(((Double) obj).doubleValue(), number);
        }
        if (!(obj instanceof String)) {
            throw new UnsupportedOperationException(obj.getClass().getName() + "This type of addition operation is not supported");
        }
        try {
            return YFl(Float.parseFloat((String) obj), number);
        } catch (NumberFormatException unused) {
            throw new UnsupportedOperationException(obj.getClass().getName() + "This type of addition operation is not supported");
        }
    }
}
