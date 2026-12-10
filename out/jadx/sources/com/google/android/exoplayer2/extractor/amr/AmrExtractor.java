package com.google.android.exoplayer2.extractor.amr;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC9870e;
import com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class AmrExtractor implements Extractor {

    /* JADX INFO: renamed from: r */
    private static final int[] f75357r;

    /* JADX INFO: renamed from: u */
    private static final int f75360u;

    /* JADX INFO: renamed from: a */
    private final byte[] f75361a;

    /* JADX INFO: renamed from: b */
    private final int f75362b;

    /* JADX INFO: renamed from: c */
    private boolean f75363c;

    /* JADX INFO: renamed from: d */
    private long f75364d;

    /* JADX INFO: renamed from: e */
    private int f75365e;

    /* JADX INFO: renamed from: f */
    private int f75366f;

    /* JADX INFO: renamed from: g */
    private boolean f75367g;

    /* JADX INFO: renamed from: h */
    private long f75368h;

    /* JADX INFO: renamed from: i */
    private int f75369i;

    /* JADX INFO: renamed from: j */
    private int f75370j;

    /* JADX INFO: renamed from: k */
    private long f75371k;

    /* JADX INFO: renamed from: l */
    private ExtractorOutput f75372l;

    /* JADX INFO: renamed from: m */
    private TrackOutput f75373m;

    /* JADX INFO: renamed from: n */
    private SeekMap f75374n;

    /* JADX INFO: renamed from: o */
    private boolean f75375o;

    /* JADX INFO: renamed from: p */
    public static final ExtractorsFactory f75355p = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.amr.a
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo69324a(Uri uri, Map map) {
            return AbstractC9870e.m69457a(this, uri, map);
        }

        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return AmrExtractor.m69410l();
        }
    };

    /* JADX INFO: renamed from: q */
    private static final int[] f75356q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s */
    private static final byte[] f75358s = Util.m74034i0("#!AMR\n");

    /* JADX INFO: renamed from: t */
    private static final byte[] f75359t = Util.m74034i0("#!AMR-WB\n");

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f75357r = iArr;
        f75360u = iArr[8];
    }

    public AmrExtractor() {
        this(0);
    }

    public AmrExtractor(int i3) {
        this.f75362b = (i3 & 2) != 0 ? i3 | 1 : i3;
        this.f75361a = new byte[1];
        this.f75369i = -1;
    }

    /* JADX INFO: renamed from: b */
    private void m69403b() {
        Assertions.m73590i(this.f75373m);
        Util.m74036j(this.f75372l);
    }

    /* JADX INFO: renamed from: f */
    private static int m69404f(int i3, long j3) {
        return (int) ((((long) i3) * 8000000) / j3);
    }

    /* JADX INFO: renamed from: g */
    private SeekMap m69405g(long j3, boolean z2) {
        return new ConstantBitrateSeekMap(j3, this.f75368h, m69404f(this.f75369i, 20000L), this.f75369i, z2);
    }

    /* JADX INFO: renamed from: h */
    private int m69406h(int i3) throws ParserException {
        if (m69408j(i3)) {
            return this.f75363c ? f75357r[i3] : f75356q[i3];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f75363c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i3);
        throw ParserException.m67974a(sb.toString(), null);
    }

    /* JADX INFO: renamed from: i */
    private boolean m69407i(int i3) {
        return !this.f75363c && (i3 < 12 || i3 > 14);
    }

    /* JADX INFO: renamed from: j */
    private boolean m69408j(int i3) {
        return i3 >= 0 && i3 <= 15 && (m69409k(i3) || m69407i(i3));
    }

    /* JADX INFO: renamed from: k */
    private boolean m69409k(int i3) {
        return this.f75363c && (i3 < 10 || i3 > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Extractor[] m69410l() {
        return new Extractor[]{new AmrExtractor()};
    }

    /* JADX INFO: renamed from: m */
    private void m69411m() {
        if (this.f75375o) {
            return;
        }
        this.f75375o = true;
        boolean z2 = this.f75363c;
        this.f75373m.mo69332d(new Format.Builder().m67634g0(z2 ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB).m67626Y(f75360u).m67611J(1).m67635h0(z2 ? 16000 : 8000).m67608G());
    }

    /* JADX INFO: renamed from: n */
    private void m69412n(long j3, int i3) {
        int i4;
        if (this.f75367g) {
            return;
        }
        int i5 = this.f75362b;
        if ((i5 & 1) == 0 || j3 == -1 || !((i4 = this.f75369i) == -1 || i4 == this.f75365e)) {
            SeekMap.Unseekable unseekable = new SeekMap.Unseekable(C16907C.TIME_UNSET);
            this.f75374n = unseekable;
            this.f75372l.mo69328e(unseekable);
            this.f75367g = true;
            return;
        }
        if (this.f75370j >= 20 || i3 == -1) {
            SeekMap seekMapM69405g = m69405g(j3, (i5 & 2) != 0);
            this.f75374n = seekMapM69405g;
            this.f75372l.mo69328e(seekMapM69405g);
            this.f75367g = true;
        }
    }

    /* JADX INFO: renamed from: o */
    private static boolean m69413o(ExtractorInput extractorInput, byte[] bArr) {
        extractorInput.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        extractorInput.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: renamed from: p */
    private int m69414p(ExtractorInput extractorInput) throws ParserException {
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f75361a, 0, 1);
        byte b3 = this.f75361a[0];
        if ((b3 & 131) <= 0) {
            return m69406h((b3 >> 3) & 15);
        }
        throw ParserException.m67974a("Invalid padding bits for frame header " + ((int) b3), null);
    }

    /* JADX INFO: renamed from: q */
    private boolean m69415q(ExtractorInput extractorInput) {
        byte[] bArr = f75358s;
        if (m69413o(extractorInput, bArr)) {
            this.f75363c = false;
            extractorInput.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = f75359t;
        if (!m69413o(extractorInput, bArr2)) {
            return false;
        }
        this.f75363c = true;
        extractorInput.skipFully(bArr2.length);
        return true;
    }

    /* JADX INFO: renamed from: r */
    private int m69416r(ExtractorInput extractorInput) throws ParserException {
        if (this.f75366f == 0) {
            try {
                int iM69414p = m69414p(extractorInput);
                this.f75365e = iM69414p;
                this.f75366f = iM69414p;
                if (this.f75369i == -1) {
                    this.f75368h = extractorInput.getPosition();
                    this.f75369i = this.f75365e;
                }
                if (this.f75369i == this.f75365e) {
                    this.f75370j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iMo69330b = this.f75373m.mo69330b(extractorInput, this.f75366f, true);
        if (iMo69330b == -1) {
            return -1;
        }
        int i3 = this.f75366f - iMo69330b;
        this.f75366f = i3;
        if (i3 > 0) {
            return 0;
        }
        this.f75373m.mo69333e(this.f75371k + this.f75364d, 1, this.f75365e, 0, null);
        this.f75364d += 20000;
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public void mo69335c(ExtractorOutput extractorOutput) {
        this.f75372l = extractorOutput;
        this.f75373m = extractorOutput.track(0, 1);
        extractorOutput.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo69336d(ExtractorInput extractorInput) {
        return m69415q(extractorInput);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public int mo69337e(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        m69403b();
        if (extractorInput.getPosition() == 0 && !m69415q(extractorInput)) {
            throw ParserException.m67974a("Could not find AMR header.", null);
        }
        m69411m();
        int iM69416r = m69416r(extractorInput);
        m69412n(extractorInput.getLength(), iM69416r);
        return iM69416r;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f75364d = 0L;
        this.f75365e = 0;
        this.f75366f = 0;
        if (j3 != 0) {
            SeekMap seekMap = this.f75374n;
            if (seekMap instanceof ConstantBitrateSeekMap) {
                this.f75371k = ((ConstantBitrateSeekMap) seekMap).m69310c(j3);
                return;
            }
        }
        this.f75371k = 0L;
    }
}
