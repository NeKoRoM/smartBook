package org.apache.commons.lang3.math;

/* JADX INFO: loaded from: classes3.dex */
public class NumberUtils {

    /* JADX INFO: renamed from: a */
    public static final Long f185665a = 0L;

    /* JADX INFO: renamed from: b */
    public static final Long f185666b = 1L;

    /* JADX INFO: renamed from: c */
    public static final Long f185667c = -1L;

    /* JADX INFO: renamed from: d */
    public static final Integer f185668d = 0;

    /* JADX INFO: renamed from: e */
    public static final Integer f185669e = 1;

    /* JADX INFO: renamed from: f */
    public static final Integer f185670f = 2;

    /* JADX INFO: renamed from: g */
    public static final Integer f185671g = -1;

    /* JADX INFO: renamed from: h */
    public static final Short f185672h = 0;

    /* JADX INFO: renamed from: i */
    public static final Short f185673i = 1;

    /* JADX INFO: renamed from: j */
    public static final Short f185674j = -1;

    /* JADX INFO: renamed from: k */
    public static final Byte f185675k = (byte) 0;

    /* JADX INFO: renamed from: l */
    public static final Byte f185676l = (byte) 1;

    /* JADX INFO: renamed from: m */
    public static final Byte f185677m = (byte) -1;

    /* JADX INFO: renamed from: n */
    public static final Double f185678n = Double.valueOf(0.0d);

    /* JADX INFO: renamed from: o */
    public static final Double f185679o = Double.valueOf(1.0d);

    /* JADX INFO: renamed from: p */
    public static final Double f185680p = Double.valueOf(-1.0d);

    /* JADX INFO: renamed from: q */
    public static final Float f185681q = Float.valueOf(0.0f);

    /* JADX INFO: renamed from: r */
    public static final Float f185682r = Float.valueOf(1.0f);

    /* JADX INFO: renamed from: s */
    public static final Float f185683s = Float.valueOf(-1.0f);

    /* JADX INFO: renamed from: t */
    public static final Long f185684t = 2147483647L;

    /* JADX INFO: renamed from: u */
    public static final Long f185685u = -2147483648L;

    /* JADX INFO: renamed from: a */
    public static int m163325a(byte b3, byte b4) {
        return b3 - b4;
    }

    /* JADX INFO: renamed from: b */
    public static int m163326b(int i3, int i4) {
        if (i3 == i4) {
            return 0;
        }
        return i3 < i4 ? -1 : 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m163327c(long j3, long j4) {
        if (j3 == j4) {
            return 0;
        }
        return j3 < j4 ? -1 : 1;
    }

    /* JADX INFO: renamed from: d */
    public static int m163328d(short s2, short s3) {
        if (s2 == s3) {
            return 0;
        }
        return s2 < s3 ? -1 : 1;
    }

    /* JADX INFO: renamed from: e */
    public static float m163329e(String str, float f3) {
        if (str == null) {
            return f3;
        }
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f3;
        }
    }
}
