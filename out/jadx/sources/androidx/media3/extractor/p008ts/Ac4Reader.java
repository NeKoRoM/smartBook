package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class Ac4Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final ParsableBitArray f45235a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f45236b;

    /* JADX INFO: renamed from: c */
    private final String f45237c;

    /* JADX INFO: renamed from: d */
    private String f45238d;

    /* JADX INFO: renamed from: e */
    private TrackOutput f45239e;

    /* JADX INFO: renamed from: f */
    private int f45240f;

    /* JADX INFO: renamed from: g */
    private int f45241g;

    /* JADX INFO: renamed from: h */
    private boolean f45242h;

    /* JADX INFO: renamed from: i */
    private boolean f45243i;

    /* JADX INFO: renamed from: j */
    private long f45244j;

    /* JADX INFO: renamed from: k */
    private Format f45245k;

    /* JADX INFO: renamed from: l */
    private int f45246l;

    /* JADX INFO: renamed from: m */
    private long f45247m;

    public Ac4Reader() {
        this(null);
    }

    public Ac4Reader(String str) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[16]);
        this.f45235a = parsableBitArray;
        this.f45236b = new ParsableByteArray(parsableBitArray.f39910a);
        this.f45240f = 0;
        this.f45241g = 0;
        this.f45242h = false;
        this.f45243i = false;
        this.f45247m = C16907C.TIME_UNSET;
        this.f45237c = str;
    }

    /* JADX INFO: renamed from: e */
    private boolean m38269e(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m32854a(), i3 - this.f45241g);
        parsableByteArray.m32863l(bArr, this.f45241g, iMin);
        int i4 = this.f45241g + iMin;
        this.f45241g = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: f */
    private void m38270f() {
        this.f45235a.m32824p(0);
        Ac4Util.SyncFrameInfo syncFrameInfoM37178d = Ac4Util.m37178d(this.f45235a);
        Format format = this.f45245k;
        if (format == null || syncFrameInfoM37178d.f43943c != format.f38925A || syncFrameInfoM37178d.f43942b != format.f38926B || !"audio/ac4".equals(format.f38947n)) {
            Format formatM31882H = new Format.Builder().m31897W(this.f45238d).m31909i0("audio/ac4").m31885K(syncFrameInfoM37178d.f43943c).m31910j0(syncFrameInfoM37178d.f43942b).m31900Z(this.f45237c).m31882H();
            this.f45245k = formatM31882H;
            this.f45239e.mo35223d(formatM31882H);
        }
        this.f45246l = syncFrameInfoM37178d.f43944d;
        this.f45244j = (((long) syncFrameInfoM37178d.f43945e) * 1000000) / ((long) this.f45245k.f38926B);
    }

    /* JADX INFO: renamed from: g */
    private boolean m38271g(ParsableByteArray parsableByteArray) {
        while (true) {
            if (parsableByteArray.m32854a() <= 0) {
                return false;
            }
            if (this.f45242h) {
                int iM32839H = parsableByteArray.m32839H();
                this.f45242h = iM32839H == 172;
                if (iM32839H == 64 || iM32839H == 65) {
                    this.f45243i = iM32839H == 65;
                    return true;
                }
            } else {
                this.f45242h = parsableByteArray.m32839H() == 172;
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        Assertions.m32648i(this.f45239e);
        while (parsableByteArray.m32854a() > 0) {
            int i3 = this.f45240f;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        int iMin = Math.min(parsableByteArray.m32854a(), this.f45246l - this.f45241g);
                        this.f45239e.mo35221b(parsableByteArray, iMin);
                        int i4 = this.f45241g + iMin;
                        this.f45241g = i4;
                        int i5 = this.f45246l;
                        if (i4 == i5) {
                            long j3 = this.f45247m;
                            if (j3 != C16907C.TIME_UNSET) {
                                this.f45239e.mo35225f(j3, 1, i5, 0, null);
                                this.f45247m += this.f45244j;
                            }
                            this.f45240f = 0;
                        }
                    }
                } else if (m38269e(parsableByteArray, this.f45236b.m32857e(), 16)) {
                    m38270f();
                    this.f45236b.m32852U(0);
                    this.f45239e.mo35221b(this.f45236b, 16);
                    this.f45240f = 2;
                }
            } else if (m38271g(parsableByteArray)) {
                this.f45240f = 1;
                this.f45236b.m32857e()[0] = -84;
                this.f45236b.m32857e()[1] = (byte) (this.f45243i ? 65 : 64);
                this.f45241g = 2;
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f45247m = j3;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45238d = trackIdGenerator.m38436b();
        this.f45239e = extractorOutput.track(trackIdGenerator.m38437c(), 1);
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45240f = 0;
        this.f45241g = 0;
        this.f45242h = false;
        this.f45243i = false;
        this.f45247m = C16907C.TIME_UNSET;
    }
}
