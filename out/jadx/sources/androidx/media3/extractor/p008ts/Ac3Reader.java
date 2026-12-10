package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class Ac3Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final ParsableBitArray f45219a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f45220b;

    /* JADX INFO: renamed from: c */
    private final String f45221c;

    /* JADX INFO: renamed from: d */
    private String f45222d;

    /* JADX INFO: renamed from: e */
    private TrackOutput f45223e;

    /* JADX INFO: renamed from: f */
    private int f45224f;

    /* JADX INFO: renamed from: g */
    private int f45225g;

    /* JADX INFO: renamed from: h */
    private boolean f45226h;

    /* JADX INFO: renamed from: i */
    private long f45227i;

    /* JADX INFO: renamed from: j */
    private Format f45228j;

    /* JADX INFO: renamed from: k */
    private int f45229k;

    /* JADX INFO: renamed from: l */
    private long f45230l;

    public Ac3Reader() {
        this(null);
    }

    public Ac3Reader(String str) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[128]);
        this.f45219a = parsableBitArray;
        this.f45220b = new ParsableByteArray(parsableBitArray.f39910a);
        this.f45224f = 0;
        this.f45230l = C16907C.TIME_UNSET;
        this.f45221c = str;
    }

    /* JADX INFO: renamed from: e */
    private boolean m38260e(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m32854a(), i3 - this.f45225g);
        parsableByteArray.m32863l(bArr, this.f45225g, iMin);
        int i4 = this.f45225g + iMin;
        this.f45225g = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: f */
    private void m38261f() {
        this.f45219a.m32824p(0);
        Ac3Util.SyncFrameInfo syncFrameInfoM37170f = Ac3Util.m37170f(this.f45219a);
        Format format = this.f45228j;
        if (format == null || syncFrameInfoM37170f.f43936d != format.f38925A || syncFrameInfoM37170f.f43935c != format.f38926B || !Util.m32981c(syncFrameInfoM37170f.f43933a, format.f38947n)) {
            Format.Builder builderM31904d0 = new Format.Builder().m31897W(this.f45222d).m31909i0(syncFrameInfoM37170f.f43933a).m31885K(syncFrameInfoM37170f.f43936d).m31910j0(syncFrameInfoM37170f.f43935c).m31900Z(this.f45221c).m31904d0(syncFrameInfoM37170f.f43939g);
            if (MimeTypes.AUDIO_AC3.equals(syncFrameInfoM37170f.f43933a)) {
                builderM31904d0.m31884J(syncFrameInfoM37170f.f43939g);
            }
            Format formatM31882H = builderM31904d0.m31882H();
            this.f45228j = formatM31882H;
            this.f45223e.mo35223d(formatM31882H);
        }
        this.f45229k = syncFrameInfoM37170f.f43937e;
        this.f45227i = (((long) syncFrameInfoM37170f.f43938f) * 1000000) / ((long) this.f45228j.f38926B);
    }

    /* JADX INFO: renamed from: g */
    private boolean m38262g(ParsableByteArray parsableByteArray) {
        while (true) {
            if (parsableByteArray.m32854a() <= 0) {
                return false;
            }
            if (this.f45226h) {
                int iM32839H = parsableByteArray.m32839H();
                if (iM32839H == 119) {
                    this.f45226h = false;
                    return true;
                }
                this.f45226h = iM32839H == 11;
            } else {
                this.f45226h = parsableByteArray.m32839H() == 11;
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        Assertions.m32648i(this.f45223e);
        while (parsableByteArray.m32854a() > 0) {
            int i3 = this.f45224f;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        int iMin = Math.min(parsableByteArray.m32854a(), this.f45229k - this.f45225g);
                        this.f45223e.mo35221b(parsableByteArray, iMin);
                        int i4 = this.f45225g + iMin;
                        this.f45225g = i4;
                        int i5 = this.f45229k;
                        if (i4 == i5) {
                            long j3 = this.f45230l;
                            if (j3 != C16907C.TIME_UNSET) {
                                this.f45223e.mo35225f(j3, 1, i5, 0, null);
                                this.f45230l += this.f45227i;
                            }
                            this.f45224f = 0;
                        }
                    }
                } else if (m38260e(parsableByteArray, this.f45220b.m32857e(), 128)) {
                    m38261f();
                    this.f45220b.m32852U(0);
                    this.f45223e.mo35221b(this.f45220b, 128);
                    this.f45224f = 2;
                }
            } else if (m38262g(parsableByteArray)) {
                this.f45224f = 1;
                this.f45220b.m32857e()[0] = Ascii.f52493VT;
                this.f45220b.m32857e()[1] = 119;
                this.f45225g = 2;
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f45230l = j3;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45222d = trackIdGenerator.m38436b();
        this.f45223e = extractorOutput.track(trackIdGenerator.m38437c(), 1);
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45224f = 0;
        this.f45225g = 0;
        this.f45226h = false;
        this.f45230l = C16907C.TIME_UNSET;
    }
}
