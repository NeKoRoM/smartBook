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

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
final class RtpVp9Reader implements RtpPayloadReader {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78602a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f78603b;

    /* JADX INFO: renamed from: j */
    private boolean f78611j;

    /* JADX INFO: renamed from: k */
    private boolean f78612k;

    /* JADX INFO: renamed from: l */
    private boolean f78613l;

    /* JADX INFO: renamed from: c */
    private long f78604c = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: f */
    private int f78607f = -1;

    /* JADX INFO: renamed from: g */
    private long f78608g = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: d */
    private long f78605d = 0;

    /* JADX INFO: renamed from: e */
    private int f78606e = -1;

    /* JADX INFO: renamed from: h */
    private int f78609h = -1;

    /* JADX INFO: renamed from: i */
    private int f78610i = -1;

    public RtpVp9Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78602a = rtpPayloadFormat;
    }

    /* JADX INFO: renamed from: d */
    private void m72149d() {
        TrackOutput trackOutput = (TrackOutput) Assertions.m73586e(this.f78603b);
        long j3 = this.f78608g;
        boolean z2 = this.f78613l;
        trackOutput.mo69333e(j3, z2 ? 1 : 0, this.f78607f, 0, null);
        this.f78607f = -1;
        this.f78608g = C16907C.TIME_UNSET;
        this.f78611j = false;
    }

    /* JADX INFO: renamed from: e */
    private boolean m72150e(ParsableByteArray parsableByteArray, int i3) {
        int iM73840H = parsableByteArray.m73840H();
        if ((iM73840H & 8) == 8) {
            if (this.f78611j && this.f78607f > 0) {
                m72149d();
            }
            this.f78611j = true;
        } else {
            if (!this.f78611j) {
                Log.m73742i("RtpVp9Reader", "First payload octet of the RTP packet is not the beginning of a new VP9 partition, Dropping current packet.");
                return false;
            }
            int iM71840b = RtpPacket.m71840b(this.f78606e);
            if (i3 < iM71840b) {
                Log.m73742i("RtpVp9Reader", Util.m73963D("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iM71840b), Integer.valueOf(i3)));
                return false;
            }
        }
        if ((iM73840H & 128) != 0 && (parsableByteArray.m73840H() & 128) != 0 && parsableByteArray.m73855a() < 1) {
            return false;
        }
        int i4 = iM73840H & 16;
        Assertions.m73583b(i4 == 0, "VP9 flexible mode is not supported.");
        if ((iM73840H & 32) != 0) {
            parsableByteArray.m73854V(1);
            if (parsableByteArray.m73855a() < 1) {
                return false;
            }
            if (i4 == 0) {
                parsableByteArray.m73854V(1);
            }
        }
        if ((iM73840H & 2) != 0) {
            int iM73840H2 = parsableByteArray.m73840H();
            int i5 = (iM73840H2 >> 5) & 7;
            if ((iM73840H2 & 16) != 0) {
                int i6 = i5 + 1;
                if (parsableByteArray.m73855a() < i6 * 4) {
                    return false;
                }
                for (int i7 = 0; i7 < i6; i7++) {
                    this.f78609h = parsableByteArray.m73846N();
                    this.f78610i = parsableByteArray.m73846N();
                }
            }
            if ((iM73840H2 & 8) != 0) {
                int iM73840H3 = parsableByteArray.m73840H();
                if (parsableByteArray.m73855a() < iM73840H3) {
                    return false;
                }
                for (int i8 = 0; i8 < iM73840H3; i8++) {
                    int iM73846N = (parsableByteArray.m73846N() & 12) >> 2;
                    if (parsableByteArray.m73855a() < iM73846N) {
                        return false;
                    }
                    parsableByteArray.m73854V(iM73846N);
                }
            }
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 2);
        this.f78603b = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f78602a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
        Assertions.m73588g(this.f78604c == C16907C.TIME_UNSET);
        this.f78604c = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        int i4;
        int i5;
        Assertions.m73590i(this.f78603b);
        if (m72150e(parsableByteArray, i3)) {
            if (this.f78607f == -1 && this.f78611j) {
                this.f78613l = (parsableByteArray.m73862j() & 4) == 0;
            }
            if (!this.f78612k && (i4 = this.f78609h) != -1 && (i5 = this.f78610i) != -1) {
                Format format = this.f78602a.f78315c;
                if (i4 != format.f73602s || i5 != format.f73603t) {
                    this.f78603b.mo69332d(format.m67570b().m67641n0(this.f78609h).m67620S(this.f78610i).m67608G());
                }
                this.f78612k = true;
            }
            int iM73855a = parsableByteArray.m73855a();
            this.f78603b.mo69331c(parsableByteArray, iM73855a);
            int i6 = this.f78607f;
            if (i6 == -1) {
                this.f78607f = iM73855a;
            } else {
                this.f78607f = i6 + iM73855a;
            }
            this.f78608g = RtpReaderUtils.m72146a(this.f78605d, j3, this.f78604c, 90000);
            if (z2) {
                m72149d();
            }
            this.f78606e = i3;
        }
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78604c = j3;
        this.f78607f = -1;
        this.f78605d = j4;
    }
}
