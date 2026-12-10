package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class DvbSubtitleReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final List f45296a;

    /* JADX INFO: renamed from: b */
    private final TrackOutput[] f45297b;

    /* JADX INFO: renamed from: c */
    private boolean f45298c;

    /* JADX INFO: renamed from: d */
    private int f45299d;

    /* JADX INFO: renamed from: e */
    private int f45300e;

    /* JADX INFO: renamed from: f */
    private long f45301f = C16907C.TIME_UNSET;

    public DvbSubtitleReader(List list) {
        this.f45296a = list;
        this.f45297b = new TrackOutput[list.size()];
    }

    /* JADX INFO: renamed from: e */
    private boolean m38305e(ParsableByteArray parsableByteArray, int i3) {
        if (parsableByteArray.m32854a() == 0) {
            return false;
        }
        if (parsableByteArray.m32839H() != i3) {
            this.f45298c = false;
        }
        this.f45299d--;
        return this.f45298c;
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: a */
    public void mo38263a(ParsableByteArray parsableByteArray) {
        if (this.f45298c) {
            if (this.f45299d != 2 || m38305e(parsableByteArray, 32)) {
                if (this.f45299d != 1 || m38305e(parsableByteArray, 0)) {
                    int iM32858f = parsableByteArray.m32858f();
                    int iM32854a = parsableByteArray.m32854a();
                    for (TrackOutput trackOutput : this.f45297b) {
                        parsableByteArray.m32852U(iM32858f);
                        trackOutput.mo35221b(parsableByteArray, iM32854a);
                    }
                    this.f45300e += iM32854a;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo38264b(long j3, int i3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.f45298c = true;
        if (j3 != C16907C.TIME_UNSET) {
            this.f45301f = j3;
        }
        this.f45300e = 0;
        this.f45299d = 2;
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo38265c(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i3 = 0; i3 < this.f45297b.length; i3++) {
            TsPayloadReader.DvbSubtitleInfo dvbSubtitleInfo = (TsPayloadReader.DvbSubtitleInfo) this.f45296a.get(i3);
            trackIdGenerator.m38435a();
            TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m38437c(), 3);
            trackOutputTrack.mo35223d(new Format.Builder().m31897W(trackIdGenerator.m38436b()).m31909i0(MimeTypes.APPLICATION_DVBSUBS).m31898X(Collections.singletonList(dvbSubtitleInfo.f45566c)).m31900Z(dvbSubtitleInfo.f45564a).m31882H());
            this.f45297b[i3] = trackOutputTrack;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo38266d(boolean z2) {
        if (this.f45298c) {
            if (this.f45301f != C16907C.TIME_UNSET) {
                for (TrackOutput trackOutput : this.f45297b) {
                    trackOutput.mo35225f(this.f45301f, 1, this.f45300e, 0, null);
                }
            }
            this.f45298c = false;
        }
    }

    @Override // androidx.media3.extractor.p008ts.ElementaryStreamReader
    public void seek() {
        this.f45298c = false;
        this.f45301f = C16907C.TIME_UNSET;
    }
}
