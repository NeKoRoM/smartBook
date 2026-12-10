package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.DtsUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public final class DtsReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: b */
    private final String f75987b;

    /* JADX INFO: renamed from: c */
    private String f75988c;

    /* JADX INFO: renamed from: d */
    private TrackOutput f75989d;

    /* JADX INFO: renamed from: f */
    private int f75991f;

    /* JADX INFO: renamed from: g */
    private int f75992g;

    /* JADX INFO: renamed from: h */
    private long f75993h;

    /* JADX INFO: renamed from: i */
    private Format f75994i;

    /* JADX INFO: renamed from: j */
    private int f75995j;

    /* JADX INFO: renamed from: a */
    private final ParsableByteArray f75986a = new ParsableByteArray(new byte[18]);

    /* JADX INFO: renamed from: e */
    private int f75990e = 0;

    /* JADX INFO: renamed from: k */
    private long f75996k = C16907C.TIME_UNSET;

    public DtsReader(String str) {
        this.f75987b = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m69866a(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m73855a(), i3 - this.f75991f);
        parsableByteArray.m73864l(bArr, this.f75991f, iMin);
        int i4 = this.f75991f + iMin;
        this.f75991f = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: e */
    private void m69867e() {
        byte[] bArrM73858e = this.f75986a.m73858e();
        if (this.f75994i == null) {
            Format formatM68902g = DtsUtil.m68902g(bArrM73858e, this.f75988c, this.f75987b, null);
            this.f75994i = formatM68902g;
            this.f75989d.mo69332d(formatM68902g);
        }
        this.f75995j = DtsUtil.m68896a(bArrM73858e);
        this.f75993h = (int) ((((long) DtsUtil.m68901f(bArrM73858e)) * 1000000) / ((long) this.f75994i.f73577B));
    }

    /* JADX INFO: renamed from: f */
    private boolean m69868f(ParsableByteArray parsableByteArray) {
        while (parsableByteArray.m73855a() > 0) {
            int i3 = this.f75992g << 8;
            this.f75992g = i3;
            int iM73840H = i3 | parsableByteArray.m73840H();
            this.f75992g = iM73840H;
            if (DtsUtil.m68899d(iM73840H)) {
                byte[] bArrM73858e = this.f75986a.m73858e();
                int i4 = this.f75992g;
                bArrM73858e[0] = (byte) ((i4 >> 24) & 255);
                bArrM73858e[1] = (byte) ((i4 >> 16) & 255);
                bArrM73858e[2] = (byte) ((i4 >> 8) & 255);
                bArrM73858e[3] = (byte) (i4 & 255);
                this.f75991f = 4;
                this.f75992g = 0;
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f75996k = j3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        Assertions.m73590i(this.f75989d);
        while (parsableByteArray.m73855a() > 0) {
            int i3 = this.f75990e;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(parsableByteArray.m73855a(), this.f75995j - this.f75991f);
                    this.f75989d.mo69331c(parsableByteArray, iMin);
                    int i4 = this.f75991f + iMin;
                    this.f75991f = i4;
                    int i5 = this.f75995j;
                    if (i4 == i5) {
                        long j3 = this.f75996k;
                        if (j3 != C16907C.TIME_UNSET) {
                            this.f75989d.mo69333e(j3, 1, i5, 0, null);
                            this.f75996k += this.f75993h;
                        }
                        this.f75990e = 0;
                    }
                } else if (m69866a(parsableByteArray, this.f75986a.m73858e(), 18)) {
                    m69867e();
                    this.f75986a.m73853U(0);
                    this.f75989d.mo69331c(this.f75986a, 18);
                    this.f75990e = 2;
                }
            } else if (m69868f(parsableByteArray)) {
                this.f75990e = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f75988c = trackIdGenerator.m69998b();
        this.f75989d = extractorOutput.track(trackIdGenerator.m69999c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f75990e = 0;
        this.f75991f = 0;
        this.f75992g = 0;
        this.f75996k = C16907C.TIME_UNSET;
    }
}
