package com.google.android.exoplayer2.extractor.p197ts;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class Ac3Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final ParsableBitArray f75920a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f75921b;

    /* JADX INFO: renamed from: c */
    private final String f75922c;

    /* JADX INFO: renamed from: d */
    private String f75923d;

    /* JADX INFO: renamed from: e */
    private TrackOutput f75924e;

    /* JADX INFO: renamed from: f */
    private int f75925f;

    /* JADX INFO: renamed from: g */
    private int f75926g;

    /* JADX INFO: renamed from: h */
    private boolean f75927h;

    /* JADX INFO: renamed from: i */
    private long f75928i;

    /* JADX INFO: renamed from: j */
    private Format f75929j;

    /* JADX INFO: renamed from: k */
    private int f75930k;

    /* JADX INFO: renamed from: l */
    private long f75931l;

    public Ac3Reader() {
        this(null);
    }

    public Ac3Reader(String str) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[128]);
        this.f75920a = parsableBitArray;
        this.f75921b = new ParsableByteArray(parsableBitArray.f80562a);
        this.f75925f = 0;
        this.f75931l = C16907C.TIME_UNSET;
        this.f75922c = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m69825a(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m73855a(), i3 - this.f75926g);
        parsableByteArray.m73864l(bArr, this.f75926g, iMin);
        int i4 = this.f75926g + iMin;
        this.f75926g = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: e */
    private void m69826e() {
        this.f75920a.m73825p(0);
        Ac3Util.SyncFrameInfo syncFrameInfoM68654f = Ac3Util.m68654f(this.f75920a);
        Format format = this.f75929j;
        if (format == null || syncFrameInfoM68654f.f74591d != format.f73576A || syncFrameInfoM68654f.f74590c != format.f73577B || !Util.m74015c(syncFrameInfoM68654f.f74588a, format.f73597n)) {
            Format.Builder builderM67629b0 = new Format.Builder().m67622U(this.f75923d).m67634g0(syncFrameInfoM68654f.f74588a).m67611J(syncFrameInfoM68654f.f74591d).m67635h0(syncFrameInfoM68654f.f74590c).m67625X(this.f75922c).m67629b0(syncFrameInfoM68654f.f74594g);
            if (MimeTypes.AUDIO_AC3.equals(syncFrameInfoM68654f.f74588a)) {
                builderM67629b0.m67610I(syncFrameInfoM68654f.f74594g);
            }
            Format formatM67608G = builderM67629b0.m67608G();
            this.f75929j = formatM67608G;
            this.f75924e.mo69332d(formatM67608G);
        }
        this.f75930k = syncFrameInfoM68654f.f74592e;
        this.f75928i = (((long) syncFrameInfoM68654f.f74593f) * 1000000) / ((long) this.f75929j.f73577B);
    }

    /* JADX INFO: renamed from: f */
    private boolean m69827f(ParsableByteArray parsableByteArray) {
        while (true) {
            if (parsableByteArray.m73855a() <= 0) {
                return false;
            }
            if (this.f75927h) {
                int iM73840H = parsableByteArray.m73840H();
                if (iM73840H == 119) {
                    this.f75927h = false;
                    return true;
                }
                this.f75927h = iM73840H == 11;
            } else {
                this.f75927h = parsableByteArray.m73840H() == 11;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f75931l = j3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        Assertions.m73590i(this.f75924e);
        while (parsableByteArray.m73855a() > 0) {
            int i3 = this.f75925f;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        int iMin = Math.min(parsableByteArray.m73855a(), this.f75930k - this.f75926g);
                        this.f75924e.mo69331c(parsableByteArray, iMin);
                        int i4 = this.f75926g + iMin;
                        this.f75926g = i4;
                        int i5 = this.f75930k;
                        if (i4 == i5) {
                            long j3 = this.f75931l;
                            if (j3 != C16907C.TIME_UNSET) {
                                this.f75924e.mo69333e(j3, 1, i5, 0, null);
                                this.f75931l += this.f75928i;
                            }
                            this.f75925f = 0;
                        }
                    }
                } else if (m69825a(parsableByteArray, this.f75921b.m73858e(), 128)) {
                    m69826e();
                    this.f75921b.m73853U(0);
                    this.f75924e.mo69331c(this.f75921b, 128);
                    this.f75925f = 2;
                }
            } else if (m69827f(parsableByteArray)) {
                this.f75925f = 1;
                this.f75921b.m73858e()[0] = Ascii.f52493VT;
                this.f75921b.m73858e()[1] = 119;
                this.f75926g = 2;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f75923d = trackIdGenerator.m69998b();
        this.f75924e = extractorOutput.track(trackIdGenerator.m69999c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f75925f = 0;
        this.f75926g = 0;
        this.f75927h = false;
        this.f75931l = C16907C.TIME_UNSET;
    }
}
