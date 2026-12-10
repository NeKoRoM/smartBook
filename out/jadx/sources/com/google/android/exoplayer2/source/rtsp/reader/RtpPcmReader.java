package com.google.android.exoplayer2.source.rtsp.reader;

import android.util.Log;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
public final class RtpPcmReader implements RtpPayloadReader {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78587a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f78588b;

    /* JADX INFO: renamed from: c */
    private long f78589c = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: d */
    private long f78590d = 0;

    /* JADX INFO: renamed from: e */
    private int f78591e = -1;

    public RtpPcmReader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78587a = rtpPayloadFormat;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 1);
        this.f78588b = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f78587a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
        this.f78589c = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        int iM71840b;
        Assertions.m73586e(this.f78588b);
        int i4 = this.f78591e;
        if (i4 != -1 && i3 != (iM71840b = RtpPacket.m71840b(i4))) {
            Log.w("RtpPcmReader", Util.m73963D("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(iM71840b), Integer.valueOf(i3)));
        }
        long jM72146a = RtpReaderUtils.m72146a(this.f78590d, j3, this.f78589c, this.f78587a.f78314b);
        int iM73855a = parsableByteArray.m73855a();
        this.f78588b.mo69331c(parsableByteArray, iM73855a);
        this.f78588b.mo69333e(jM72146a, 1, iM73855a, 0, null);
        this.f78591e = i3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78589c = j3;
        this.f78590d = j4;
    }
}
