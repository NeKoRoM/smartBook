package androidx.media3.extractor;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class SingleSampleExtractor implements Extractor {

    /* JADX INFO: renamed from: a */
    private final int f44092a;

    /* JADX INFO: renamed from: b */
    private final int f44093b;

    /* JADX INFO: renamed from: c */
    private final String f44094c;

    /* JADX INFO: renamed from: d */
    private int f44095d;

    /* JADX INFO: renamed from: e */
    private int f44096e;

    /* JADX INFO: renamed from: f */
    private ExtractorOutput f44097f;

    /* JADX INFO: renamed from: g */
    private TrackOutput f44098g;

    public SingleSampleExtractor(int i3, int i4, String str) {
        this.f44092a = i3;
        this.f44093b = i4;
        this.f44094c = str;
    }

    /* JADX INFO: renamed from: a */
    private void m37322a(String str) {
        TrackOutput trackOutputTrack = this.f44097f.track(1024, 4);
        this.f44098g = trackOutputTrack;
        trackOutputTrack.mo35223d(new Format.Builder().m31888N(str).m31914n0(1).m31915o0(1).m31882H());
        this.f44097f.endTracks();
        this.f44097f.mo35208c(new SingleSampleSeekMap(C16907C.TIME_UNSET));
        this.f44096e = 1;
    }

    /* JADX INFO: renamed from: f */
    private void m37323f(ExtractorInput extractorInput) {
        int iMo35224e = ((TrackOutput) Assertions.m32644e(this.f44098g)).mo35224e(extractorInput, 1024, true);
        if (iMo35224e != -1) {
            this.f44095d += iMo35224e;
            return;
        }
        this.f44096e = 2;
        this.f44098g.mo35225f(0L, 1, this.f44095d, 0, null);
        this.f44095d = 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i3 = this.f44096e;
        if (i3 == 1) {
            m37323f(extractorInput);
            return 0;
        }
        if (i3 == 2) {
            return -1;
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        Assertions.m32646g((this.f44092a == -1 || this.f44093b == -1) ? false : true);
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f44093b);
        extractorInput.peekFully(parsableByteArray.m32857e(), 0, this.f44093b);
        return parsableByteArray.m32845N() == this.f44092a;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        this.f44097f = extractorOutput;
        m37322a(this.f44094c);
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        if (j3 == 0 || this.f44096e == 1) {
            this.f44096e = 1;
            this.f44095d = 0;
        }
    }
}
