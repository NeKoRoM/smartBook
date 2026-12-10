package androidx.media3.extractor.flv;

import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
final class AudioTagPayloadReader extends TagPayloadReader {

    /* JADX INFO: renamed from: e */
    private static final int[] f44219e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b */
    private boolean f44220b;

    /* JADX INFO: renamed from: c */
    private boolean f44221c;

    /* JADX INFO: renamed from: d */
    private int f44222d;

    public AudioTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: b */
    protected boolean mo37421b(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f44220b) {
            parsableByteArray.m32853V(1);
        } else {
            int iM32839H = parsableByteArray.m32839H();
            int i3 = (iM32839H >> 4) & 15;
            this.f44222d = i3;
            if (i3 == 2) {
                this.f44243a.mo35223d(new Format.Builder().m31909i0(MimeTypes.AUDIO_MPEG).m31885K(1).m31910j0(f44219e[(iM32839H >> 2) & 3]).m31882H());
                this.f44221c = true;
            } else if (i3 == 7 || i3 == 8) {
                this.f44243a.mo35223d(new Format.Builder().m31909i0(i3 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW).m31885K(1).m31910j0(8000).m31882H());
                this.f44221c = true;
            } else if (i3 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f44222d);
            }
            this.f44220b = true;
        }
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* JADX INFO: renamed from: c */
    protected boolean mo37422c(ParsableByteArray parsableByteArray, long j3) {
        if (this.f44222d == 2) {
            int iM32854a = parsableByteArray.m32854a();
            this.f44243a.mo35221b(parsableByteArray, iM32854a);
            this.f44243a.mo35225f(j3, 1, iM32854a, 0, null);
            return true;
        }
        int iM32839H = parsableByteArray.m32839H();
        if (iM32839H != 0 || this.f44221c) {
            if (this.f44222d == 10 && iM32839H != 1) {
                return false;
            }
            int iM32854a2 = parsableByteArray.m32854a();
            this.f44243a.mo35221b(parsableByteArray, iM32854a2);
            this.f44243a.mo35225f(j3, 1, iM32854a2, 0, null);
            return true;
        }
        int iM32854a3 = parsableByteArray.m32854a();
        byte[] bArr = new byte[iM32854a3];
        parsableByteArray.m32863l(bArr, 0, iM32854a3);
        AacUtil.Config configM37163e = AacUtil.m37163e(bArr);
        this.f44243a.mo35223d(new Format.Builder().m31909i0(MimeTypes.AUDIO_AAC).m31886L(configM37163e.f43926c).m31885K(configM37163e.f43925b).m31910j0(configM37163e.f43924a).m31898X(Collections.singletonList(bArr)).m31882H());
        this.f44221c = true;
        return false;
    }
}
