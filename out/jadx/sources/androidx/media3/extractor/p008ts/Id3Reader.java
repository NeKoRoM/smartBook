package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class Id3Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: b */
    private TrackOutput f45428b;

    /* JADX INFO: renamed from: c */
    private boolean f45429c;

    /* JADX INFO: renamed from: e */
    private int f45431e;

    /* JADX INFO: renamed from: f */
    private int f45432f;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f45427a = new ParsableByteArray(10);

    /* JADX INFO: renamed from: d */
    private long f45430d = C16907C.TIME_UNSET;

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        Assertions.m32648i(this.f45428b);
        if (this.f45429c) {
            int iM32854a = parsableByteArray.m32854a();
            int i3 = this.f45432f;
            if (i3 < 10) {
                int iMin = Math.min(iM32854a, 10 - i3);
                System.arraycopy(parsableByteArray.m32857e(), parsableByteArray.m32858f(), this.f45427a.m32857e(), this.f45432f, iMin);
                if (this.f45432f + iMin == 10) {
                    this.f45427a.m32852U(0);
                    if (73 != this.f45427a.m32839H() || 68 != this.f45427a.m32839H() || 51 != this.f45427a.m32839H()) {
                        Log.m32767i("Id3Reader", "Discarding invalid ID3 tag");
                        this.f45429c = false;
                        return;
                    } else {
                        this.f45427a.m32853V(3);
                        this.f45431e = this.f45427a.m32838G() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM32854a, this.f45431e - this.f45432f);
            this.f45428b.mo35221b(parsableByteArray, iMin2);
            this.f45432f += iMin2;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.f45429c = true;
        if (j3 != C16907C.TIME_UNSET) {
            this.f45430d = j3;
        }
        this.f45431e = 0;
        this.f45432f = 0;
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m38435a();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m38437c(), 5);
        this.f45428b = trackOutputTrack;
        trackOutputTrack.mo35223d(new Format.Builder().m31897W(trackIdGenerator.m38436b()).m31909i0(MimeTypes.APPLICATION_ID3).m31882H());
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
        int i3;
        Assertions.m32648i(this.f45428b);
        if (this.f45429c && (i3 = this.f45431e) != 0 && this.f45432f == i3) {
            long j3 = this.f45430d;
            if (j3 != C16907C.TIME_UNSET) {
                this.f45428b.mo35225f(j3, 1, i3, 0, null);
            }
            this.f45429c = false;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45429c = false;
        this.f45430d = C16907C.TIME_UNSET;
    }
}
