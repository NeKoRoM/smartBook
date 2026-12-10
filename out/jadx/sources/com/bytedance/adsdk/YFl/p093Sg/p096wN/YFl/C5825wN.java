package com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.wN.YFl.wN */
/* JADX INFO: loaded from: classes12.dex */
public class C5825wN {
    private static Object YFl(double d3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Double.valueOf(d3 - ((double) number.intValue()));
        }
        if (number instanceof Long) {
            return Double.valueOf(d3 - number.longValue());
        }
        if (number instanceof Float) {
            return Double.valueOf(d3 - ((double) number.floatValue()));
        }
        if (number instanceof Double) {
            return Double.valueOf(d3 - number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object YFl(float f3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Float.valueOf(f3 - number.intValue());
        }
        if (number instanceof Long) {
            return Float.valueOf(f3 - number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(f3 - number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(((double) f3) - number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object YFl(int i3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Integer.valueOf(i3 - number.intValue());
        }
        if (number instanceof Long) {
            return Long.valueOf(((long) i3) - number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(i3 - number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(((double) i3) - number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object YFl(long j3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Long.valueOf(j3 - ((long) number.intValue()));
        }
        if (number instanceof Long) {
            return Long.valueOf(j3 - number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(j3 - number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(j3 - number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    public static Object YFl(Number number, Number number2) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return YFl(number.intValue(), number2);
        }
        if (number instanceof Long) {
            return YFl(number.longValue(), number2);
        }
        if (number instanceof Float) {
            return YFl(number.floatValue(), number2);
        }
        if (number instanceof Double) {
            return YFl(number.doubleValue(), number2);
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }
}
