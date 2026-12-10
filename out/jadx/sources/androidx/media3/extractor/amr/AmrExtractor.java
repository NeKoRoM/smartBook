package androidx.media3.extractor.amr;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.AbstractC3082f;
import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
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

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class AmrExtractor implements Extractor {

    /* JADX INFO: renamed from: r */
    private static final int[] f44135r;

    /* JADX INFO: renamed from: u */
    private static final int f44138u;

    /* JADX INFO: renamed from: a */
    private final byte[] f44139a;

    /* JADX INFO: renamed from: b */
    private final int f44140b;

    /* JADX INFO: renamed from: c */
    private boolean f44141c;

    /* JADX INFO: renamed from: d */
    private long f44142d;

    /* JADX INFO: renamed from: e */
    private int f44143e;

    /* JADX INFO: renamed from: f */
    private int f44144f;

    /* JADX INFO: renamed from: g */
    private boolean f44145g;

    /* JADX INFO: renamed from: h */
    private long f44146h;

    /* JADX INFO: renamed from: i */
    private int f44147i;

    /* JADX INFO: renamed from: j */
    private int f44148j;

    /* JADX INFO: renamed from: k */
    private long f44149k;

    /* JADX INFO: renamed from: l */
    private ExtractorOutput f44150l;

    /* JADX INFO: renamed from: m */
    private TrackOutput f44151m;

    /* JADX INFO: renamed from: n */
    private SeekMap f44152n;

    /* JADX INFO: renamed from: o */
    private boolean f44153o;

    /* JADX INFO: renamed from: p */
    public static final ExtractorsFactory f44133p = new ExtractorsFactory() { // from class: androidx.media3.extractor.amr.a
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: a */
        public /* synthetic */ Extractor[] mo36365a(Uri uri, Map map) {
            return AbstractC3082f.m37407a(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return AmrExtractor.m37359m();
        }
    };

    /* JADX INFO: renamed from: q */
    private static final int[] f44134q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s */
    private static final byte[] f44136s = Util.m33018o0("#!AMR\n");

    /* JADX INFO: renamed from: t */
    private static final byte[] f44137t = Util.m33018o0("#!AMR-WB\n");

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f44135r = iArr;
        f44138u = iArr[8];
    }

    public AmrExtractor() {
        this(0);
    }

    public AmrExtractor(int i3) {
        this.f44140b = (i3 & 2) != 0 ? i3 | 1 : i3;
        this.f44139a = new byte[1];
        this.f44147i = -1;
    }

    /* JADX INFO: renamed from: f */
    private void m37352f() {
        Assertions.m32648i(this.f44151m);
        Util.m32999i(this.f44150l);
    }

    /* JADX INFO: renamed from: g */
    private static int m37353g(int i3, long j3) {
        return (int) ((((long) i3) * 8000000) / j3);
    }

    /* JADX INFO: renamed from: h */
    private SeekMap m37354h(long j3, boolean z2) {
        return new ConstantBitrateSeekMap(j3, this.f44146h, m37353g(this.f44147i, 20000L), this.f44147i, z2);
    }

    /* JADX INFO: renamed from: i */
    private int m37355i(int i3) throws ParserException {
        if (m37357k(i3)) {
            return this.f44141c ? f44135r[i3] : f44134q[i3];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f44141c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i3);
        throw ParserException.m32133a(sb.toString(), null);
    }

    /* JADX INFO: renamed from: j */
    private boolean m37356j(int i3) {
        return !this.f44141c && (i3 < 12 || i3 > 14);
    }

    /* JADX INFO: renamed from: k */
    private boolean m37357k(int i3) {
        return i3 >= 0 && i3 <= 15 && (m37358l(i3) || m37356j(i3));
    }

    /* JADX INFO: renamed from: l */
    private boolean m37358l(int i3) {
        return this.f44141c && (i3 < 10 || i3 > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Extractor[] m37359m() {
        return new Extractor[]{new AmrExtractor()};
    }

    /* JADX INFO: renamed from: n */
    private void m37360n() {
        if (this.f44153o) {
            return;
        }
        this.f44153o = true;
        boolean z2 = this.f44141c;
        this.f44151m.mo35223d(new Format.Builder().m31909i0(z2 ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB).m31901a0(f44138u).m31885K(1).m31910j0(z2 ? 16000 : 8000).m31882H());
    }

    /* JADX INFO: renamed from: o */
    private void m37361o(long j3, int i3) {
        int i4;
        if (this.f44145g) {
            return;
        }
        int i5 = this.f44140b;
        if ((i5 & 1) == 0 || j3 == -1 || !((i4 = this.f44147i) == -1 || i4 == this.f44143e)) {
            SeekMap.Unseekable unseekable = new SeekMap.Unseekable(C16907C.TIME_UNSET);
            this.f44152n = unseekable;
            this.f44150l.mo35208c(unseekable);
            this.f44145g = true;
            return;
        }
        if (this.f44148j >= 20 || i3 == -1) {
            SeekMap seekMapM37354h = m37354h(j3, (i5 & 2) != 0);
            this.f44152n = seekMapM37354h;
            this.f44150l.mo35208c(seekMapM37354h);
            this.f44145g = true;
        }
    }

    /* JADX INFO: renamed from: p */
    private static boolean m37362p(ExtractorInput extractorInput, byte[] bArr) {
        extractorInput.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        extractorInput.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX INFO: renamed from: q */
    private int m37363q(ExtractorInput extractorInput) throws ParserException {
        extractorInput.resetPeekPosition();
        extractorInput.peekFully(this.f44139a, 0, 1);
        byte b3 = this.f44139a[0];
        if ((b3 & 131) <= 0) {
            return m37355i((b3 >> 3) & 15);
        }
        throw ParserException.m32133a("Invalid padding bits for frame header " + ((int) b3), null);
    }

    /* JADX INFO: renamed from: r */
    private boolean m37364r(ExtractorInput extractorInput) {
        byte[] bArr = f44136s;
        if (m37362p(extractorInput, bArr)) {
            this.f44141c = false;
            extractorInput.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = f44137t;
        if (!m37362p(extractorInput, bArr2)) {
            return false;
        }
        this.f44141c = true;
        extractorInput.skipFully(bArr2.length);
        return true;
    }

    /* JADX INFO: renamed from: s */
    private int m37365s(ExtractorInput extractorInput) throws ParserException {
        if (this.f44144f == 0) {
            try {
                int iM37363q = m37363q(extractorInput);
                this.f44143e = iM37363q;
                this.f44144f = iM37363q;
                if (this.f44147i == -1) {
                    this.f44146h = extractorInput.getPosition();
                    this.f44147i = this.f44143e;
                }
                if (this.f44147i == this.f44143e) {
                    this.f44148j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iMo35224e = this.f44151m.mo35224e(extractorInput, this.f44144f, true);
        if (iMo35224e == -1) {
            return -1;
        }
        int i3 = this.f44144f - iMo35224e;
        this.f44144f = i3;
        if (i3 > 0) {
            return 0;
        }
        this.f44151m.mo35225f(this.f44149k + this.f44142d, 1, this.f44143e, 0, null);
        this.f44142d += 20000;
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        m37352f();
        if (extractorInput.getPosition() == 0 && !m37364r(extractorInput)) {
            throw ParserException.m32133a("Could not find AMR header.", null);
        }
        m37360n();
        int iM37365s = m37365s(extractorInput);
        m37361o(extractorInput.getLength(), iM37365s);
        return iM37365s;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        return m37364r(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44150l = extractorOutput;
        this.f44151m = extractorOutput.track(0, 1);
        extractorOutput.endTracks();
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        this.f44142d = 0L;
        this.f44143e = 0;
        this.f44144f = 0;
        if (j3 != 0) {
            SeekMap seekMap = this.f44152n;
            if (seekMap instanceof ConstantBitrateSeekMap) {
                this.f44149k = ((ConstantBitrateSeekMap) seekMap).m37229c(j3);
                return;
            }
        }
        this.f44149k = 0L;
    }
}
