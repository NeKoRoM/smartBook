package androidx.media3.extractor.p008ts;

import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class H262Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: q */
    private static final double[] f45302q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a */
    private String f45303a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f45304b;

    /* JADX INFO: renamed from: c */
    private final UserDataReader f45305c;

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f45306d;

    /* JADX INFO: renamed from: e */
    private final NalUnitTargetBuffer f45307e;

    /* JADX INFO: renamed from: f */
    private final boolean[] f45308f;

    /* JADX INFO: renamed from: g */
    private final CsdBuffer f45309g;

    /* JADX INFO: renamed from: h */
    private long f45310h;

    /* JADX INFO: renamed from: i */
    private boolean f45311i;

    /* JADX INFO: renamed from: j */
    private boolean f45312j;

    /* JADX INFO: renamed from: k */
    private long f45313k;

    /* JADX INFO: renamed from: l */
    private long f45314l;

    /* JADX INFO: renamed from: m */
    private long f45315m;

    /* JADX INFO: renamed from: n */
    private long f45316n;

    /* JADX INFO: renamed from: o */
    private boolean f45317o;

    /* JADX INFO: renamed from: p */
    private boolean f45318p;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class CsdBuffer {

        /* JADX INFO: renamed from: e */
        private static final byte[] f45319e = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f45320a;

        /* JADX INFO: renamed from: b */
        public int f45321b;

        /* JADX INFO: renamed from: c */
        public int f45322c;

        /* JADX INFO: renamed from: d */
        public byte[] f45323d;

        public CsdBuffer(int i3) {
            this.f45323d = new byte[i3];
        }

        /* JADX INFO: renamed from: a */
        public void m38307a(byte[] bArr, int i3, int i4) {
            if (this.f45320a) {
                int i5 = i4 - i3;
                byte[] bArr2 = this.f45323d;
                int length = bArr2.length;
                int i6 = this.f45321b;
                if (length < i6 + i5) {
                    this.f45323d = Arrays.copyOf(bArr2, (i6 + i5) * 2);
                }
                System.arraycopy(bArr, i3, this.f45323d, this.f45321b, i5);
                this.f45321b += i5;
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m38308b(int i3, int i4) {
            if (this.f45320a) {
                int i5 = this.f45321b - i4;
                this.f45321b = i5;
                if (this.f45322c != 0 || i3 != 181) {
                    this.f45320a = false;
                    return true;
                }
                this.f45322c = i5;
            } else if (i3 == 179) {
                this.f45320a = true;
            }
            byte[] bArr = f45319e;
            m38307a(bArr, 0, bArr.length);
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m38309c() {
            this.f45320a = false;
            this.f45321b = 0;
            this.f45322c = 0;
        }
    }

    public H262Reader() {
        this(null);
    }

    H262Reader(UserDataReader userDataReader) {
        this.f45305c = userDataReader;
        this.f45308f = new boolean[4];
        this.f45309g = new CsdBuffer(128);
        if (userDataReader != null) {
            this.f45307e = new NalUnitTargetBuffer(178, 128);
            this.f45306d = new ParsableByteArray();
        } else {
            this.f45307e = null;
            this.f45306d = null;
        }
        this.f45314l = C16907C.TIME_UNSET;
        this.f45316n = C16907C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX INFO: renamed from: e */
    private static Pair m38306e(CsdBuffer csdBuffer, String str) {
        float f3;
        int i3;
        float f4;
        int i4;
        long j3;
        double[] dArr;
        double d3;
        int i5;
        int i6;
        byte[] bArrCopyOf = Arrays.copyOf(csdBuffer.f45323d, csdBuffer.f45321b);
        int i7 = bArrCopyOf[4] & 255;
        byte b3 = bArrCopyOf[5];
        int i8 = (i7 << 4) | ((b3 & 255) >> 4);
        int i9 = ((b3 & Ascii.f52489SI) << 8) | (bArrCopyOf[6] & 255);
        int i10 = (bArrCopyOf[7] & 240) >> 4;
        if (i10 == 2) {
            f3 = i9 * 4;
            i3 = i8 * 3;
        } else {
            if (i10 != 3) {
                if (i10 != 4) {
                    f4 = 1.0f;
                } else {
                    f3 = i9 * 121;
                    i3 = i8 * 100;
                }
                Format formatM31882H = new Format.Builder().m31897W(str).m31909i0(MimeTypes.VIDEO_MPEG2).m31916p0(i8).m31895U(i9).m31905e0(f4).m31898X(Collections.singletonList(bArrCopyOf)).m31882H();
                i4 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
                if (i4 >= 0) {
                    dArr = f45302q;
                    if (i4 < dArr.length) {
                        d3 = dArr[i4];
                        byte b4 = bArrCopyOf[csdBuffer.f45322c + 9];
                        i5 = (b4 & 96) >> 5;
                        i6 = b4 & Ascii.f52492US;
                        if (i5 != i6) {
                            d3 *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                        }
                        j3 = (long) (1000000.0d / d3);
                    } else {
                        j3 = 0;
                    }
                } else {
                    j3 = 0;
                }
                return Pair.create(formatM31882H, Long.valueOf(j3));
            }
            f3 = i9 * 16;
            i3 = i8 * 9;
        }
        f4 = f3 / i3;
        Format formatM31882H2 = new Format.Builder().m31897W(str).m31909i0(MimeTypes.VIDEO_MPEG2).m31916p0(i8).m31895U(i9).m31905e0(f4).m31898X(Collections.singletonList(bArrCopyOf)).m31882H();
        i4 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
        if (i4 >= 0) {
            dArr = f45302q;
            if (i4 < dArr.length) {
                d3 = dArr[i4];
                byte b5 = bArrCopyOf[csdBuffer.f45322c + 9];
                i5 = (b5 & 96) >> 5;
                i6 = b5 & Ascii.f52492US;
                if (i5 != i6) {
                    d3 *= (((double) i5) + 1.0d) / ((double) (i6 + 1));
                }
                j3 = (long) (1000000.0d / d3);
            } else {
                j3 = 0;
            }
        } else {
            j3 = 0;
        }
        return Pair.create(formatM31882H2, Long.valueOf(j3));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0112  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        int i3;
        Assertions.m32648i(this.f45304b);
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        byte[] bArrM32857e = parsableByteArray.m32857e();
        this.f45310h += (long) parsableByteArray.m32854a();
        this.f45304b.mo35221b(parsableByteArray, parsableByteArray.m32854a());
        while (true) {
            int iM33071c = NalUnitUtil.m33071c(bArrM32857e, iM32858f, iM32859g, this.f45308f);
            if (iM33071c == iM32859g) {
                break;
            }
            int i4 = iM33071c + 3;
            int i5 = parsableByteArray.m32857e()[i4] & 255;
            int i6 = iM33071c - iM32858f;
            if (!this.f45312j) {
                if (i6 > 0) {
                    this.f45309g.m38307a(bArrM32857e, iM32858f, iM33071c);
                }
                if (this.f45309g.m38308b(i5, i6 < 0 ? -i6 : 0)) {
                    Pair pairM38306e = m38306e(this.f45309g, (String) Assertions.m32644e(this.f45303a));
                    this.f45304b.mo35223d((Format) pairM38306e.first);
                    this.f45313k = ((Long) pairM38306e.second).longValue();
                    this.f45312j = true;
                }
            }
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f45307e;
            if (nalUnitTargetBuffer != null) {
                if (i6 > 0) {
                    nalUnitTargetBuffer.m38361a(bArrM32857e, iM32858f, iM33071c);
                    i3 = 0;
                } else {
                    i3 = -i6;
                }
                if (this.f45307e.m38362b(i3)) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f45307e;
                    ((ParsableByteArray) Util.m32999i(this.f45306d)).m32850S(this.f45307e.f45469d, NalUnitUtil.m33085q(nalUnitTargetBuffer2.f45469d, nalUnitTargetBuffer2.f45470e));
                    ((UserDataReader) Util.m32999i(this.f45305c)).m38442a(this.f45316n, this.f45306d);
                }
                if (i5 == 178 && parsableByteArray.m32857e()[iM33071c + 2] == 1) {
                    this.f45307e.m38365e(i5);
                }
            }
            if (i5 == 0 || i5 == 179) {
                int i7 = iM32859g - iM33071c;
                if (this.f45318p && this.f45312j) {
                    long j3 = this.f45316n;
                    if (j3 != C16907C.TIME_UNSET) {
                        this.f45304b.mo35225f(j3, this.f45317o ? 1 : 0, ((int) (this.f45310h - this.f45315m)) - i7, i7, null);
                    }
                }
                if (!this.f45311i || this.f45318p) {
                    this.f45315m = this.f45310h - ((long) i7);
                    long j4 = this.f45314l;
                    if (j4 == C16907C.TIME_UNSET) {
                        long j5 = this.f45316n;
                        j4 = j5 != C16907C.TIME_UNSET ? j5 + this.f45313k : -9223372036854775807L;
                    }
                    this.f45316n = j4;
                    this.f45317o = false;
                    this.f45314l = C16907C.TIME_UNSET;
                    this.f45311i = true;
                }
                this.f45318p = i5 == 0;
            } else if (i5 == 184) {
                this.f45317o = true;
            }
            iM32858f = i4;
        }
        if (!this.f45312j) {
            this.f45309g.m38307a(bArrM32857e, iM32858f, iM32859g);
        }
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f45307e;
        if (nalUnitTargetBuffer3 != null) {
            nalUnitTargetBuffer3.m38361a(bArrM32857e, iM32858f, iM32859g);
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        this.f45314l = j3;
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45303a = trackIdGenerator.m38436b();
        this.f45304b = extractorOutput.track(trackIdGenerator.m38437c(), 2);
        UserDataReader userDataReader = this.f45305c;
        if (userDataReader != null) {
            userDataReader.m38443b(extractorOutput, trackIdGenerator);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
        Assertions.m32648i(this.f45304b);
        if (z2) {
            boolean z3 = this.f45317o;
            this.f45304b.mo35225f(this.f45316n, z3 ? 1 : 0, (int) (this.f45310h - this.f45315m), 0, null);
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        NalUnitUtil.m33069a(this.f45308f);
        this.f45309g.m38309c();
        NalUnitTargetBuffer nalUnitTargetBuffer = this.f45307e;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.m38364d();
        }
        this.f45310h = 0L;
        this.f45311i = false;
        this.f45314l = C16907C.TIME_UNSET;
        this.f45316n = C16907C.TIME_UNSET;
    }
}
