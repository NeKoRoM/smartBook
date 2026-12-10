package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class MpegAudioReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f76154a;

    /* JADX INFO: renamed from: b */
    private final MpegAudioUtil.Header f76155b;

    /* JADX INFO: renamed from: c */
    private final String f76156c;

    /* JADX INFO: renamed from: d */
    private TrackOutput f76157d;

    /* JADX INFO: renamed from: e */
    private String f76158e;

    /* JADX INFO: renamed from: f */
    private int f76159f;

    /* JADX INFO: renamed from: g */
    private int f76160g;

    /* JADX INFO: renamed from: h */
    private boolean f76161h;

    /* JADX INFO: renamed from: i */
    private boolean f76162i;

    /* JADX INFO: renamed from: j */
    private long f76163j;

    /* JADX INFO: renamed from: k */
    private int f76164k;

    /* JADX INFO: renamed from: l */
    private long f76165l;

    public MpegAudioReader() {
        this(null);
    }

    public MpegAudioReader(String str) {
        this.f76159f = 0;
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        this.f76154a = parsableByteArray;
        parsableByteArray.m73858e()[0] = -1;
        this.f76155b = new MpegAudioUtil.Header();
        this.f76165l = C16907C.TIME_UNSET;
        this.f76156c = str;
    }

    /* JADX INFO: renamed from: a */
    private void m69920a(ParsableByteArray parsableByteArray) {
        byte[] bArrM73858e = parsableByteArray.m73858e();
        int iM73860g = parsableByteArray.m73860g();
        for (int iM73859f = parsableByteArray.m73859f(); iM73859f < iM73860g; iM73859f++) {
            byte b3 = bArrM73858e[iM73859f];
            boolean z2 = (b3 & 255) == 255;
            boolean z3 = this.f76162i && (b3 & 224) == 224;
            this.f76162i = z2;
            if (z3) {
                parsableByteArray.m73853U(iM73859f + 1);
                this.f76162i = false;
                this.f76154a.m73858e()[1] = bArrM73858e[iM73859f];
                this.f76160g = 2;
                this.f76159f = 1;
                return;
            }
        }
        parsableByteArray.m73853U(iM73860g);
    }

    /* JADX INFO: renamed from: e */
    private void m69921e(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m73855a(), this.f76164k - this.f76160g);
        this.f76157d.mo69331c(parsableByteArray, iMin);
        int i3 = this.f76160g + iMin;
        this.f76160g = i3;
        int i4 = this.f76164k;
        if (i3 < i4) {
            return;
        }
        long j3 = this.f76165l;
        if (j3 != C16907C.TIME_UNSET) {
            this.f76157d.mo69333e(j3, 1, i4, 0, null);
            this.f76165l += this.f76163j;
        }
        this.f76160g = 0;
        this.f76159f = 0;
    }

    /* JADX INFO: renamed from: f */
    private void m69922f(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m73855a(), 4 - this.f76160g);
        parsableByteArray.m73864l(this.f76154a.m73858e(), this.f76160g, iMin);
        int i3 = this.f76160g + iMin;
        this.f76160g = i3;
        if (i3 < 4) {
            return;
        }
        this.f76154a.m73853U(0);
        if (!this.f76155b.m68944a(this.f76154a.m73868q())) {
            this.f76160g = 0;
            this.f76159f = 1;
            return;
        }
        MpegAudioUtil.Header header = this.f76155b;
        this.f76164k = header.f74870c;
        if (!this.f76161h) {
            this.f76163j = (((long) header.f74874g) * 1000000) / ((long) header.f74871d);
            this.f76157d.mo69332d(new Format.Builder().m67622U(this.f76158e).m67634g0(this.f76155b.f74869b).m67626Y(4096).m67611J(this.f76155b.f74872e).m67635h0(this.f76155b.f74871d).m67625X(this.f76156c).m67608G());
            this.f76161h = true;
        }
        this.f76154a.m73853U(0);
        this.f76157d.mo69331c(this.f76154a, 4);
        this.f76159f = 2;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f76165l = j3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        Assertions.m73590i(this.f76157d);
        while (parsableByteArray.m73855a() > 0) {
            int i3 = this.f76159f;
            if (i3 == 0) {
                m69920a(parsableByteArray);
            } else if (i3 == 1) {
                m69922f(parsableByteArray);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                m69921e(parsableByteArray);
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f76158e = trackIdGenerator.m69998b();
        this.f76157d = extractorOutput.track(trackIdGenerator.m69999c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f76159f = 0;
        this.f76160g = 0;
        this.f76162i = false;
        this.f76165l = C16907C.TIME_UNSET;
    }
}
