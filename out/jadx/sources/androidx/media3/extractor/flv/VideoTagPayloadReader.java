package androidx.media3.extractor.flv;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes4.dex */
final class VideoTagPayloadReader extends TagPayloadReader {

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f44244b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f44245c;

    /* JADX INFO: renamed from: d */
    private int f44246d;

    /* JADX INFO: renamed from: e */
    private boolean f44247e;

    /* JADX INFO: renamed from: f */
    private boolean f44248f;

    /* JADX INFO: renamed from: g */
    private int f44249g;

    public VideoTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
        this.f44244b = new ParsableByteArray(NalUnitUtil.f39981a);
        this.f44245c = new ParsableByteArray(4);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: b */
    protected boolean mo37421b(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        int iM32839H = parsableByteArray.m32839H();
        int i3 = (iM32839H >> 4) & 15;
        int i4 = iM32839H & 15;
        if (i4 == 7) {
            this.f44249g = i3;
            return i3 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i4);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: c */
    protected boolean mo37422c(ParsableByteArray parsableByteArray, long j3) throws ParserException {
        int iM32839H = parsableByteArray.m32839H();
        long jM32868r = j3 + (((long) parsableByteArray.m32868r()) * 1000);
        if (iM32839H == 0 && !this.f44247e) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray(new byte[parsableByteArray.m32854a()]);
            parsableByteArray.m32863l(parsableByteArray2.m32857e(), 0, parsableByteArray.m32854a());
            AvcConfig avcConfigM37182b = AvcConfig.m37182b(parsableByteArray2);
            this.f44246d = avcConfigM37182b.f43947b;
            this.f44243a.mo35223d(new Format.Builder().m31909i0("video/avc").m31886L(avcConfigM37182b.f43956k).m31916p0(avcConfigM37182b.f43948c).m31895U(avcConfigM37182b.f43949d).m31905e0(avcConfigM37182b.f43955j).m31898X(avcConfigM37182b.f43946a).m31882H());
            this.f44247e = true;
            return false;
        }
        if (iM32839H != 1 || !this.f44247e) {
            return false;
        }
        int i3 = this.f44249g == 1 ? 1 : 0;
        if (!this.f44248f && i3 == 0) {
            return false;
        }
        byte[] bArrM32857e = this.f44245c.m32857e();
        bArrM32857e[0] = 0;
        bArrM32857e[1] = 0;
        bArrM32857e[2] = 0;
        int i4 = 4 - this.f44246d;
        int i5 = 0;
        while (parsableByteArray.m32854a() > 0) {
            parsableByteArray.m32863l(this.f44245c.m32857e(), i4, this.f44246d);
            this.f44245c.m32852U(0);
            int iM32843L = this.f44245c.m32843L();
            this.f44244b.m32852U(0);
            this.f44243a.mo35221b(this.f44244b, 4);
            this.f44243a.mo35221b(parsableByteArray, iM32843L);
            i5 = i5 + 4 + iM32843L;
        }
        this.f44243a.mo35225f(jM32868r, i3, i5, 0, null);
        this.f44248f = true;
        return true;
    }
}
