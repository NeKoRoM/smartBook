package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class RtpVp8Reader implements RtpPayloadReader {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78592a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f78593b;

    /* JADX INFO: renamed from: c */
    private long f78594c = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: d */
    private int f78595d = -1;

    /* JADX INFO: renamed from: e */
    private int f78596e = -1;

    /* JADX INFO: renamed from: f */
    private long f78597f = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    private long f78598g = 0;

    /* JADX INFO: renamed from: h */
    private boolean f78599h;

    /* JADX INFO: renamed from: i */
    private boolean f78600i;

    /* JADX INFO: renamed from: j */
    private boolean f78601j;

    public RtpVp8Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78592a = rtpPayloadFormat;
    }

    /* JADX INFO: renamed from: d */
    private void m72147d() {
        TrackOutput trackOutput = (TrackOutput) Assertions.m73586e(this.f78593b);
        long j3 = this.f78597f;
        boolean z2 = this.f78600i;
        trackOutput.mo69333e(j3, z2 ? 1 : 0, this.f78596e, 0, null);
        this.f78596e = -1;
        this.f78597f = C16907C.TIME_UNSET;
        this.f78599h = false;
    }

    /* JADX INFO: renamed from: e */
    private boolean m72148e(ParsableByteArray parsableByteArray, int i3) {
        int iM73840H = parsableByteArray.m73840H();
        if ((iM73840H & 16) == 16 && (iM73840H & 7) == 0) {
            if (this.f78599h && this.f78596e > 0) {
                m72147d();
            }
            this.f78599h = true;
        } else {
            if (!this.f78599h) {
                Log.m73742i("RtpVP8Reader", "RTP packet is not the start of a new VP8 partition, skipping.");
                return false;
            }
            int iM71840b = RtpPacket.m71840b(this.f78595d);
            if (i3 < iM71840b) {
                Log.m73742i("RtpVP8Reader", Util.m73963D("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iM71840b), Integer.valueOf(i3)));
                return false;
            }
        }
        if ((iM73840H & 128) != 0) {
            int iM73840H2 = parsableByteArray.m73840H();
            if ((iM73840H2 & 128) != 0 && (parsableByteArray.m73840H() & 128) != 0) {
                parsableByteArray.m73854V(1);
            }
            if ((iM73840H2 & 64) != 0) {
                parsableByteArray.m73854V(1);
            }
            if ((iM73840H2 & 32) != 0 || (iM73840H2 & 16) != 0) {
                parsableByteArray.m73854V(1);
            }
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 2);
        this.f78593b = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f78592a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
        Assertions.m73588g(this.f78594c == C16907C.TIME_UNSET);
        this.f78594c = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        Assertions.m73590i(this.f78593b);
        if (m72148e(parsableByteArray, i3)) {
            if (this.f78596e == -1 && this.f78599h) {
                this.f78600i = (parsableByteArray.m73862j() & 1) == 0;
            }
            if (!this.f78601j) {
                int iM73859f = parsableByteArray.m73859f();
                parsableByteArray.m73853U(iM73859f + 6);
                int iM73877z = parsableByteArray.m73877z() & 16383;
                int iM73877z2 = parsableByteArray.m73877z() & 16383;
                parsableByteArray.m73853U(iM73859f);
                Format format = this.f78592a.f78315c;
                if (iM73877z != format.f73602s || iM73877z2 != format.f73603t) {
                    this.f78593b.mo69332d(format.m67570b().m67641n0(iM73877z).m67620S(iM73877z2).m67608G());
                }
                this.f78601j = true;
            }
            int iM73855a = parsableByteArray.m73855a();
            this.f78593b.mo69331c(parsableByteArray, iM73855a);
            int i4 = this.f78596e;
            if (i4 == -1) {
                this.f78596e = iM73855a;
            } else {
                this.f78596e = i4 + iM73855a;
            }
            this.f78597f = RtpReaderUtils.m72146a(this.f78598g, j3, this.f78594c, 90000);
            if (z2) {
                m72147d();
            }
            this.f78595d = i3;
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78594c = j3;
        this.f78596e = -1;
        this.f78598g = j4;
    }
}
