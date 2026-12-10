package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class Ac4Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final ParsableBitArray f75936a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f75937b;

    /* JADX INFO: renamed from: c */
    private final String f75938c;

    /* JADX INFO: renamed from: d */
    private String f75939d;

    /* JADX INFO: renamed from: e */
    private TrackOutput f75940e;

    /* JADX INFO: renamed from: f */
    private int f75941f;

    /* JADX INFO: renamed from: g */
    private int f75942g;

    /* JADX INFO: renamed from: h */
    private boolean f75943h;

    /* JADX INFO: renamed from: i */
    private boolean f75944i;

    /* JADX INFO: renamed from: j */
    private long f75945j;

    /* JADX INFO: renamed from: k */
    private Format f75946k;

    /* JADX INFO: renamed from: l */
    private int f75947l;

    /* JADX INFO: renamed from: m */
    private long f75948m;

    public Ac4Reader() {
        this(null);
    }

    public Ac4Reader(String str) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[16]);
        this.f75936a = parsableBitArray;
        this.f75937b = new ParsableByteArray(parsableBitArray.f80562a);
        this.f75941f = 0;
        this.f75942g = 0;
        this.f75943h = false;
        this.f75944i = false;
        this.f75948m = C16907C.TIME_UNSET;
        this.f75938c = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m69833a(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m73855a(), i3 - this.f75942g);
        parsableByteArray.m73864l(bArr, this.f75942g, iMin);
        int i4 = this.f75942g + iMin;
        this.f75942g = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: e */
    private void m69834e() {
        this.f75936a.m73825p(0);
        Ac4Util.SyncFrameInfo syncFrameInfoM68662d = Ac4Util.m68662d(this.f75936a);
        Format format = this.f75946k;
        if (format == null || syncFrameInfoM68662d.f74598c != format.f73576A || syncFrameInfoM68662d.f74597b != format.f73577B || !"audio/ac4".equals(format.f73597n)) {
            Format formatM67608G = new Format.Builder().m67622U(this.f75939d).m67634g0("audio/ac4").m67611J(syncFrameInfoM68662d.f74598c).m67635h0(syncFrameInfoM68662d.f74597b).m67625X(this.f75938c).m67608G();
            this.f75946k = formatM67608G;
            this.f75940e.mo69332d(formatM67608G);
        }
        this.f75947l = syncFrameInfoM68662d.f74599d;
        this.f75945j = (((long) syncFrameInfoM68662d.f74600e) * 1000000) / ((long) this.f75946k.f73577B);
    }

    /* JADX INFO: renamed from: f */
    private boolean m69835f(ParsableByteArray parsableByteArray) {
        while (true) {
            if (parsableByteArray.m73855a() <= 0) {
                return false;
            }
            if (this.f75943h) {
                int iM73840H = parsableByteArray.m73840H();
                this.f75943h = iM73840H == 172;
                if (iM73840H == 64 || iM73840H == 65) {
                    this.f75944i = iM73840H == 65;
                    return true;
                }
            } else {
                this.f75943h = parsableByteArray.m73840H() == 172;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f75948m = j3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        Assertions.m73590i(this.f75940e);
        while (parsableByteArray.m73855a() > 0) {
            int i3 = this.f75941f;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        int iMin = Math.min(parsableByteArray.m73855a(), this.f75947l - this.f75942g);
                        this.f75940e.mo69331c(parsableByteArray, iMin);
                        int i4 = this.f75942g + iMin;
                        this.f75942g = i4;
                        int i5 = this.f75947l;
                        if (i4 == i5) {
                            long j3 = this.f75948m;
                            if (j3 != C16907C.TIME_UNSET) {
                                this.f75940e.mo69333e(j3, 1, i5, 0, null);
                                this.f75948m += this.f75945j;
                            }
                            this.f75941f = 0;
                        }
                    }
                } else if (m69833a(parsableByteArray, this.f75937b.m73858e(), 16)) {
                    m69834e();
                    this.f75937b.m73853U(0);
                    this.f75940e.mo69331c(this.f75937b, 16);
                    this.f75941f = 2;
                }
            } else if (m69835f(parsableByteArray)) {
                this.f75941f = 1;
                this.f75937b.m73858e()[0] = -84;
                this.f75937b.m73858e()[1] = (byte) (this.f75944i ? 65 : 64);
                this.f75942g = 2;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f75939d = trackIdGenerator.m69998b();
        this.f75940e = extractorOutput.track(trackIdGenerator.m69999c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f75941f = 0;
        this.f75942g = 0;
        this.f75943h = false;
        this.f75944i = false;
        this.f75948m = C16907C.TIME_UNSET;
    }
}
