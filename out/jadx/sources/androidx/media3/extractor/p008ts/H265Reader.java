package androidx.media3.extractor.p008ts;

import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class H265Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final SeiReader f45400a;

    /* JADX INFO: renamed from: b */
    private String f45401b;

    /* JADX INFO: renamed from: c */
    private TrackOutput f45402c;

    /* JADX INFO: renamed from: d */
    private SampleReader f45403d;

    /* JADX INFO: renamed from: e */
    private boolean f45404e;

    /* JADX INFO: renamed from: l */
    private long f45411l;

    /* JADX INFO: renamed from: f */
    private final boolean[] f45405f = new boolean[3];

    /* JADX INFO: renamed from: g */
    private final NalUnitTargetBuffer f45406g = new NalUnitTargetBuffer(32, 128);

    /* JADX INFO: renamed from: h */
    private final NalUnitTargetBuffer f45407h = new NalUnitTargetBuffer(33, 128);

    /* JADX INFO: renamed from: i */
    private final NalUnitTargetBuffer f45408i = new NalUnitTargetBuffer(34, 128);

    /* JADX INFO: renamed from: j */
    private final NalUnitTargetBuffer f45409j = new NalUnitTargetBuffer(39, 128);

    /* JADX INFO: renamed from: k */
    private final NalUnitTargetBuffer f45410k = new NalUnitTargetBuffer(40, 128);

    /* JADX INFO: renamed from: m */
    private long f45412m = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: n */
    private final ParsableByteArray f45413n = new ParsableByteArray();

    /* JADX INFO: loaded from: classes14.dex */
    private static final class SampleReader {

        /* JADX INFO: renamed from: a */
        private final TrackOutput f45414a;

        /* JADX INFO: renamed from: b */
        private long f45415b;

        /* JADX INFO: renamed from: c */
        private boolean f45416c;

        /* JADX INFO: renamed from: d */
        private int f45417d;

        /* JADX INFO: renamed from: e */
        private long f45418e;

        /* JADX INFO: renamed from: f */
        private boolean f45419f;

        /* JADX INFO: renamed from: g */
        private boolean f45420g;

        /* JADX INFO: renamed from: h */
        private boolean f45421h;

        /* JADX INFO: renamed from: i */
        private boolean f45422i;

        /* JADX INFO: renamed from: j */
        private boolean f45423j;

        /* JADX INFO: renamed from: k */
        private long f45424k;

        /* JADX INFO: renamed from: l */
        private long f45425l;

        /* JADX INFO: renamed from: m */
        private boolean f45426m;

        public SampleReader(TrackOutput trackOutput) {
            this.f45414a = trackOutput;
        }

        /* JADX INFO: renamed from: c */
        private static boolean m38342c(int i3) {
            return (32 <= i3 && i3 <= 35) || i3 == 39;
        }

        /* JADX INFO: renamed from: d */
        private static boolean m38343d(int i3) {
            return i3 < 32 || i3 == 40;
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
        /* JADX INFO: renamed from: e */
        private void m38344e(int i3) {
            long j3 = this.f45425l;
            if (j3 == C16907C.TIME_UNSET) {
                return;
            }
            boolean z2 = this.f45426m;
            this.f45414a.mo35225f(j3, z2 ? 1 : 0, (int) (this.f45415b - this.f45424k), i3, null);
        }

        /* JADX INFO: renamed from: a */
        public void m38345a(long j3) {
            this.f45415b = j3;
            m38344e(0);
            this.f45422i = false;
        }

        /* JADX INFO: renamed from: b */
        public void m38346b(long j3, int i3, boolean z2) {
            if (this.f45423j && this.f45420g) {
                this.f45426m = this.f45416c;
                this.f45423j = false;
            } else if (this.f45421h || this.f45420g) {
                if (z2 && this.f45422i) {
                    m38344e(i3 + ((int) (j3 - this.f45415b)));
                }
                this.f45424k = this.f45415b;
                this.f45425l = this.f45418e;
                this.f45426m = this.f45416c;
                this.f45422i = true;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m38347f(byte[] bArr, int i3, int i4) {
            if (this.f45419f) {
                int i5 = this.f45417d;
                int i6 = (i3 + 2) - i5;
                if (i6 >= i4) {
                    this.f45417d = i5 + (i4 - i3);
                } else {
                    this.f45420g = (bArr[i6] & 128) != 0;
                    this.f45419f = false;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public void m38348g() {
            this.f45419f = false;
            this.f45420g = false;
            this.f45421h = false;
            this.f45422i = false;
            this.f45423j = false;
        }

        /* JADX INFO: renamed from: h */
        public void m38349h(long j3, int i3, int i4, long j4, boolean z2) {
            this.f45420g = false;
            this.f45421h = false;
            this.f45418e = j4;
            this.f45417d = 0;
            this.f45415b = j3;
            if (!m38343d(i4)) {
                if (this.f45422i && !this.f45423j) {
                    if (z2) {
                        m38344e(i3);
                    }
                    this.f45422i = false;
                }
                if (m38342c(i4)) {
                    this.f45421h = !this.f45423j;
                    this.f45423j = true;
                }
            }
            boolean z3 = i4 >= 16 && i4 <= 21;
            this.f45416c = z3;
            this.f45419f = z3 || i4 <= 9;
        }
    }

    public H265Reader(SeiReader seiReader) {
        this.f45400a = seiReader;
    }

    /* JADX INFO: renamed from: e */
    private void m38337e() {
        Assertions.m32648i(this.f45402c);
        Util.m32999i(this.f45403d);
    }

    /* JADX INFO: renamed from: f */
    private void m38338f(long j3, int i3, int i4, long j4) {
        this.f45403d.m38346b(j3, i3, this.f45404e);
        if (!this.f45404e) {
            this.f45406g.m38362b(i4);
            this.f45407h.m38362b(i4);
            this.f45408i.m38362b(i4);
            if (this.f45406g.m38363c() && this.f45407h.m38363c() && this.f45408i.m38363c()) {
                this.f45402c.mo35223d(m38340h(this.f45401b, this.f45406g, this.f45407h, this.f45408i));
                this.f45404e = true;
            }
        }
        if (this.f45409j.m38362b(i4)) {
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f45409j;
            this.f45413n.m32850S(this.f45409j.f45469d, NalUnitUtil.m33085q(nalUnitTargetBuffer.f45469d, nalUnitTargetBuffer.f45470e));
            this.f45413n.m32853V(5);
            this.f45400a.m38399a(j4, this.f45413n);
        }
        if (this.f45410k.m38362b(i4)) {
            NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f45410k;
            this.f45413n.m32850S(this.f45410k.f45469d, NalUnitUtil.m33085q(nalUnitTargetBuffer2.f45469d, nalUnitTargetBuffer2.f45470e));
            this.f45413n.m32853V(5);
            this.f45400a.m38399a(j4, this.f45413n);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m38339g(byte[] bArr, int i3, int i4) {
        this.f45403d.m38347f(bArr, i3, i4);
        if (!this.f45404e) {
            this.f45406g.m38361a(bArr, i3, i4);
            this.f45407h.m38361a(bArr, i3, i4);
            this.f45408i.m38361a(bArr, i3, i4);
        }
        this.f45409j.m38361a(bArr, i3, i4);
        this.f45410k.m38361a(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: h */
    private static Format m38340h(String str, NalUnitTargetBuffer nalUnitTargetBuffer, NalUnitTargetBuffer nalUnitTargetBuffer2, NalUnitTargetBuffer nalUnitTargetBuffer3) {
        int i3 = nalUnitTargetBuffer.f45470e;
        byte[] bArr = new byte[nalUnitTargetBuffer2.f45470e + i3 + nalUnitTargetBuffer3.f45470e];
        System.arraycopy(nalUnitTargetBuffer.f45469d, 0, bArr, 0, i3);
        System.arraycopy(nalUnitTargetBuffer2.f45469d, 0, bArr, nalUnitTargetBuffer.f45470e, nalUnitTargetBuffer2.f45470e);
        System.arraycopy(nalUnitTargetBuffer3.f45469d, 0, bArr, nalUnitTargetBuffer.f45470e + nalUnitTargetBuffer2.f45470e, nalUnitTargetBuffer3.f45470e);
        NalUnitUtil.H265SpsData h265SpsDataM33076h = NalUnitUtil.m33076h(nalUnitTargetBuffer2.f45469d, 3, nalUnitTargetBuffer2.f45470e);
        return new Format.Builder().m31897W(str).m31909i0("video/hevc").m31886L(CodecSpecificDataUtil.m32673c(h265SpsDataM33076h.f39985a, h265SpsDataM33076h.f39986b, h265SpsDataM33076h.f39987c, h265SpsDataM33076h.f39988d, h265SpsDataM33076h.f39992h, h265SpsDataM33076h.f39993i)).m31916p0(h265SpsDataM33076h.f39995k).m31895U(h265SpsDataM33076h.f39996l).m31887M(new ColorInfo.Builder().m31800d(h265SpsDataM33076h.f39998n).m31799c(h265SpsDataM33076h.f39999o).m31801e(h265SpsDataM33076h.f40000p).m31803g(h265SpsDataM33076h.f39990f + 8).m31798b(h265SpsDataM33076h.f39991g + 8).m31797a()).m31905e0(h265SpsDataM33076h.f39997m).m31898X(Collections.singletonList(bArr)).m31882H();
    }

    /* JADX INFO: renamed from: i */
    private void m38341i(long j3, int i3, int i4, long j4) {
        this.f45403d.m38349h(j3, i3, i4, j4, this.f45404e);
        if (!this.f45404e) {
            this.f45406g.m38365e(i4);
            this.f45407h.m38365e(i4);
            this.f45408i.m38365e(i4);
        }
        this.f45409j.m38365e(i4);
        this.f45410k.m38365e(i4);
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        m38337e();
        while (parsableByteArray.m32854a() > 0) {
            int iM32858f = parsableByteArray.m32858f();
            int iM32859g = parsableByteArray.m32859g();
            byte[] bArrM32857e = parsableByteArray.m32857e();
            this.f45411l += (long) parsableByteArray.m32854a();
            this.f45402c.mo35221b(parsableByteArray, parsableByteArray.m32854a());
            while (iM32858f < iM32859g) {
                int iM33071c = NalUnitUtil.m33071c(bArrM32857e, iM32858f, iM32859g, this.f45405f);
                if (iM33071c == iM32859g) {
                    m38339g(bArrM32857e, iM32858f, iM32859g);
                    return;
                }
                int iM33073e = NalUnitUtil.m33073e(bArrM32857e, iM33071c);
                int i3 = iM33071c - iM32858f;
                if (i3 > 0) {
                    m38339g(bArrM32857e, iM32858f, iM33071c);
                }
                int i4 = iM32859g - iM33071c;
                long j3 = this.f45411l - ((long) i4);
                m38338f(j3, i4, i3 < 0 ? -i3 : 0, this.f45412m);
                m38341i(j3, i4, iM33073e, this.f45412m);
                iM32858f = iM33071c + 3;
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f45412m = j3;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45401b = trackIdGenerator.m38436b();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m38437c(), 2);
        this.f45402c = trackOutputTrack;
        this.f45403d = new SampleReader(trackOutputTrack);
        this.f45400a.m38400b(extractorOutput, trackIdGenerator);
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
        m38337e();
        if (z2) {
            this.f45403d.m38345a(this.f45411l);
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45411l = 0L;
        this.f45412m = C16907C.TIME_UNSET;
        NalUnitUtil.m33069a(this.f45405f);
        this.f45406g.m38364d();
        this.f45407h.m38364d();
        this.f45408i.m38364d();
        this.f45409j.m38364d();
        this.f45410k.m38364d();
        SampleReader sampleReader = this.f45403d;
        if (sampleReader != null) {
            sampleReader.m38348g();
        }
    }
}
