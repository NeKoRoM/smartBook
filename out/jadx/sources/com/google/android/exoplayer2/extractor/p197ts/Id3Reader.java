package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class Id3Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: b */
    private TrackOutput f76128b;

    /* JADX INFO: renamed from: c */
    private boolean f76129c;

    /* JADX INFO: renamed from: e */
    private int f76131e;

    /* JADX INFO: renamed from: f */
    private int f76132f;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f76127a = new ParsableByteArray(10);

    /* JADX INFO: renamed from: d */
    private long f76130d = C16907C.TIME_UNSET;

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if ((i3 & 4) == 0) {
            return;
        }
        this.f76129c = true;
        if (j3 != C16907C.TIME_UNSET) {
            this.f76130d = j3;
        }
        this.f76131e = 0;
        this.f76132f = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        Assertions.m73590i(this.f76128b);
        if (this.f76129c) {
            int iM73855a = parsableByteArray.m73855a();
            int i3 = this.f76132f;
            if (i3 < 10) {
                int iMin = Math.min(iM73855a, 10 - i3);
                System.arraycopy(parsableByteArray.m73858e(), parsableByteArray.m73859f(), this.f76127a.m73858e(), this.f76132f, iMin);
                if (this.f76132f + iMin == 10) {
                    this.f76127a.m73853U(0);
                    if (73 != this.f76127a.m73840H() || 68 != this.f76127a.m73840H() || 51 != this.f76127a.m73840H()) {
                        Log.m73742i("Id3Reader", "Discarding invalid ID3 tag");
                        this.f76129c = false;
                        return;
                    } else {
                        this.f76127a.m73854V(3);
                        this.f76131e = this.f76127a.m73839G() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM73855a, this.f76131e - this.f76132f);
            this.f76128b.mo69331c(parsableByteArray, iMin2);
            this.f76132f += iMin2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m69999c(), 5);
        this.f76128b = trackOutputTrack;
        trackOutputTrack.mo69332d(new Format.Builder().m67622U(trackIdGenerator.m69998b()).m67634g0(MimeTypes.APPLICATION_ID3).m67608G());
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
        int i3;
        Assertions.m73590i(this.f76128b);
        if (this.f76129c && (i3 = this.f76131e) != 0 && this.f76132f == i3) {
            long j3 = this.f76130d;
            if (j3 != C16907C.TIME_UNSET) {
                this.f76128b.mo69333e(j3, 1, i3, 0, null);
            }
            this.f76129c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f76129c = false;
        this.f76130d = C16907C.TIME_UNSET;
    }
}
