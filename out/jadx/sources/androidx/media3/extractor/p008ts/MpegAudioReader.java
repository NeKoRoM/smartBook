package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class MpegAudioReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f45454a;

    /* JADX INFO: renamed from: b */
    private final MpegAudioUtil.Header f45455b;

    /* JADX INFO: renamed from: c */
    private final String f45456c;

    /* JADX INFO: renamed from: d */
    private TrackOutput f45457d;

    /* JADX INFO: renamed from: e */
    private String f45458e;

    /* JADX INFO: renamed from: f */
    private int f45459f;

    /* JADX INFO: renamed from: g */
    private int f45460g;

    /* JADX INFO: renamed from: h */
    private boolean f45461h;

    /* JADX INFO: renamed from: i */
    private boolean f45462i;

    /* JADX INFO: renamed from: j */
    private long f45463j;

    /* JADX INFO: renamed from: k */
    private int f45464k;

    /* JADX INFO: renamed from: l */
    private long f45465l;

    public MpegAudioReader() {
        this(null);
    }

    public MpegAudioReader(String str) {
        this.f45459f = 0;
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        this.f45454a = parsableByteArray;
        parsableByteArray.m32857e()[0] = -1;
        this.f45455b = new MpegAudioUtil.Header();
        this.f45465l = C16907C.TIME_UNSET;
        this.f45456c = str;
    }

    /* JADX INFO: renamed from: e */
    private void m38358e(ParsableByteArray parsableByteArray) {
        byte[] bArrM32857e = parsableByteArray.m32857e();
        int iM32859g = parsableByteArray.m32859g();
        for (int iM32858f = parsableByteArray.m32858f(); iM32858f < iM32859g; iM32858f++) {
            byte b3 = bArrM32857e[iM32858f];
            boolean z2 = (b3 & 255) == 255;
            boolean z3 = this.f45462i && (b3 & 224) == 224;
            this.f45462i = z2;
            if (z3) {
                parsableByteArray.m32852U(iM32858f + 1);
                this.f45462i = false;
                this.f45454a.m32857e()[1] = bArrM32857e[iM32858f];
                this.f45460g = 2;
                this.f45459f = 1;
                return;
            }
        }
        parsableByteArray.m32852U(iM32859g);
    }

    /* JADX INFO: renamed from: f */
    private void m38359f(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m32854a(), this.f45464k - this.f45460g);
        this.f45457d.mo35221b(parsableByteArray, iMin);
        int i3 = this.f45460g + iMin;
        this.f45460g = i3;
        int i4 = this.f45464k;
        if (i3 < i4) {
            return;
        }
        long j3 = this.f45465l;
        if (j3 != C16907C.TIME_UNSET) {
            this.f45457d.mo35225f(j3, 1, i4, 0, null);
            this.f45465l += this.f45463j;
        }
        this.f45460g = 0;
        this.f45459f = 0;
    }

    /* JADX INFO: renamed from: g */
    private void m38360g(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m32854a(), 4 - this.f45460g);
        parsableByteArray.m32863l(this.f45454a.m32857e(), this.f45460g, iMin);
        int i3 = this.f45460g + iMin;
        this.f45460g = i3;
        if (i3 < 4) {
            return;
        }
        this.f45454a.m32852U(0);
        if (!this.f45455b.m37310a(this.f45454a.m32867q())) {
            this.f45460g = 0;
            this.f45459f = 1;
            return;
        }
        MpegAudioUtil.Header header = this.f45455b;
        this.f45464k = header.f44079c;
        if (!this.f45461h) {
            this.f45463j = (((long) header.f44083g) * 1000000) / ((long) header.f44080d);
            this.f45457d.mo35223d(new Format.Builder().m31897W(this.f45458e).m31909i0(this.f45455b.f44078b).m31901a0(4096).m31885K(this.f45455b.f44081e).m31910j0(this.f45455b.f44080d).m31900Z(this.f45456c).m31882H());
            this.f45461h = true;
        }
        this.f45454a.m32852U(0);
        this.f45457d.mo35221b(this.f45454a, 4);
        this.f45459f = 2;
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        Assertions.m32648i(this.f45457d);
        while (parsableByteArray.m32854a() > 0) {
            int i3 = this.f45459f;
            if (i3 == 0) {
                m38358e(parsableByteArray);
            } else if (i3 == 1) {
                m38360g(parsableByteArray);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                m38359f(parsableByteArray);
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f45465l = j3;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45458e = trackIdGenerator.m38436b();
        this.f45457d = extractorOutput.track(trackIdGenerator.m38437c(), 1);
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45459f = 0;
        this.f45460g = 0;
        this.f45462i = false;
        this.f45465l = C16907C.TIME_UNSET;
    }
}
