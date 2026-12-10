package com.google.android.exoplayer2.source.rtsp.reader;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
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

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
final class RtpH263Reader implements RtpPayloadReader {

    /* JADX INFO: renamed from: a */
    private final RtpPayloadFormat f78535a;

    /* JADX INFO: renamed from: b */
    private TrackOutput f78536b;

    /* JADX INFO: renamed from: d */
    private int f78538d;

    /* JADX INFO: renamed from: f */
    private int f78540f;

    /* JADX INFO: renamed from: g */
    private int f78541g;

    /* JADX INFO: renamed from: h */
    private boolean f78542h;

    /* JADX INFO: renamed from: i */
    private boolean f78543i;

    /* JADX INFO: renamed from: j */
    private long f78544j;

    /* JADX INFO: renamed from: k */
    private long f78545k;

    /* JADX INFO: renamed from: l */
    private boolean f78546l;

    /* JADX INFO: renamed from: c */
    private long f78537c = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: e */
    private int f78539e = -1;

    public RtpH263Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.f78535a = rtpPayloadFormat;
    }

    /* JADX INFO: renamed from: d */
    private void m72131d() {
        TrackOutput trackOutput = (TrackOutput) Assertions.m73586e(this.f78536b);
        long j3 = this.f78545k;
        boolean z2 = this.f78542h;
        trackOutput.mo69333e(j3, z2 ? 1 : 0, this.f78538d, 0, null);
        this.f78538d = 0;
        this.f78545k = C16907C.TIME_UNSET;
        this.f78542h = false;
        this.f78546l = false;
    }

    /* JADX INFO: renamed from: e */
    private void m72132e(ParsableByteArray parsableByteArray, boolean z2) {
        int iM73859f = parsableByteArray.m73859f();
        if (((parsableByteArray.m73842J() >> 10) & 63) != 32) {
            parsableByteArray.m73853U(iM73859f);
            this.f78542h = false;
            return;
        }
        int iM73862j = parsableByteArray.m73862j();
        int i3 = (iM73862j >> 1) & 1;
        if (!z2 && i3 == 0) {
            int i4 = (iM73862j >> 2) & 7;
            if (i4 == 1) {
                this.f78540f = 128;
                this.f78541g = 96;
            } else {
                int i5 = i4 - 2;
                this.f78540f = 176 << i5;
                this.f78541g = 144 << i5;
            }
        }
        parsableByteArray.m73853U(iM73859f);
        this.f78542h = i3 == 0;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: a */
    public void mo72122a(ExtractorOutput extractorOutput, int i3) {
        TrackOutput trackOutputTrack = extractorOutput.track(i3, 2);
        this.f78536b = trackOutputTrack;
        trackOutputTrack.mo69332d(this.f78535a.f78315c);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: b */
    public void mo72123b(long j3, int i3) {
        Assertions.m73588g(this.f78537c == C16907C.TIME_UNSET);
        this.f78537c = j3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    /* JADX INFO: renamed from: c */
    public void mo72124c(ParsableByteArray parsableByteArray, long j3, int i3, boolean z2) {
        Assertions.m73590i(this.f78536b);
        int iM73859f = parsableByteArray.m73859f();
        int iM73846N = parsableByteArray.m73846N();
        boolean z3 = (iM73846N & 1024) > 0;
        if ((iM73846N & 512) != 0 || (iM73846N & PglCryptUtils.BASE64_FAILED) != 0 || (iM73846N & 7) != 0) {
            Log.m73742i("RtpH263Reader", "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
            return;
        }
        if (z3) {
            if (this.f78546l && this.f78538d > 0) {
                m72131d();
            }
            this.f78546l = true;
            if ((parsableByteArray.m73862j() & 252) < 128) {
                Log.m73742i("RtpH263Reader", "Picture start Code (PSC) missing, dropping packet.");
                return;
            } else {
                parsableByteArray.m73858e()[iM73859f] = 0;
                parsableByteArray.m73858e()[iM73859f + 1] = 0;
                parsableByteArray.m73853U(iM73859f);
            }
        } else {
            if (!this.f78546l) {
                Log.m73742i("RtpH263Reader", "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                return;
            }
            int iM71840b = RtpPacket.m71840b(this.f78539e);
            if (i3 < iM71840b) {
                Log.m73742i("RtpH263Reader", Util.m73963D("Received RTP packet with unexpected sequence number. Expected: %d; received: %d. Dropping packet.", Integer.valueOf(iM71840b), Integer.valueOf(i3)));
                return;
            }
        }
        if (this.f78538d == 0) {
            m72132e(parsableByteArray, this.f78543i);
            if (!this.f78543i && this.f78542h) {
                int i4 = this.f78540f;
                Format format = this.f78535a.f78315c;
                if (i4 != format.f73602s || this.f78541g != format.f73603t) {
                    this.f78536b.mo69332d(format.m67570b().m67641n0(this.f78540f).m67620S(this.f78541g).m67608G());
                }
                this.f78543i = true;
            }
        }
        int iM73855a = parsableByteArray.m73855a();
        this.f78536b.mo69331c(parsableByteArray, iM73855a);
        this.f78538d += iM73855a;
        this.f78545k = RtpReaderUtils.m72146a(this.f78544j, j3, this.f78537c, 90000);
        if (z2) {
            m72131d();
        }
        this.f78539e = i3;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.reader.RtpPayloadReader
    public void seek(long j3, long j4) {
        this.f78537c = j3;
        this.f78538d = 0;
        this.f78544j = j4;
    }
}
