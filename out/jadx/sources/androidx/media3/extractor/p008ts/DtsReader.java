package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class DtsReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: b */
    private final String f45286b;

    /* JADX INFO: renamed from: c */
    private String f45287c;

    /* JADX INFO: renamed from: d */
    private TrackOutput f45288d;

    /* JADX INFO: renamed from: f */
    private int f45290f;

    /* JADX INFO: renamed from: g */
    private int f45291g;

    /* JADX INFO: renamed from: h */
    private long f45292h;

    /* JADX INFO: renamed from: i */
    private Format f45293i;

    /* JADX INFO: renamed from: j */
    private int f45294j;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f45285a = new ParsableByteArray(new byte[18]);

    /* JADX INFO: renamed from: e */
    private int f45289e = 0;

    /* JADX INFO: renamed from: k */
    private long f45295k = C16907C.TIME_UNSET;

    public DtsReader(String str) {
        this.f45286b = str;
    }

    /* JADX INFO: renamed from: e */
    private boolean m38302e(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m32854a(), i3 - this.f45290f);
        parsableByteArray.m32863l(bArr, this.f45290f, iMin);
        int i4 = this.f45290f + iMin;
        this.f45290f = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: f */
    private void m38303f() {
        byte[] bArrM32857e = this.f45285a.m32857e();
        if (this.f45293i == null) {
            Format formatM37254g = DtsUtil.m37254g(bArrM32857e, this.f45287c, this.f45286b, null);
            this.f45293i = formatM37254g;
            this.f45288d.mo35223d(formatM37254g);
        }
        this.f45294j = DtsUtil.m37248a(bArrM32857e);
        this.f45292h = (int) ((((long) DtsUtil.m37253f(bArrM32857e)) * 1000000) / ((long) this.f45293i.f38926B));
    }

    /* JADX INFO: renamed from: g */
    private boolean m38304g(ParsableByteArray parsableByteArray) {
        while (parsableByteArray.m32854a() > 0) {
            int i3 = this.f45291g << 8;
            this.f45291g = i3;
            int iM32839H = i3 | parsableByteArray.m32839H();
            this.f45291g = iM32839H;
            if (DtsUtil.m37251d(iM32839H)) {
                byte[] bArrM32857e = this.f45285a.m32857e();
                int i4 = this.f45291g;
                bArrM32857e[0] = (byte) ((i4 >> 24) & 255);
                bArrM32857e[1] = (byte) ((i4 >> 16) & 255);
                bArrM32857e[2] = (byte) ((i4 >> 8) & 255);
                bArrM32857e[3] = (byte) (i4 & 255);
                this.f45290f = 4;
                this.f45291g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        Assertions.m32648i(this.f45288d);
        while (parsableByteArray.m32854a() > 0) {
            int i3 = this.f45289e;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(parsableByteArray.m32854a(), this.f45294j - this.f45290f);
                    this.f45288d.mo35221b(parsableByteArray, iMin);
                    int i4 = this.f45290f + iMin;
                    this.f45290f = i4;
                    int i5 = this.f45294j;
                    if (i4 == i5) {
                        long j3 = this.f45295k;
                        if (j3 != C16907C.TIME_UNSET) {
                            this.f45288d.mo35225f(j3, 1, i5, 0, null);
                            this.f45295k += this.f45292h;
                        }
                        this.f45289e = 0;
                    }
                } else if (m38302e(parsableByteArray, this.f45285a.m32857e(), 18)) {
                    m38303f();
                    this.f45285a.m32852U(0);
                    this.f45288d.mo35221b(this.f45285a, 18);
                    this.f45289e = 2;
                }
            } else if (m38304g(parsableByteArray)) {
                this.f45289e = 1;
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f45295k = j3;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        this.f45287c = trackIdGenerator.m38436b();
        this.f45288d = extractorOutput.track(trackIdGenerator.m38437c(), 1);
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45289e = 0;
        this.f45290f = 0;
        this.f45291g = 0;
        this.f45295k = C16907C.TIME_UNSET;
    }
}
