package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class DvbSubtitleReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final List f75997a;

    /* JADX INFO: renamed from: b */
    private final TrackOutput[] f75998b;

    /* JADX INFO: renamed from: c */
    private boolean f75999c;

    /* JADX INFO: renamed from: d */
    private int f76000d;

    /* JADX INFO: renamed from: e */
    private int f76001e;

    /* JADX INFO: renamed from: f */
    private long f76002f = C16907C.TIME_UNSET;

    public DvbSubtitleReader(List list) {
        this.f75997a = list;
        this.f75998b = new TrackOutput[list.size()];
    }

    /* JADX INFO: renamed from: a */
    private boolean m69869a(ParsableByteArray parsableByteArray, int i3) {
        if (parsableByteArray.m73855a() == 0) {
            return false;
        }
        if (parsableByteArray.m73840H() != i3) {
            this.f75999c = false;
        }
        this.f76000d--;
        return this.f75999c;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.f75999c = true;
        if (j3 != C16907C.TIME_UNSET) {
            this.f76002f = j3;
        }
        this.f76001e = 0;
        this.f76000d = 2;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        if (this.f75999c) {
            if (this.f76000d != 2 || m69869a(parsableByteArray, 32)) {
                if (this.f76000d != 1 || m69869a(parsableByteArray, 0)) {
                    int iM73859f = parsableByteArray.m73859f();
                    int iM73855a = parsableByteArray.m73855a();
                    for (TrackOutput trackOutput : this.f75998b) {
                        parsableByteArray.m73853U(iM73859f);
                        trackOutput.mo69331c(parsableByteArray, iM73855a);
                    }
                    this.f76001e += iM73855a;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i3 = 0; i3 < this.f75998b.length; i3++) {
            TsPayloadReader.DvbSubtitleInfo dvbSubtitleInfo = (TsPayloadReader.DvbSubtitleInfo) this.f75997a.get(i3);
            trackIdGenerator.m69997a();
            TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m69999c(), 3);
            trackOutputTrack.mo69332d(new Format.Builder().m67622U(trackIdGenerator.m69998b()).m67634g0(MimeTypes.APPLICATION_DVBSUBS).m67623V(Collections.singletonList(dvbSubtitleInfo.f76266c)).m67625X(dvbSubtitleInfo.f76264a).m67608G());
            this.f75998b[i3] = trackOutputTrack;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
        if (this.f75999c) {
            if (this.f76002f != C16907C.TIME_UNSET) {
                for (TrackOutput trackOutput : this.f75998b) {
                    trackOutput.mo69333e(this.f76002f, 1, this.f76001e, 0, null);
                }
            }
            this.f75999c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f75999c = false;
        this.f76002f = C16907C.TIME_UNSET;
    }
}
