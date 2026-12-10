package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class LatmReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final String f45433a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f45434b;

    /* JADX INFO: renamed from: c */
    private final ParsableBitArray f45435c;

    /* JADX INFO: renamed from: d */
    private TrackOutput f45436d;

    /* JADX INFO: renamed from: e */
    private String f45437e;

    /* JADX INFO: renamed from: f */
    private Format f45438f;

    /* JADX INFO: renamed from: g */
    private int f45439g;

    /* JADX INFO: renamed from: h */
    private int f45440h;

    /* JADX INFO: renamed from: i */
    private int f45441i;

    /* JADX INFO: renamed from: j */
    private int f45442j;

    /* JADX INFO: renamed from: k */
    private long f45443k;

    /* JADX INFO: renamed from: l */
    private boolean f45444l;

    /* JADX INFO: renamed from: m */
    private int f45445m;

    /* JADX INFO: renamed from: n */
    private int f45446n;

    /* JADX INFO: renamed from: o */
    private int f45447o;

    /* JADX INFO: renamed from: p */
    private boolean f45448p;

    /* JADX INFO: renamed from: q */
    private long f45449q;

    /* JADX INFO: renamed from: r */
    private int f45450r;

    /* JADX INFO: renamed from: s */
    private long f45451s;

    /* JADX INFO: renamed from: t */
    private int f45452t;

    /* JADX INFO: renamed from: u */
    private String f45453u;

    public LatmReader(String str) {
        this.f45433a = str;
        ParsableByteArray parsableByteArray = new ParsableByteArray(1024);
        this.f45434b = parsableByteArray;
        this.f45435c = new ParsableBitArray(parsableByteArray.m32857e());
        this.f45443k = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: e */
    private static long m38350e(ParsableBitArray parsableBitArray) {
        return parsableBitArray.m32816h((parsableBitArray.m32816h(2) + 1) * 8);
    }

    /* JADX INFO: renamed from: f */
    private void m38351f(ParsableBitArray parsableBitArray) throws ParserException {
        if (!parsableBitArray.m32815g()) {
            this.f45444l = true;
            m38356k(parsableBitArray);
        } else if (!this.f45444l) {
            return;
        }
        if (this.f45445m != 0) {
            throw ParserException.m32133a(null, null);
        }
        if (this.f45446n != 0) {
            throw ParserException.m32133a(null, null);
        }
        m38355j(parsableBitArray, m38354i(parsableBitArray));
        if (this.f45448p) {
            parsableBitArray.m32826r((int) this.f45449q);
        }
    }

    /* JADX INFO: renamed from: g */
    private int m38352g(ParsableBitArray parsableBitArray) throws ParserException {
        int iM32810b = parsableBitArray.m32810b();
        AacUtil.Config configM37162d = AacUtil.m37162d(parsableBitArray, true);
        this.f45453u = configM37162d.f43926c;
        this.f45450r = configM37162d.f43924a;
        this.f45452t = configM37162d.f43925b;
        return iM32810b - parsableBitArray.m32810b();
    }

    /* JADX INFO: renamed from: h */
    private void m38353h(ParsableBitArray parsableBitArray) {
        int iM32816h = parsableBitArray.m32816h(3);
        this.f45447o = iM32816h;
        if (iM32816h == 0) {
            parsableBitArray.m32826r(8);
            return;
        }
        if (iM32816h == 1) {
            parsableBitArray.m32826r(9);
            return;
        }
        if (iM32816h == 3 || iM32816h == 4 || iM32816h == 5) {
            parsableBitArray.m32826r(6);
        } else {
            if (iM32816h != 6 && iM32816h != 7) {
                throw new IllegalStateException();
            }
            parsableBitArray.m32826r(1);
        }
    }

    /* JADX INFO: renamed from: i */
    private int m38354i(ParsableBitArray parsableBitArray) throws ParserException {
        int iM32816h;
        if (this.f45447o != 0) {
            throw ParserException.m32133a(null, null);
        }
        int i3 = 0;
        do {
            iM32816h = parsableBitArray.m32816h(8);
            i3 += iM32816h;
        } while (iM32816h == 255);
        return i3;
    }

    /* JADX INFO: renamed from: j */
    private void m38355j(ParsableBitArray parsableBitArray, int i3) {
        int iM32813e = parsableBitArray.m32813e();
        if ((iM32813e & 7) == 0) {
            this.f45434b.m32852U(iM32813e >> 3);
        } else {
            parsableBitArray.m32817i(this.f45434b.m32857e(), 0, i3 * 8);
            this.f45434b.m32852U(0);
        }
        this.f45436d.mo35221b(this.f45434b, i3);
        long j3 = this.f45443k;
        if (j3 != C16907C.TIME_UNSET) {
            this.f45436d.mo35225f(j3, 1, i3, 0, null);
            this.f45443k += this.f45451s;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m38356k(ParsableBitArray parsableBitArray) throws ParserException {
        boolean zM32815g;
        int iM32816h = parsableBitArray.m32816h(1);
        int iM32816h2 = iM32816h == 1 ? parsableBitArray.m32816h(1) : 0;
        this.f45445m = iM32816h2;
        if (iM32816h2 != 0) {
            throw ParserException.m32133a(null, null);
        }
        if (iM32816h == 1) {
            m38350e(parsableBitArray);
        }
        if (!parsableBitArray.m32815g()) {
            throw ParserException.m32133a(null, null);
        }
        this.f45446n = parsableBitArray.m32816h(6);
        int iM32816h3 = parsableBitArray.m32816h(4);
        int iM32816h4 = parsableBitArray.m32816h(3);
        if (iM32816h3 != 0 || iM32816h4 != 0) {
            throw ParserException.m32133a(null, null);
        }
        if (iM32816h == 0) {
            int iM32813e = parsableBitArray.m32813e();
            int iM38352g = m38352g(parsableBitArray);
            parsableBitArray.m32824p(iM32813e);
            byte[] bArr = new byte[(iM38352g + 7) / 8];
            parsableBitArray.m32817i(bArr, 0, iM38352g);
            Format formatM31882H = new Format.Builder().m31897W(this.f45437e).m31909i0(MimeTypes.AUDIO_AAC).m31886L(this.f45453u).m31885K(this.f45452t).m31910j0(this.f45450r).m31898X(Collections.singletonList(bArr)).m31900Z(this.f45433a).m31882H();
            if (!formatM31882H.equals(this.f45438f)) {
                this.f45438f = formatM31882H;
                this.f45451s = 1024000000 / ((long) formatM31882H.f38926B);
                this.f45436d.mo35223d(formatM31882H);
            }
        } else {
            parsableBitArray.m32826r(((int) m38350e(parsableBitArray)) - m38352g(parsableBitArray));
        }
        m38353h(parsableBitArray);
        boolean zM32815g2 = parsableBitArray.m32815g();
        this.f45448p = zM32815g2;
        this.f45449q = 0L;
        if (zM32815g2) {
            if (iM32816h == 1) {
                this.f45449q = m38350e(parsableBitArray);
            } else {
                do {
                    zM32815g = parsableBitArray.m32815g();
                    this.f45449q = (this.f45449q << 8) + ((long) parsableBitArray.m32816h(8));
                } while (zM32815g);
            }
        }
        if (parsableBitArray.m32815g()) {
            parsableBitArray.m32826r(8);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m38357l(int i3) {
        this.f45434b.m32848Q(i3);
        this.f45435c.m32822n(this.f45434b.m32857e());
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) throws ParserException {
        Assertions.m32648i(this.f45436d);
        while (parsableByteArray.m32854a() > 0) {
            int i3 = this.f45439g;
            if (i3 != 0) {
                if (i3 == 1) {
                    int iM32839H = parsableByteArray.m32839H();
                    if ((iM32839H & 224) == 224) {
                        this.f45442j = iM32839H;
                        this.f45439g = 2;
                    } else if (iM32839H != 86) {
                        this.f45439g = 0;
                    }
                } else if (i3 == 2) {
                    int iM32839H2 = ((this.f45442j & (-225)) << 8) | parsableByteArray.m32839H();
                    this.f45441i = iM32839H2;
                    if (iM32839H2 > this.f45434b.m32857e().length) {
                        m38357l(this.f45441i);
                    }
                    this.f45440h = 0;
                    this.f45439g = 3;
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(parsableByteArray.m32854a(), this.f45441i - this.f45440h);
                    parsableByteArray.m32863l(this.f45435c.f39910a, this.f45440h, iMin);
                    int i4 = this.f45440h + iMin;
                    this.f45440h = i4;
                    if (i4 == this.f45441i) {
                        this.f45435c.m32824p(0);
                        m38351f(this.f45435c);
                        this.f45439g = 0;
                    }
                }
            } else if (parsableByteArray.m32839H() == 86) {
                this.f45439g = 1;
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f45443k = j3;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45436d = extractorOutput.track(trackIdGenerator.m38437c(), 1);
        this.f45437e = trackIdGenerator.m38436b();
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45439g = 0;
        this.f45443k = C16907C.TIME_UNSET;
        this.f45444l = false;
    }
}
