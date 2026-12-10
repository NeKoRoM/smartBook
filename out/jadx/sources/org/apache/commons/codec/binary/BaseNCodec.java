package org.apache.commons.codec.binary;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Objects;
import okio.Segment;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.CodecPolicy;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseNCodec implements BinaryEncoder, BinaryDecoder {

    /* JADX INFO: renamed from: h */
    protected static final CodecPolicy f184359h = CodecPolicy.LENIENT;

    /* JADX INFO: renamed from: i */
    static final byte[] f184360i = {Ascii.f52480CR, 10};

    /* JADX INFO: renamed from: a */
    protected final byte f184361a = 61;

    /* JADX INFO: renamed from: b */
    protected final byte f184362b;

    /* JADX INFO: renamed from: c */
    private final int f184363c;

    /* JADX INFO: renamed from: d */
    private final int f184364d;

    /* JADX INFO: renamed from: e */
    protected final int f184365e;

    /* JADX INFO: renamed from: f */
    private final int f184366f;

    /* JADX INFO: renamed from: g */
    private final CodecPolicy f184367g;

    /* JADX INFO: loaded from: classes5.dex */
    static class Context {

        /* JADX INFO: renamed from: a */
        int f184368a;

        /* JADX INFO: renamed from: b */
        long f184369b;

        /* JADX INFO: renamed from: c */
        byte[] f184370c;

        /* JADX INFO: renamed from: d */
        int f184371d;

        /* JADX INFO: renamed from: e */
        int f184372e;

        /* JADX INFO: renamed from: f */
        boolean f184373f;

        /* JADX INFO: renamed from: g */
        int f184374g;

        /* JADX INFO: renamed from: h */
        int f184375h;

        Context() {
        }

        public String toString() {
            return String.format("%s[buffer=%s, currentLinePos=%s, eof=%s, ibitWorkArea=%s, lbitWorkArea=%s, modulus=%s, pos=%s, readPos=%s]", getClass().getSimpleName(), Arrays.toString(this.f184370c), Integer.valueOf(this.f184374g), Boolean.valueOf(this.f184373f), Integer.valueOf(this.f184368a), Long.valueOf(this.f184369b), Integer.valueOf(this.f184375h), Integer.valueOf(this.f184371d), Integer.valueOf(this.f184372e));
        }
    }

    protected BaseNCodec(int i3, int i4, int i5, int i6, byte b3, CodecPolicy codecPolicy) {
        this.f184363c = i3;
        this.f184364d = i4;
        this.f184365e = (i5 <= 0 || i6 <= 0) ? 0 : (i5 / i4) * i4;
        this.f184366f = i6;
        this.f184362b = b3;
        Objects.requireNonNull(codecPolicy, "codecPolicy");
        this.f184367g = codecPolicy;
    }

    /* JADX INFO: renamed from: d */
    private static int m161988d(int i3, int i4) {
        return Integer.compare(i3 - Integer.MIN_VALUE, i4 - Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: f */
    private static int m161989f(int i3) {
        if (i3 >= 0) {
            if (i3 > 2147483639) {
                return i3;
            }
            return 2147483639;
        }
        throw new OutOfMemoryError("Unable to allocate array size: " + (((long) i3) & 4294967295L));
    }

    /* JADX INFO: renamed from: r */
    private static byte[] m161990r(Context context, int i3) {
        int length = context.f184370c.length * 2;
        if (m161988d(length, i3) < 0) {
            length = i3;
        }
        if (m161988d(length, 2147483639) > 0) {
            length = m161989f(i3);
        }
        byte[] bArr = new byte[length];
        byte[] bArr2 = context.f184370c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        context.f184370c = bArr;
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    int m161991c(Context context) {
        if (context.f184370c != null) {
            return context.f184371d - context.f184372e;
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    protected boolean m161992e(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        for (byte b3 : bArr) {
            if (this.f184362b == b3 || mo161979o(b3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    abstract void mo161977g(byte[] bArr, int i3, int i4, Context context);

    /* JADX INFO: renamed from: h */
    abstract void mo161978h(byte[] bArr, int i3, int i4, Context context);

    /* JADX INFO: renamed from: i */
    public byte[] m161993i(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? bArr : m161994j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: j */
    public byte[] m161994j(byte[] bArr, int i3, int i4) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Context context = new Context();
        mo161978h(bArr, i3, i4, context);
        mo161978h(bArr, i3, -1, context);
        int i5 = context.f184371d - context.f184372e;
        byte[] bArr2 = new byte[i5];
        m162000q(bArr2, 0, i5, context);
        return bArr2;
    }

    /* JADX INFO: renamed from: k */
    protected byte[] m161995k(int i3, Context context) {
        byte[] bArr = context.f184370c;
        if (bArr == null) {
            context.f184370c = new byte[Math.max(i3, m161996l())];
            context.f184371d = 0;
            context.f184372e = 0;
        } else {
            int i4 = context.f184371d;
            if ((i4 + i3) - bArr.length > 0) {
                return m161990r(context, i4 + i3);
            }
        }
        return context.f184370c;
    }

    /* JADX INFO: renamed from: l */
    protected int m161996l() {
        return Segment.SIZE;
    }

    /* JADX INFO: renamed from: m */
    public long m161997m(byte[] bArr) {
        int length = bArr.length;
        int i3 = this.f184363c;
        long j3 = ((long) (((length + i3) - 1) / i3)) * ((long) this.f184364d);
        int i4 = this.f184365e;
        return i4 > 0 ? j3 + ((((((long) i4) + j3) - 1) / ((long) i4)) * ((long) this.f184366f)) : j3;
    }

    /* JADX INFO: renamed from: n */
    boolean m161998n(Context context) {
        return context.f184370c != null;
    }

    /* JADX INFO: renamed from: o */
    protected abstract boolean mo161979o(byte b3);

    /* JADX INFO: renamed from: p */
    public boolean m161999p() {
        return this.f184367g == CodecPolicy.STRICT;
    }

    /* JADX INFO: renamed from: q */
    int m162000q(byte[] bArr, int i3, int i4, Context context) {
        if (context.f184370c == null) {
            return context.f184373f ? -1 : 0;
        }
        int iMin = Math.min(m161991c(context), i4);
        System.arraycopy(context.f184370c, context.f184372e, bArr, i3, iMin);
        int i5 = context.f184372e + iMin;
        context.f184372e = i5;
        if (i5 >= context.f184371d) {
            context.f184370c = null;
        }
        return iMin;
    }
}
