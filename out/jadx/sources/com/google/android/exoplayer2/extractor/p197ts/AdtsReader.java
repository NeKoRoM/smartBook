package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class AdtsReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: v */
    private static final byte[] f75962v = {73, 68, 51};

    /* JADX INFO: renamed from: a */
    private final boolean f75963a;

    /* JADX INFO: renamed from: b */
    private final ParsableBitArray f75964b;

    /* JADX INFO: renamed from: c */
    private final ParsableByteArray f75965c;

    /* JADX INFO: renamed from: d */
    private final String f75966d;

    /* JADX INFO: renamed from: e */
    private String f75967e;

    /* JADX INFO: renamed from: f */
    private TrackOutput f75968f;

    /* JADX INFO: renamed from: g */
    private TrackOutput f75969g;

    /* JADX INFO: renamed from: h */
    private int f75970h;

    /* JADX INFO: renamed from: i */
    private int f75971i;

    /* JADX INFO: renamed from: j */
    private int f75972j;

    /* JADX INFO: renamed from: k */
    private boolean f75973k;

    /* JADX INFO: renamed from: l */
    private boolean f75974l;

    /* JADX INFO: renamed from: m */
    private int f75975m;

    /* JADX INFO: renamed from: n */
    private int f75976n;

    /* JADX INFO: renamed from: o */
    private int f75977o;

    /* JADX INFO: renamed from: p */
    private boolean f75978p;

    /* JADX INFO: renamed from: q */
    private long f75979q;

    /* JADX INFO: renamed from: r */
    private int f75980r;

    /* JADX INFO: renamed from: s */
    private long f75981s;

    /* JADX INFO: renamed from: t */
    private TrackOutput f75982t;

    /* JADX INFO: renamed from: u */
    private long f75983u;

    public AdtsReader(boolean z2) {
        this(z2, null);
    }

    public AdtsReader(boolean z2, String str) {
        this.f75964b = new ParsableBitArray(new byte[7]);
        this.f75965c = new ParsableByteArray(Arrays.copyOf(f75962v, 10));
        m69855q();
        this.f75975m = -1;
        this.f75976n = -1;
        this.f75979q = C16907C.TIME_UNSET;
        this.f75981s = C16907C.TIME_UNSET;
        this.f75963a = z2;
        this.f75966d = str;
    }

    /* JADX INFO: renamed from: a */
    private void m69843a() {
        Assertions.m73586e(this.f75968f);
        Util.m74036j(this.f75982t);
        Util.m74036j(this.f75969g);
    }

    /* JADX INFO: renamed from: e */
    private void m69844e(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m73855a() == 0) {
            return;
        }
        this.f75964b.f80562a[0] = parsableByteArray.m73858e()[parsableByteArray.m73859f()];
        this.f75964b.m73825p(2);
        int iM73817h = this.f75964b.m73817h(4);
        int i3 = this.f75976n;
        if (i3 != -1 && iM73817h != i3) {
            m69853o();
            return;
        }
        if (!this.f75974l) {
            this.f75974l = true;
            this.f75975m = this.f75977o;
            this.f75976n = iM73817h;
        }
        m69856r();
    }

    /* JADX INFO: renamed from: f */
    private boolean m69845f(ParsableByteArray parsableByteArray, int i3) {
        parsableByteArray.m73853U(i3 + 1);
        if (!m69859u(parsableByteArray, this.f75964b.f80562a, 1)) {
            return false;
        }
        this.f75964b.m73825p(4);
        int iM73817h = this.f75964b.m73817h(1);
        int i4 = this.f75975m;
        if (i4 != -1 && iM73817h != i4) {
            return false;
        }
        if (this.f75976n != -1) {
            if (!m69859u(parsableByteArray, this.f75964b.f80562a, 1)) {
                return true;
            }
            this.f75964b.m73825p(2);
            if (this.f75964b.m73817h(4) != this.f75976n) {
                return false;
            }
            parsableByteArray.m73853U(i3 + 2);
        }
        if (!m69859u(parsableByteArray, this.f75964b.f80562a, 4)) {
            return true;
        }
        this.f75964b.m73825p(14);
        int iM73817h2 = this.f75964b.m73817h(13);
        if (iM73817h2 < 7) {
            return false;
        }
        byte[] bArrM73858e = parsableByteArray.m73858e();
        int iM73860g = parsableByteArray.m73860g();
        int i5 = i3 + iM73817h2;
        if (i5 >= iM73860g) {
            return true;
        }
        byte b3 = bArrM73858e[i5];
        if (b3 == -1) {
            int i6 = i5 + 1;
            if (i6 == iM73860g) {
                return true;
            }
            return m69848j((byte) -1, bArrM73858e[i6]) && ((bArrM73858e[i6] & 8) >> 3) == iM73817h;
        }
        if (b3 != 73) {
            return false;
        }
        int i7 = i5 + 1;
        if (i7 == iM73860g) {
            return true;
        }
        if (bArrM73858e[i7] != 68) {
            return false;
        }
        int i8 = i5 + 2;
        return i8 == iM73860g || bArrM73858e[i8] == 51;
    }

    /* JADX INFO: renamed from: g */
    private boolean m69846g(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        int iMin = Math.min(parsableByteArray.m73855a(), i3 - this.f75971i);
        parsableByteArray.m73864l(bArr, this.f75971i, iMin);
        int i4 = this.f75971i + iMin;
        this.f75971i = i4;
        return i4 == i3;
    }

    /* JADX INFO: renamed from: h */
    private void m69847h(ParsableByteArray parsableByteArray) {
        byte[] bArrM73858e = parsableByteArray.m73858e();
        int iM73859f = parsableByteArray.m73859f();
        int iM73860g = parsableByteArray.m73860g();
        while (iM73859f < iM73860g) {
            int i3 = iM73859f + 1;
            byte b3 = bArrM73858e[iM73859f];
            int i4 = b3 & 255;
            if (this.f75972j == 512 && m69848j((byte) -1, (byte) i4) && (this.f75974l || m69845f(parsableByteArray, iM73859f - 1))) {
                this.f75977o = (b3 & 8) >> 3;
                this.f75973k = (b3 & 1) == 0;
                if (this.f75974l) {
                    m69856r();
                } else {
                    m69854p();
                }
                parsableByteArray.m73853U(i3);
                return;
            }
            int i5 = this.f75972j;
            int i6 = i4 | i5;
            if (i6 == 329) {
                this.f75972j = 768;
            } else if (i6 == 511) {
                this.f75972j = 512;
            } else if (i6 == 836) {
                this.f75972j = 1024;
            } else if (i6 == 1075) {
                m69857s();
                parsableByteArray.m73853U(i3);
                return;
            } else if (i5 != 256) {
                this.f75972j = 256;
            }
            iM73859f = i3;
        }
        parsableByteArray.m73853U(iM73859f);
    }

    /* JADX INFO: renamed from: j */
    private boolean m69848j(byte b3, byte b4) {
        return m69849k(((b3 & 255) << 8) | (b4 & 255));
    }

    /* JADX INFO: renamed from: k */
    public static boolean m69849k(int i3) {
        return (i3 & 65526) == 65520;
    }

    /* JADX INFO: renamed from: l */
    private void m69850l() {
        this.f75964b.m73825p(0);
        if (this.f75978p) {
            this.f75964b.m73827r(10);
        } else {
            int i3 = 2;
            int iM73817h = this.f75964b.m73817h(2) + 1;
            if (iM73817h != 2) {
                Log.m73742i("AdtsReader", "Detected audio object type: " + iM73817h + ", but assuming AAC LC.");
            } else {
                i3 = iM73817h;
            }
            this.f75964b.m73827r(5);
            byte[] bArrM68643b = AacUtil.m68643b(i3, this.f75976n, this.f75964b.m73817h(3));
            AacUtil.Config configM68647f = AacUtil.m68647f(bArrM68643b);
            Format formatM67608G = new Format.Builder().m67622U(this.f75967e).m67634g0(MimeTypes.AUDIO_AAC).m67612K(configM68647f.f74581c).m67611J(configM68647f.f74580b).m67635h0(configM68647f.f74579a).m67623V(Collections.singletonList(bArrM68643b)).m67625X(this.f75966d).m67608G();
            this.f75979q = 1024000000 / ((long) formatM67608G.f73577B);
            this.f75968f.mo69332d(formatM67608G);
            this.f75978p = true;
        }
        this.f75964b.m73827r(4);
        int iM73817h2 = this.f75964b.m73817h(13);
        int i4 = iM73817h2 - 7;
        if (this.f75973k) {
            i4 = iM73817h2 - 9;
        }
        m69858t(this.f75968f, this.f75979q, 0, i4);
    }

    /* JADX INFO: renamed from: m */
    private void m69851m() {
        this.f75969g.mo69331c(this.f75965c, 10);
        this.f75965c.m73853U(6);
        m69858t(this.f75969g, 0L, 10, this.f75965c.m73839G() + 10);
    }

    /* JADX INFO: renamed from: n */
    private void m69852n(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m73855a(), this.f75980r - this.f75971i);
        this.f75982t.mo69331c(parsableByteArray, iMin);
        int i3 = this.f75971i + iMin;
        this.f75971i = i3;
        int i4 = this.f75980r;
        if (i3 == i4) {
            long j3 = this.f75981s;
            if (j3 != C16907C.TIME_UNSET) {
                this.f75982t.mo69333e(j3, 1, i4, 0, null);
                this.f75981s += this.f75983u;
            }
            m69855q();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m69853o() {
        this.f75974l = false;
        m69855q();
    }

    /* JADX INFO: renamed from: p */
    private void m69854p() {
        this.f75970h = 1;
        this.f75971i = 0;
    }

    /* JADX INFO: renamed from: q */
    private void m69855q() {
        this.f75970h = 0;
        this.f75971i = 0;
        this.f75972j = 256;
    }

    /* JADX INFO: renamed from: r */
    private void m69856r() {
        this.f75970h = 3;
        this.f75971i = 0;
    }

    /* JADX INFO: renamed from: s */
    private void m69857s() {
        this.f75970h = 2;
        this.f75971i = f75962v.length;
        this.f75980r = 0;
        this.f75965c.m73853U(0);
    }

    /* JADX INFO: renamed from: t */
    private void m69858t(TrackOutput trackOutput, long j3, int i3, int i4) {
        this.f75970h = 4;
        this.f75971i = i3;
        this.f75982t = trackOutput;
        this.f75983u = j3;
        this.f75980r = i4;
    }

    /* JADX INFO: renamed from: u */
    private boolean m69859u(ParsableByteArray parsableByteArray, byte[] bArr, int i3) {
        if (parsableByteArray.m73855a() < i3) {
            return false;
        }
        parsableByteArray.m73864l(bArr, 0, i3);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f75981s = j3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) {
        m69843a();
        while (parsableByteArray.m73855a() > 0) {
            int i3 = this.f75970h;
            if (i3 == 0) {
                m69847h(parsableByteArray);
            } else if (i3 == 1) {
                m69844e(parsableByteArray);
            } else if (i3 != 2) {
                if (i3 == 3) {
                    if (m69846g(parsableByteArray, this.f75964b.f80562a, this.f75973k ? 7 : 5)) {
                        m69850l();
                    }
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException();
                    }
                    m69852n(parsableByteArray);
                }
            } else if (m69846g(parsableByteArray, this.f75965c.m73858e(), 10)) {
                m69851m();
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f75967e = trackIdGenerator.m69998b();
        TrackOutput trackOutputTrack = extractorOutput.track(trackIdGenerator.m69999c(), 1);
        this.f75968f = trackOutputTrack;
        this.f75982t = trackOutputTrack;
        if (!this.f75963a) {
            this.f75969g = new DummyTrackOutput();
            return;
        }
        trackIdGenerator.m69997a();
        TrackOutput trackOutputTrack2 = extractorOutput.track(trackIdGenerator.m69999c(), 5);
        this.f75969g = trackOutputTrack2;
        trackOutputTrack2.mo69332d(new Format.Builder().m67622U(trackIdGenerator.m69998b()).m67634g0(MimeTypes.APPLICATION_ID3).m67608G());
    }

    /* JADX INFO: renamed from: i */
    public long m69860i() {
        return this.f75979q;
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f75981s = C16907C.TIME_UNSET;
        m69853o();
    }
}
