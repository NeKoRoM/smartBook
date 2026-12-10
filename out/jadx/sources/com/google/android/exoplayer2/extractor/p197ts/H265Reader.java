package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class H265Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final SeiReader f76100a;

    /* JADX INFO: renamed from: b */
    private String f76101b;

    /* JADX INFO: renamed from: c */
    private TrackOutput f76102c;

    /* JADX INFO: renamed from: d */
    private SampleReader f76103d;

    /* JADX INFO: renamed from: e */
    private boolean f76104e;

    /* JADX INFO: renamed from: l */
    private long f76111l;

    /* JADX INFO: renamed from: f */
    private final boolean[] f76105f = new boolean[3];

    /* JADX INFO: renamed from: g */
    private final NalUnitTargetBuffer f76106g = new NalUnitTargetBuffer(32, 128);

    /* JADX INFO: renamed from: h */
    private final NalUnitTargetBuffer f76107h = new NalUnitTargetBuffer(33, 128);

    /* JADX INFO: renamed from: i */
    private final NalUnitTargetBuffer f76108i = new NalUnitTargetBuffer(34, 128);

    /* JADX INFO: renamed from: j */
    private final NalUnitTargetBuffer f76109j = new NalUnitTargetBuffer(39, 128);

    /* JADX INFO: renamed from: k */
    private final NalUnitTargetBuffer f76110k = new NalUnitTargetBuffer(40, 128);

    /* JADX INFO: renamed from: m */
    private long f76112m = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: n */
    private final ParsableByteArray f76113n = new ParsableByteArray();

    /* JADX INFO: loaded from: classes7.dex */
    private static final class SampleReader {

        /* JADX INFO: renamed from: a */
        private final TrackOutput f76114a;

        /* JADX INFO: renamed from: b */
        private long f76115b;

        /* JADX INFO: renamed from: c */
        private boolean f76116c;

        /* JADX INFO: renamed from: d */
        private int f76117d;

        /* JADX INFO: renamed from: e */
        private long f76118e;

        /* JADX INFO: renamed from: f */
        private boolean f76119f;

        /* JADX INFO: renamed from: g */
        private boolean f76120g;

        /* JADX INFO: renamed from: h */
        private boolean f76121h;

        /* JADX INFO: renamed from: i */
        private boolean f76122i;

        /* JADX INFO: renamed from: j */
        private boolean f76123j;

        /* JADX INFO: renamed from: k */
        private long f76124k;

        /* JADX INFO: renamed from: l */
        private long f76125l;

        /* JADX INFO: renamed from: m */
        private boolean f76126m;

        public SampleReader(TrackOutput trackOutput) {
            this.f76114a = trackOutput;
        }

        /* JADX INFO: renamed from: b */
        private static boolean m69905b(int i3) {
            return (32 <= i3 && i3 <= 35) || i3 == 39;
        }

        /* JADX INFO: renamed from: c */
        private static boolean m69906c(int i3) {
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
        /* JADX INFO: renamed from: d */
        private void m69907d(int i3) {
            long j3 = this.f76125l;
            if (j3 == C16907C.TIME_UNSET) {
                return;
            }
            boolean z2 = this.f76126m;
            this.f76114a.mo69333e(j3, z2 ? 1 : 0, (int) (this.f76115b - this.f76124k), i3, null);
        }

        /* JADX INFO: renamed from: a */
        public void m69908a(long j3, int i3, boolean z2) {
            if (this.f76123j && this.f76120g) {
                this.f76126m = this.f76116c;
                this.f76123j = false;
            } else if (this.f76121h || this.f76120g) {
                if (z2 && this.f76122i) {
                    m69907d(i3 + ((int) (j3 - this.f76115b)));
                }
                this.f76124k = this.f76115b;
                this.f76125l = this.f76118e;
                this.f76126m = this.f76116c;
                this.f76122i = true;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m69909e(byte[] bArr, int i3, int i4) {
            if (this.f76119f) {
                int i5 = this.f76117d;
                int i6 = (i3 + 2) - i5;
                if (i6 >= i4) {
                    this.f76117d = i5 + (i4 - i3);
                } else {
                    this.f76120g = (bArr[i6] & 128) != 0;
                    this.f76119f = false;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m69910f() {
            this.f76119f = false;
            this.f76120g = false;
            this.f76121h = false;
            this.f76122i = false;
            this.f76123j = false;
        }

        /* JADX INFO: renamed from: g */
        public void m69911g(long j3, int i3, int i4, long j4, boolean z2) {
            this.f76120g = false;
            this.f76121h = false;
            this.f76118e = j4;
            this.f76117d = 0;
            this.f76115b = j3;
            if (!m69906c(i4)) {
                if (this.f76122i && !this.f76123j) {
                    if (z2) {
                        m69907d(i3);
                    }
                    this.f76122i = false;
                }
                if (m69905b(i4)) {
                    this.f76121h = !this.f76123j;
                    this.f76123j = true;
                }
            }
            boolean z3 = i4 >= 16 && i4 <= 21;
            this.f76116c = z3;
            this.f76119f = z3 || i4 <= 9;
        }
    }

    public H265Reader(SeiReader seiReader) {
        this.f76100a = seiReader;
    }

    /* JADX INFO: renamed from: a */
    private void m69900a() {
        Assertions.m73590i(this.f76102c);
        Util.m74036j(this.f76103d);
    }

    /* JADX INFO: renamed from: e */
    private void m69901e(long j3, int i3, int i4, long j4) {
        this.f76103d.m69908a(j3, i3, this.f76104e);
        if (!this.f76104e) {
            this.f76106g.m69924b(i4);
            this.f76107h.m69924b(i4);
            this.f76108i.m69924b(i4);
            if (this.f76106g.m69925c() && this.f76107h.m69925c() && this.f76108i.m69925c()) {
                this.f76102c.mo69332d(m69903g(this.f76101b, this.f76106g, this.f76107h, this.f76108i));
                this.f76104e = true;
            }
        }
        if (this.f76109j.m69924b(i4)) {
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f76109j;
            this.f76113n.m73851S(this.f76109j.f76169d, NalUnitUtil.m73801q(nalUnitTargetBuffer.f76169d, nalUnitTargetBuffer.f76170e));
            this.f76113n.m73854V(5);
            this.f76100a.m69961a(j4, this.f76113n);
        }
        if (this.f76110k.m69924b(i4)) {
            NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f76110k;
            this.f76113n.m73851S(this.f76110k.f76169d, NalUnitUtil.m73801q(nalUnitTargetBuffer2.f76169d, nalUnitTargetBuffer2.f76170e));
            this.f76113n.m73854V(5);
            this.f76100a.m69961a(j4, this.f76113n);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m69902f(byte[] bArr, int i3, int i4) {
        this.f76103d.m69909e(bArr, i3, i4);
        if (!this.f76104e) {
            this.f76106g.m69923a(bArr, i3, i4);
            this.f76107h.m69923a(bArr, i3, i4);
            this.f76108i.m69923a(bArr, i3, i4);
        }
        this.f76109j.m69923a(bArr, i3, i4);
        this.f76110k.m69923a(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: g */
    private static Format m69903g(String str, NalUnitTargetBuffer nalUnitTargetBuffer, NalUnitTargetBuffer nalUnitTargetBuffer2, NalUnitTargetBuffer nalUnitTargetBuffer3) {
        int i3 = nalUnitTargetBuffer.f76170e;
        byte[] bArr = new byte[nalUnitTargetBuffer2.f76170e + i3 + nalUnitTargetBuffer3.f76170e];
        System.arraycopy(nalUnitTargetBuffer.f76169d, 0, bArr, 0, i3);
        System.arraycopy(nalUnitTargetBuffer2.f76169d, 0, bArr, nalUnitTargetBuffer.f76170e, nalUnitTargetBuffer2.f76170e);
        System.arraycopy(nalUnitTargetBuffer3.f76169d, 0, bArr, nalUnitTargetBuffer.f76170e + nalUnitTargetBuffer2.f76170e, nalUnitTargetBuffer3.f76170e);
        NalUnitUtil.H265SpsData h265SpsDataM73792h = NalUnitUtil.m73792h(nalUnitTargetBuffer2.f76169d, 3, nalUnitTargetBuffer2.f76170e);
        return new Format.Builder().m67622U(str).m67634g0("video/hevc").m67612K(CodecSpecificDataUtil.m73615c(h265SpsDataM73792h.f80521a, h265SpsDataM73792h.f80522b, h265SpsDataM73792h.f80523c, h265SpsDataM73792h.f80524d, h265SpsDataM73792h.f80528h, h265SpsDataM73792h.f80529i)).m67641n0(h265SpsDataM73792h.f80531k).m67620S(h265SpsDataM73792h.f80532l).m67630c0(h265SpsDataM73792h.f80533m).m67623V(Collections.singletonList(bArr)).m67608G();
    }

    /* JADX INFO: renamed from: h */
    private void m69904h(long j3, int i3, int i4, long j4) {
        this.f76103d.m69911g(j3, i3, i4, j4, this.f76104e);
        if (!this.f76104e) {
            this.f76106g.m69927e(i4);
            this.f76107h.m69927e(i4);
            this.f76108i.m69927e(i4);
        }
        this.f76109j.m69927e(i4);
        this.f76110k.m69927e(i4);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f76112m = j3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        m69900a();
        while (parsableByteArray.m73855a() > 0) {
            int iM73859f = parsableByteArray.m73859f();
            int iM73860g = parsableByteArray.m73860g();
            byte[] bArrM73858e = parsableByteArray.m73858e();
            this.f76111l += (long) parsableByteArray.m73855a();
            this.f76102c.mo69331c(parsableByteArray, parsableByteArray.m73855a());
            while (iM73859f < iM73860g) {
                int iM73787c = NalUnitUtil.m73787c(bArrM73858e, iM73859f, iM73860g, this.f76105f);
                if (iM73787c == iM73860g) {
                    m69902f(bArrM73858e, iM73859f, iM73860g);
                    return;
                }
                int iM73789e = NalUnitUtil.m73789e(bArrM73858e, iM73787c);
                int i3 = iM73787c - iM73859f;
                if (i3 > 0) {
                    m69902f(bArrM73858e, iM73859f, iM73787c);
                }
                int i4 = iM73860g - iM73787c;
                long j3 = this.f76111l - ((long) i4);
                m69901e(j3, i4, i3 < 0 ? -i3 : 0, this.f76112m);
                m69904h(j3, i4, iM73789e, this.f76112m);
                iM73859f = iM73787c + 3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f76101b = trackIdGenerator.m69998b();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m69999c(), 2);
        this.f76102c = trackOutputTrack;
        this.f76103d = new SampleReader(trackOutputTrack);
        this.f76100a.m69962b(extractorOutput, trackIdGenerator);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f76111l = 0L;
        this.f76112m = C16907C.TIME_UNSET;
        NalUnitUtil.m73785a(this.f76105f);
        this.f76106g.m69926d();
        this.f76107h.m69926d();
        this.f76108i.m69926d();
        this.f76109j.m69926d();
        this.f76110k.m69926d();
        SampleReader sampleReader = this.f76103d;
        if (sampleReader != null) {
            sampleReader.m69910f();
        }
    }
}
