package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class PassthroughSectionPayloadReader implements SectionPayloadReader {

    /* JADX INFO: renamed from: a */
    private Format f76171a;

    /* JADX INFO: renamed from: b */
    private TimestampAdjuster f76172b;

    /* JADX INFO: renamed from: c */
    private TrackOutput f76173c;

    public PassthroughSectionPayloadReader(String str) {
        this.f76171a = new Format.Builder().m67634g0(str).m67608G();
    }

    /* JADX INFO: renamed from: b */
    private void m69928b() {
        Assertions.m73590i(this.f76172b);
        Util.m74036j(this.f76173c);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.SectionPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo69929a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f76172b = timestampAdjuster;
        trackIdGenerator.m69997a();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m69999c(), 5);
        this.f76173c = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f76171a);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.SectionPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo69930c(ParsableByteArray parsableByteArray) {
        m69928b();
        long jM73943d = this.f76172b.m73943d();
        long jM73944e = this.f76172b.m73944e();
        if (jM73943d == C16907C.TIME_UNSET || jM73944e == C16907C.TIME_UNSET) {
            return;
        }
        Format format = this.f76171a;
        if (jM73944e != format.f73601r) {
            Format formatM67608G = format.m67570b().m67638k0(jM73944e).m67608G();
            this.f76171a = formatM67608G;
            this.f76173c.mo69332d(formatM67608G);
        }
        int iM73855a = parsableByteArray.m73855a();
        this.f76173c.mo69331c(parsableByteArray, iM73855a);
        this.f76173c.mo69333e(jM73943d, 1, iM73855a, 0, null);
    }
}
