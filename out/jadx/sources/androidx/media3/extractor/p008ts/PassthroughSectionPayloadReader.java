package androidx.media3.extractor.p008ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class PassthroughSectionPayloadReader implements SectionPayloadReader {

    /* JADX INFO: renamed from: a */
    private Format f45471a;

    /* JADX INFO: renamed from: b */
    private TimestampAdjuster f45472b;

    /* JADX INFO: renamed from: c */
    private TrackOutput f45473c;

    public PassthroughSectionPayloadReader(String str) {
        this.f45471a = new Format.Builder().m31909i0(str).m31882H();
    }

    /* JADX INFO: renamed from: c */
    private void m38366c() {
        Assertions.m32648i(this.f45472b);
        Util.m32999i(this.f45473c);
    }

    @Override // androidx.media3.extractor.p008ts.SectionPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo38367a(ParsableByteArray parsableByteArray) {
        m38366c();
        long jM32909e = this.f45472b.m32909e();
        long jM32910f = this.f45472b.m32910f();
        if (jM32909e == C16907C.TIME_UNSET || jM32910f == C16907C.TIME_UNSET) {
            return;
        }
        Format format = this.f45471a;
        if (jM32910f != format.f38951r) {
            Format formatM31882H = format.m31843b().m31913m0(jM32910f).m31882H();
            this.f45471a = formatM31882H;
            this.f45473c.mo35223d(formatM31882H);
        }
        int iM32854a = parsableByteArray.m32854a();
        this.f45473c.mo35221b(parsableByteArray, iM32854a);
        this.f45473c.mo35225f(jM32909e, 1, iM32854a, 0, null);
    }

    @Override // androidx.media3.extractor.p008ts.SectionPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo38368b(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f45472b = timestampAdjuster;
        trackIdGenerator.m38435a();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m38437c(), 5);
        this.f45473c = trackOutputTrack;
        trackOutputTrack.mo35223d(this.f45471a);
    }
}
