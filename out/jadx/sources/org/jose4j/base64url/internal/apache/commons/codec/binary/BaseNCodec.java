package org.jose4j.base64url.internal.apache.commons.codec.binary;

import java.util.Arrays;
import okio.Segment;
import org.jose4j.lang.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseNCodec {

    /* JADX INFO: renamed from: a */
    protected final byte f186268a = 61;

    /* JADX INFO: renamed from: b */
    private final int f186269b;

    /* JADX INFO: renamed from: c */
    private final int f186270c;

    /* JADX INFO: renamed from: d */
    protected final int f186271d;

    /* JADX INFO: renamed from: e */
    private final int f186272e;

    /* JADX INFO: loaded from: classes5.dex */
    static class Context {

        /* JADX INFO: renamed from: a */
        int f186273a;

        /* JADX INFO: renamed from: b */
        long f186274b;

        /* JADX INFO: renamed from: c */
        byte[] f186275c;

        /* JADX INFO: renamed from: d */
        int f186276d;

        /* JADX INFO: renamed from: e */
        int f186277e;

        /* JADX INFO: renamed from: f */
        boolean f186278f;

        /* JADX INFO: renamed from: g */
        int f186279g;

        /* JADX INFO: renamed from: h */
        int f186280h;

        Context() {
        }

        public String toString() {
            return String.format("%s[buffer=%s, currentLinePos=%s, eof=%s, ibitWorkArea=%s, lbitWorkArea=%s, modulus=%s, pos=%s, readPos=%s]", getClass().getSimpleName(), Arrays.toString(this.f186275c), Integer.valueOf(this.f186279g), Boolean.valueOf(this.f186278f), Integer.valueOf(this.f186273a), Long.valueOf(this.f186274b), Integer.valueOf(this.f186280h), Integer.valueOf(this.f186276d), Integer.valueOf(this.f186277e));
        }
    }

    protected BaseNCodec(int i3, int i4, int i5, int i6) {
        this.f186269b = i3;
        this.f186270c = i4;
        this.f186271d = (i5 <= 0 || i6 <= 0) ? 0 : (i5 / i4) * i4;
        this.f186272e = i6;
    }

    /* JADX INFO: renamed from: m */
    private byte[] m163823m(Context context) {
        byte[] bArr = context.f186275c;
        if (bArr == null) {
            context.f186275c = new byte[m163831j()];
            context.f186276d = 0;
            context.f186277e = 0;
        } else {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            context.f186275c = bArr2;
        }
        return context.f186275c;
    }

    /* JADX INFO: renamed from: a */
    int m163824a(Context context) {
        if (context.f186275c != null) {
            return context.f186276d - context.f186277e;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    protected boolean m163825b(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b3 : bArr) {
            if (61 == b3 || mo163822k(b3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    abstract void mo163820c(byte[] bArr, int i3, int i4, Context context);

    /* JADX INFO: renamed from: d */
    public byte[] m163826d(String str) {
        return m163827e(StringUtil.m164081c(str));
    }

    /* JADX INFO: renamed from: e */
    public byte[] m163827e(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Context context = new Context();
        mo163820c(bArr, 0, bArr.length, context);
        mo163820c(bArr, 0, -1, context);
        int i3 = context.f186276d;
        byte[] bArr2 = new byte[i3];
        m163832l(bArr2, 0, i3, context);
        return bArr2;
    }

    /* JADX INFO: renamed from: f */
    abstract void mo163821f(byte[] bArr, int i3, int i4, Context context);

    /* JADX INFO: renamed from: g */
    public byte[] m163828g(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Context context = new Context();
        mo163821f(bArr, 0, bArr.length, context);
        mo163821f(bArr, 0, -1, context);
        int i3 = context.f186276d - context.f186277e;
        byte[] bArr2 = new byte[i3];
        m163832l(bArr2, 0, i3, context);
        return bArr2;
    }

    /* JADX INFO: renamed from: h */
    public String m163829h(byte[] bArr) {
        return StringUtil.m164084f(m163828g(bArr));
    }

    /* JADX INFO: renamed from: i */
    protected byte[] m163830i(int i3, Context context) {
        byte[] bArr = context.f186275c;
        return (bArr == null || bArr.length < context.f186276d + i3) ? m163823m(context) : bArr;
    }

    /* JADX INFO: renamed from: j */
    protected int m163831j() {
        return Segment.SIZE;
    }

    /* JADX INFO: renamed from: k */
    protected abstract boolean mo163822k(byte b3);

    /* JADX INFO: renamed from: l */
    int m163832l(byte[] bArr, int i3, int i4, Context context) {
        if (context.f186275c == null) {
            return context.f186278f ? -1 : 0;
        }
        int iMin = Math.min(m163824a(context), i4);
        System.arraycopy(context.f186275c, context.f186277e, bArr, i3, iMin);
        int i5 = context.f186277e + iMin;
        context.f186277e = i5;
        if (i5 >= context.f186276d) {
            context.f186275c = null;
        }
        return iMin;
    }
}
