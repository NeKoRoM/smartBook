package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
final class RtpAmrReader implements RtpPayloadReader {

    /* JADX INFO: renamed from: h */
    private static final int[] f78526h = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: i */
    private static final int[] f78527i = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78528a;

    /* JADX INFO: renamed from: b */
    private final boolean f78529b;

    /* JADX INFO: renamed from: c */
    private final int f78530c;

    /* JADX INFO: renamed from: d */
    private TrackOutput f78531d;

    /* JADX INFO: renamed from: e */
    private long f78532e = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    private int f78534g = -1;

    /* JADX INFO: renamed from: f */
    private long f78533f = 0;

    public RtpAmrReader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78528a = rtpPayloadFormat;
        this.f78529b = MimeTypes.AUDIO_AMR_WB.equals(Assertions.m73586e(rtpPayloadFormat.f78315c.f73597n));
        this.f78530c = rtpPayloadFormat.f78314b;
    }

    /* JADX INFO: renamed from: d */
    public static int m72130d(int i3, boolean z2) {
        boolean z3 = (i3 >= 0 && i3 <= 8) || i3 == 15;
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(z2 ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i3);
        Assertions.m73583b(z3, sb.toString());
        return z2 ? f78527i[i3] : f78526h[i3];
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 1);
        this.f78531d = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f78528a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
        this.f78532e = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        int iM71840b;
        Assertions.m73590i(this.f78531d);
        int i4 = this.f78534g;
        if (i4 != -1 && i3 != (iM71840b = RtpPacket.m71840b(i4))) {
            Log.m73742i("RtpAmrReader", Util.m73963D("Received RTP packet with unexpected sequence number. Expected: %d; received: %d.", Integer.valueOf(iM71840b), Integer.valueOf(i3)));
        }
        parsableByteArray.m73854V(1);
        int iM72130d = m72130d((parsableByteArray.m73862j() >> 3) & 15, this.f78529b);
        int iM73855a = parsableByteArray.m73855a();
        Assertions.m73583b(iM73855a == iM72130d, "compound payload not supported currently");
        this.f78531d.mo69331c(parsableByteArray, iM73855a);
        this.f78531d.mo69333e(RtpReaderUtils.m72146a(this.f78533f, j3, this.f78532e, this.f78530c), 1, iM73855a, 0, null);
        this.f78534g = i3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78532e = j3;
        this.f78533f = j4;
    }
}
