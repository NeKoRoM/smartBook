package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DummyTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class AdtsReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: v */
    private static final byte[] f45261v = {73, 68, 51};

    /* JADX INFO: renamed from: a */
    private final boolean f45262a;

    /* JADX INFO: renamed from: b */
    private final ParsableBitArray f45263b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f45264c;

    /* JADX INFO: renamed from: d */
    private final String f45265d;

    /* JADX INFO: renamed from: e */
    private String f45266e;

    /* JADX INFO: renamed from: f */
    private TrackOutput f45267f;

    /* JADX INFO: renamed from: g */
    private TrackOutput f45268g;

    /* JADX INFO: renamed from: h */
    private int f45269h;

    /* JADX INFO: renamed from: i */
    private int f45270i;

    /* JADX INFO: renamed from: j */
    private int f45271j;

    /* JADX INFO: renamed from: k */
    private boolean f45272k;

    /* JADX INFO: renamed from: l */
    private boolean f45273l;

    /* JADX INFO: renamed from: m */
    private int f45274m;

    /* JADX INFO: renamed from: n */
    private int f45275n;

    /* JADX INFO: renamed from: o */
    private int f45276o;

    /* JADX INFO: renamed from: p */
    private boolean f45277p;

    /* JADX INFO: renamed from: q */
    private long f45278q;

    /* JADX INFO: renamed from: r */
    private int f45279r;

    /* JADX INFO: renamed from: s */
    private long f45280s;

    /* JADX INFO: renamed from: t */
    private TrackOutput f45281t;

    /* JADX INFO: renamed from: u */
    private long f45282u;

    public AdtsReader(boolean z2) {
        this(z2, null);
    }

    public AdtsReader(boolean z2, String str) {
        this.f45263b = new ParsableBitArray(new byte[7]);
        this.f45264c = new ParsableByteArray(Arrays.copyOf(f45261v, 10));
        m38291r();
        this.f45274m = -1;
        this.f45275n = -1;
        this.f45278q = C16907C.TIME_UNSET;
        this.f45280s = C16907C.TIME_UNSET;
        this.f45262a = z2;
        this.f45265d = str;
    }

    /* JADX INFO: renamed from: e */
    private void m38279e() {
        Assertions.m32644e(this.f45267f);
        Util.m32999i(this.f45281t);
        Util.m32999i(this.f45268g);
    }

    /* JADX INFO: renamed from: f */
    private void m38280f(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m32854a() == 0) {
            return;
        }
        this.f45263b.f39910a[0] = parsableByteArray.m32857e()[parsableByteArray.m32858f()];
        this.f45263b.m32824p(2);
        int iM32816h = this.f45263b.m32816h(4);
        int i3 = this.f45275n;
        if (i3 != -1 && iM32816h != i3) {
            m38289p();
            return;
        }
        if (!this.f45273l) {
            this.f45273l = true;
            this.f45274m = this.f45276o;
            this.f45275n = iM32816h;
        }
        m38292s();
    }

    /* JADX INFO: renamed from: g */
    private boolean m38281g(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m32852U(i3 + 1);
        if (!m38295v(parsableByteArray, this.f45263b.f39910a, 1)) {
            return false;
        }
        this.f45263b.m32824p(4);
        int iM32816h = this.f45263b.m32816h(1);
        int i4 = this.f45274m;
        if (i4 != -1 && iM32816h != i4) {
            return false;
        }
        if (this.f45275n != -1) {
            if (!m38295v(parsableByteArray, this.f45263b.f39910a, 1)) {
                return true;
            }
            this.f45263b.m32824p(2);
            if (this.f45263b.m32816h(4) != this.f45275n) {
                return false;
            }
            parsableByteArray.m32852U(i3 + 2);
        }
        if (!m38295v(parsableByteArray, this.f45263b.f39910a, 4)) {
            return true;
        }
        this.f45263b.m32824p(14);
        int iM32816h2 = this.f45263b.m32816h(13);
        if (iM32816h2 < 7) {
            return false;
        }
        byte[] bArrM32857e = parsableByteArray.m32857e();
        int iM32859g = parsableByteArray.m32859g();
        int i5 = i3 + iM32816h2;
        if (i5 >= iM32859g) {
            return true;
        }
        byte b3 = bArrM32857e[i5];
        if (b3 == -1) {
            int i6 = i5 + 1;
            if (i6 == iM32859g) {
                return true;
            }
            return m38284k((byte) -1, bArrM32857e[i6]) && ((bArrM32857e[i6] & 8) >> 3) == iM32816h;
        }
        if (b3 != 73) {
            return false;
        }
        int i7 = i5 + 1;
        if (i7 == iM32859g) {
            return true;
        }
        if (bArrM32857e[i7] != 68) {
            return false;
        }
        int i8 = i5 + 2;
        return i8 == iM32859g || bArrM32857e[i8] == 51;
    }

    /* JADX INFO: renamed from: h */
    private boolean m38282h(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m32854a(), i3 - this.f45270i);
        parsableByteArray.m32863l(bArr, this.f45270i, iMin);
        int i4 = this.f45270i + iMin;
        this.f45270i = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: i */
    private void m38283i(ParsableByteArray parsableByteArray) {
        byte[] bArrM32857e = parsableByteArray.m32857e();
        int iM32858f = parsableByteArray.m32858f();
        int iM32859g = parsableByteArray.m32859g();
        while (iM32858f < iM32859g) {
            int i3 = iM32858f + 1;
            byte b3 = bArrM32857e[iM32858f];
            int i4 = b3 & 255;
            if (this.f45271j == 512 && m38284k((byte) -1, (byte) i4) && (this.f45273l || m38281g(parsableByteArray, iM32858f - 1))) {
                this.f45276o = (b3 & 8) >> 3;
                this.f45272k = (b3 & 1) == 0;
                if (this.f45273l) {
                    m38292s();
                } else {
                    m38290q();
                }
                parsableByteArray.m32852U(i3);
                return;
            }
            int i5 = this.f45271j;
            int i6 = i4 | i5;
            if (i6 == 329) {
                this.f45271j = 768;
            } else if (i6 == 511) {
                this.f45271j = 512;
            } else if (i6 == 836) {
                this.f45271j = 1024;
            } else if (i6 == 1075) {
                m38293t();
                parsableByteArray.m32852U(i3);
                return;
            } else if (i5 != 256) {
                this.f45271j = 256;
            }
            iM32858f = i3;
        }
        parsableByteArray.m32852U(iM32858f);
    }

    /* JADX INFO: renamed from: k */
    private boolean m38284k(byte b3, byte b4) {
        return m38285l(((b3 & 255) << 8) | (b4 & 255));
    }

    /* JADX INFO: renamed from: l */
    public static boolean m38285l(int i3) {
        return (i3 & 65526) == 65520;
    }

    /* JADX INFO: renamed from: m */
    private void m38286m() {
        this.f45263b.m32824p(0);
        if (this.f45277p) {
            this.f45263b.m32826r(10);
        } else {
            int i3 = 2;
            int iM32816h = this.f45263b.m32816h(2) + 1;
            if (iM32816h != 2) {
                Log.m32767i("AdtsReader", "Detected audio object type: " + iM32816h + ", but assuming AAC LC.");
            } else {
                i3 = iM32816h;
            }
            this.f45263b.m32826r(5);
            byte[] bArrM37159a = AacUtil.m37159a(i3, this.f45275n, this.f45263b.m32816h(3));
            AacUtil.Config configM37163e = AacUtil.m37163e(bArrM37159a);
            Format formatM31882H = new Format.Builder().m31897W(this.f45266e).m31909i0(MimeTypes.AUDIO_AAC).m31886L(configM37163e.f43926c).m31885K(configM37163e.f43925b).m31910j0(configM37163e.f43924a).m31898X(Collections.singletonList(bArrM37159a)).m31900Z(this.f45265d).m31882H();
            this.f45278q = 1024000000 / ((long) formatM31882H.f38926B);
            this.f45267f.mo35223d(formatM31882H);
            this.f45277p = true;
        }
        this.f45263b.m32826r(4);
        int iM32816h2 = this.f45263b.m32816h(13);
        int i4 = iM32816h2 - 7;
        if (this.f45272k) {
            i4 = iM32816h2 - 9;
        }
        m38294u(this.f45267f, this.f45278q, 0, i4);
    }

    /* JADX INFO: renamed from: n */
    private void m38287n() {
        this.f45268g.mo35221b(this.f45264c, 10);
        this.f45264c.m32852U(6);
        m38294u(this.f45268g, 0L, 10, this.f45264c.m32838G() + 10);
    }

    /* JADX INFO: renamed from: o */
    private void m38288o(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m32854a(), this.f45279r - this.f45270i);
        this.f45281t.mo35221b(parsableByteArray, iMin);
        int i3 = this.f45270i + iMin;
        this.f45270i = i3;
        int i4 = this.f45279r;
        if (i3 == i4) {
            long j3 = this.f45280s;
            if (j3 != C16907C.TIME_UNSET) {
                this.f45281t.mo35225f(j3, 1, i4, 0, null);
                this.f45280s += this.f45282u;
            }
            m38291r();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m38289p() {
        this.f45273l = false;
        m38291r();
    }

    /* JADX INFO: renamed from: q */
    private void m38290q() {
        this.f45269h = 1;
        this.f45270i = 0;
    }

    /* JADX INFO: renamed from: r */
    private void m38291r() {
        this.f45269h = 0;
        this.f45270i = 0;
        this.f45271j = 256;
    }

    /* JADX INFO: renamed from: s */
    private void m38292s() {
        this.f45269h = 3;
        this.f45270i = 0;
    }

    /* JADX INFO: renamed from: t */
    private void m38293t() {
        this.f45269h = 2;
        this.f45270i = f45261v.length;
        this.f45279r = 0;
        this.f45264c.m32852U(0);
    }

    /* JADX INFO: renamed from: u */
    private void m38294u(TrackOutput trackOutput, long j3, int i3, int i4) {
        this.f45269h = 4;
        this.f45270i = i3;
        this.f45281t = trackOutput;
        this.f45282u = j3;
        this.f45279r = i4;
    }

    /* JADX INFO: renamed from: v */
    private boolean m38295v(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        if (parsableByteArray.m32854a() < i3) {
            return false;
        }
        parsableByteArray.m32863l(bArr, 0, i3);
        return true;
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        m38279e();
        while (parsableByteArray.m32854a() > 0) {
            int i3 = this.f45269h;
            if (i3 == 0) {
                m38283i(parsableByteArray);
            } else if (i3 == 1) {
                m38280f(parsableByteArray);
            } else if (i3 != 2) {
                if (i3 == 3) {
                    if (m38282h(parsableByteArray, this.f45263b.f39910a, this.f45272k ? 7 : 5)) {
                        m38286m();
                    }
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException();
                    }
                    m38288o(parsableByteArray);
                }
            } else if (m38282h(parsableByteArray, this.f45264c.m32857e(), 10)) {
                m38287n();
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f45280s = j3;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45266e = trackIdGenerator.m38436b();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m38437c(), 1);
        this.f45267f = trackOutputTrack;
        this.f45281t = trackOutputTrack;
        if (!this.f45262a) {
            this.f45268g = new DummyTrackOutput();
            return;
        }
        trackIdGenerator.m38435a();
        TrackOutput trackOutputTrack2 = extractorOutput.track(trackIdGenerator.m38437c(), 5);
        this.f45268g = trackOutputTrack2;
        trackOutputTrack2.mo35223d(new Format.Builder().m31897W(trackIdGenerator.m38436b()).m31909i0(MimeTypes.APPLICATION_ID3).m31882H());
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
    }

    /* JADX INFO: renamed from: j */
    public long m38296j() {
        return this.f45278q;
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45280s = C16907C.TIME_UNSET;
        m38289p();
    }
}
