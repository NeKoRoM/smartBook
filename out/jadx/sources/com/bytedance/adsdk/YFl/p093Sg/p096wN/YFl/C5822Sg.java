package com.bytedance.adsdk.YFl.p093Sg.p096wN.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.YFl.Sg.wN.YFl.Sg */
/* JADX INFO: loaded from: classes.dex */
public class C5822Sg {
    private static boolean YFl(double d3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return d3 == ((double) number.intValue());
        }
        if (number instanceof Long) {
            return d3 == ((double) number.longValue());
        }
        if (number instanceof Float) {
            return d3 == ((double) number.floatValue());
        }
        if (number instanceof Double) {
            return d3 == number.doubleValue();
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static boolean YFl(float f3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return f3 == ((float) number.intValue());
        }
        if (number instanceof Long) {
            return f3 == ((float) number.longValue());
        }
        if (number instanceof Float) {
            return f3 == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) f3) == number.doubleValue();
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static boolean YFl(int i3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return i3 == number.intValue();
        }
        if (number instanceof Long) {
            return ((long) i3) == number.longValue();
        }
        if (number instanceof Float) {
            return ((float) i3) == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) i3) == number.doubleValue();
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static boolean YFl(long j3, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return j3 == ((long) number.intValue());
        }
        if (number instanceof Long) {
            return j3 == number.longValue();
        }
        if (number instanceof Float) {
            return ((float) j3) == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) j3) == number.doubleValue();
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    public static boolean YFl(Number number, Number number2) {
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
