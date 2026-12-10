package com.google.android.exoplayer2.extractor.p197ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class LatmReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: a */
    private final String f76133a;

    /* JADX INFO: renamed from: b */
    private final ParsableByteArray f76134b;

    /* JADX INFO: renamed from: c */
    private final ParsableBitArray f76135c;

    /* JADX INFO: renamed from: d */
    private TrackOutput f76136d;

    /* JADX INFO: renamed from: e */
    private String f76137e;

    /* JADX INFO: renamed from: f */
    private Format f76138f;

    /* JADX INFO: renamed from: g */
    private int f76139g;

    /* JADX INFO: renamed from: h */
    private int f76140h;

    /* JADX INFO: renamed from: i */
    private int f76141i;

    /* JADX INFO: renamed from: j */
    private int f76142j;

    /* JADX INFO: renamed from: k */
    private long f76143k;

    /* JADX INFO: renamed from: l */
    private boolean f76144l;

    /* JADX INFO: renamed from: m */
    private int f76145m;

    /* JADX INFO: renamed from: n */
    private int f76146n;

    /* JADX INFO: renamed from: o */
    private int f76147o;

    /* JADX INFO: renamed from: p */
    private boolean f76148p;

    /* JADX INFO: renamed from: q */
    private long f76149q;

    /* JADX INFO: renamed from: r */
    private int f76150r;

    /* JADX INFO: renamed from: s */
    private long f76151s;

    /* JADX INFO: renamed from: t */
    private int f76152t;

    /* JADX INFO: renamed from: u */
    private String f76153u;

    public LatmReader(String str) {
        this.f76133a = str;
        ParsableByteArray parsableByteArray = new ParsableByteArray(1024);
        this.f76134b = parsableByteArray;
        this.f76135c = new ParsableBitArray(parsableByteArray.m73858e());
        this.f76143k = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private static long m69912a(ParsableBitArray parsableBitArray) {
        return parsableBitArray.m73817h((parsableBitArray.m73817h(2) + 1) * 8);
    }

    /* JADX INFO: renamed from: e */
    private void m69913e(ParsableBitArray parsableBitArray) throws ParserException {
        if (!parsableBitArray.m73816g()) {
            this.f76144l = true;
            m69918j(parsableBitArray);
        } else if (!this.f76144l) {
            return;
        }
        if (this.f76145m != 0) {
            throw ParserException.m67974a(null, null);
        }
        if (this.f76146n != 0) {
            throw ParserException.m67974a(null, null);
        }
        m69917i(parsableBitArray, m69916h(parsableBitArray));
        if (this.f76148p) {
            parsableBitArray.m73827r((int) this.f76149q);
        }
    }

    /* JADX INFO: renamed from: f */
    private int m69914f(ParsableBitArray parsableBitArray) throws ParserException {
        int iM73811b = parsableBitArray.m73811b();
        AacUtil.Config configM68646e = AacUtil.m68646e(parsableBitArray, true);
        this.f76153u = configM68646e.f74581c;
        this.f76150r = configM68646e.f74579a;
        this.f76152t = configM68646e.f74580b;
        return iM73811b - parsableBitArray.m73811b();
    }

    /* JADX INFO: renamed from: g */
    private void m69915g(ParsableBitArray parsableBitArray) {
        int iM73817h = parsableBitArray.m73817h(3);
        this.f76147o = iM73817h;
        if (iM73817h == 0) {
            parsableBitArray.m73827r(8);
            return;
        }
        if (iM73817h == 1) {
            parsableBitArray.m73827r(9);
            return;
        }
        if (iM73817h == 3 || iM73817h == 4 || iM73817h == 5) {
            parsableBitArray.m73827r(6);
        } else {
            if (iM73817h != 6 && iM73817h != 7) {
                throw new IllegalStateException();
            }
            parsableBitArray.m73827r(1);
        }
    }

    /* JADX INFO: renamed from: h */
    private int m69916h(ParsableBitArray parsableBitArray) throws ParserException {
        int iM73817h;
        if (this.f76147o != 0) {
            throw ParserException.m67974a(null, null);
        }
        int i3 = 0;
        do {
            iM73817h = parsableBitArray.m73817h(8);
            i3 += iM73817h;
        } while (iM73817h == 255);
        return i3;
    }

    /* JADX INFO: renamed from: i */
    private void m69917i(ParsableBitArray parsableBitArray, int i3) {
        int iM73814e = parsableBitArray.m73814e();
        if ((iM73814e & 7) == 0) {
            this.f76134b.m73853U(iM73814e >> 3);
        } else {
            parsableBitArray.m73818i(this.f76134b.m73858e(), 0, i3 * 8);
            this.f76134b.m73853U(0);
        }
        this.f76136d.mo69331c(this.f76134b, i3);
        long j3 = this.f76143k;
        if (j3 != C16907C.TIME_UNSET) {
            this.f76136d.mo69333e(j3, 1, i3, 0, null);
            this.f76143k += this.f76151s;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m69918j(ParsableBitArray parsableBitArray) throws ParserException {
        boolean zM73816g;
        int iM73817h = parsableBitArray.m73817h(1);
        int iM73817h2 = iM73817h == 1 ? parsableBitArray.m73817h(1) : 0;
        this.f76145m = iM73817h2;
        if (iM73817h2 != 0) {
            throw ParserException.m67974a(null, null);
        }
        if (iM73817h == 1) {
            m69912a(parsableBitArray);
        }
        if (!parsableBitArray.m73816g()) {
            throw ParserException.m67974a(null, null);
        }
        this.f76146n = parsableBitArray.m73817h(6);
        int iM73817h3 = parsableBitArray.m73817h(4);
        int iM73817h4 = parsableBitArray.m73817h(3);
        if (iM73817h3 != 0 || iM73817h4 != 0) {
            throw ParserException.m67974a(null, null);
        }
        if (iM73817h == 0) {
            int iM73814e = parsableBitArray.m73814e();
            int iM69914f = m69914f(parsableBitArray);
            parsableBitArray.m73825p(iM73814e);
            byte[] bArr = new byte[(iM69914f + 7) / 8];
            parsableBitArray.m73818i(bArr, 0, iM69914f);
            Format formatM67608G = new Format.Builder().m67622U(this.f76137e).m67634g0(MimeTypes.AUDIO_AAC).m67612K(this.f76153u).m67611J(this.f76152t).m67635h0(this.f76150r).m67623V(Collections.singletonList(bArr)).m67625X(this.f76133a).m67608G();
            if (!formatM67608G.equals(this.f76138f)) {
                this.f76138f = formatM67608G;
                this.f76151s = 1024000000 / ((long) formatM67608G.f73577B);
                this.f76136d.mo69332d(formatM67608G);
            }
        } else {
            parsableBitArray.m73827r(((int) m69912a(parsableBitArray)) - m69914f(parsableBitArray));
        }
        m69915g(parsableBitArray);
        boolean zM73816g2 = parsableBitArray.m73816g();
        this.f76148p = zM73816g2;
        this.f76149q = 0L;
        if (zM73816g2) {
            if (iM73817h == 1) {
                this.f76149q = m69912a(parsableBitArray);
            } else {
                do {
                    zM73816g = parsableBitArray.m73816g();
                    this.f76149q = (this.f76149q << 8) + ((long) parsableBitArray.m73817h(8));
                } while (zM73816g);
            }
        }
        if (parsableBitArray.m73816g()) {
            parsableBitArray.m73827r(8);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m69919k(int i3) {
        this.f76134b.m73849Q(i3);
        this.f76135c.m73823n(this.f76134b.m73858e());
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: b */
    public void mo69828b(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f76143k = j3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: c */
    public void mo69829c(ParsableByteArray parsableByteArray) throws ParserException {
        Assertions.m73590i(this.f76136d);
        while (parsableByteArray.m73855a() > 0) {
            int i3 = this.f76139g;
            if (i3 != 0) {
                if (i3 == 1) {
                    int iM73840H = parsableByteArray.m73840H();
                    if ((iM73840H & 224) == 224) {
                        this.f76142j = iM73840H;
                        this.f76139g = 2;
                    } else if (iM73840H != 86) {
                        this.f76139g = 0;
                    }
                } else if (i3 == 2) {
                    int iM73840H2 = ((this.f76142j & (-225)) << 8) | parsableByteArray.m73840H();
                    this.f76141i = iM73840H2;
                    if (iM73840H2 > this.f76134b.m73858e().length) {
                        m69919k(this.f76141i);
                    }
                    this.f76140h = 0;
                    this.f76139g = 3;
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(parsableByteArray.m73855a(), this.f76141i - this.f76140h);
                    parsableByteArray.m73864l(this.f76135c.f80562a, this.f76140h, iMin);
                    int i4 = this.f76140h + iMin;
                    this.f76140h = i4;
                    if (i4 == this.f76141i) {
                        this.f76135c.m73825p(0);
                        m69913e(this.f76135c);
                        this.f76139g = 0;
                    }
                }
            } else if (parsableByteArray.m73840H() == 86) {
                this.f76139g = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    /* JADX INFO: renamed from: d */
    public void mo69830d(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m69997a();
        this.f76136d = extractorOutput.track(trackIdGenerator.m69999c(), 1);
        this.f76137e = trackIdGenerator.m69998b();
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.p197ts.ElementaryStreamReader
    public void seek() {
        this.f76139g = 0;
        this.f76143k = C16907C.TIME_UNSET;
        this.f76144l = false;
    }
}
