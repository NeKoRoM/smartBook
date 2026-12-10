package androidx.media3.extractor.text;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AbstractC3087g;
import androidx.media3.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;

/* JADX INFO: loaded from: classes4.dex */
class SubtitleTranscodingTrackOutput implements TrackOutput {

    /* JADX INFO: renamed from: a */
    private final TrackOutput f44859a;

    /* JADX INFO: renamed from: b */
    private final SubtitleParser.Factory f44860b;

    /* JADX INFO: renamed from: h */
    private SubtitleParser f44866h;

    /* JADX INFO: renamed from: i */
    private Format f44867i;

    /* JADX INFO: renamed from: c */
    private final CueEncoder f44861c = new CueEncoder();

    /* JADX INFO: renamed from: e */
    private int f44863e = 0;

    /* JADX INFO: renamed from: f */
    private int f44864f = 0;

    /* JADX INFO: renamed from: g */
    private byte[] f44865g = Util.f39948f;

    /* JADX INFO: renamed from: d */
    private final ParsableByteArray f44862d = new ParsableByteArray();

    public SubtitleTranscodingTrackOutput(TrackOutput trackOutput, SubtitleParser.Factory factory) {
        this.f44859a = trackOutput;
        this.f44860b = factory;
    }

    /* JADX INFO: renamed from: h */
    private void m37924h(int i3) {
        int length = this.f44865g.length;
        int i4 = this.f44864f;
        if (length - i4 >= i3) {
            return;
        }
        int i5 = i4 - this.f44863e;
        int iMax = Math.max(i5 * 2, i4 + i3);
        byte[] bArr = this.f44865g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f44863e, bArr2, 0, i5);
        this.f44863e = 0;
        this.f44864f = i5;
        this.f44865g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void m37925i(CuesWithTiming cuesWithTiming, long j3, int i3) {
        Assertions.m32648i(this.f44867i);
        byte[] bArrM37889a = this.f44861c.m37889a(cuesWithTiming.f44825a, cuesWithTiming.f44827c);
        this.f44862d.m32849R(bArrM37889a);
        this.f44859a.mo35221b(this.f44862d, bArrM37889a.length);
        int i4 = i3 & Integer.MAX_VALUE;
        long j4 = cuesWithTiming.f44826b;
        if (j4 == C16907C.TIME_UNSET) {
            Assertions.m32646g(this.f44867i.f38951r == Long.MAX_VALUE);
        } else {
            long j5 = this.f44867i.f38951r;
            j3 = j5 == Long.MAX_VALUE ? j3 + j4 : j4 + j5;
        }
        this.f44859a.mo35225f(j3, i4, bArrM37889a.length, 0, null);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: a */
    public void mo35220a(ParsableByteArray parsableByteArray, int i3, int i4) {
        if (this.f44866h == null) {
            this.f44859a.mo35220a(parsableByteArray, i3, i4);
            return;
        }
        m37924h(i3);
        parsableByteArray.m32863l(this.f44865g, this.f44864f, i3);
        this.f44864f += i3;
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo35221b(ParsableByteArray parsableByteArray, int i3) {
        AbstractC3087g.m37446b(this, parsableByteArray, i3);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: c */
    public int mo35222c(DataReader dataReader, int i3, boolean z2, int i4) throws EOFException {
        if (this.f44866h == null) {
            return this.f44859a.mo35222c(dataReader, i3, z2, i4);
        }
        m37924h(i3);
        int i5 = dataReader.read(this.f44865g, this.f44864f, i3);
        if (i5 != -1) {
            this.f44864f += i5;
            return i5;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: d */
    public void mo35223d(Format format) {
        Assertions.m32644e(format.f38947n);
        Assertions.m32640a(MimeTypes.m32123k(format.f38947n) == 3);
        if (!format.equals(this.f44867i)) {
            this.f44867i = format;
            this.f44866h = this.f44860b.mo37894a(format) ? this.f44860b.mo37896c(format) : null;
        }
        if (this.f44866h == null) {
            this.f44859a.mo35223d(format);
        } else {
            this.f44859a.mo35223d(format.m31843b().m31909i0("application/x-media3-cues").m31886L(format.f38947n).m31913m0(Long.MAX_VALUE).m31890P(this.f44860b.mo37895b(format)).m31882H());
        }
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: e */
    public /* synthetic */ int mo35224e(DataReader dataReader, int i3, boolean z2) {
        return AbstractC3087g.m37445a(this, dataReader, i3, z2);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: f */
    public void mo35225f(final long j3, final int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
        if (this.f44866h == null) {
            this.f44859a.mo35225f(j3, i3, i4, i5, cryptoData);
            return;
        }
        Assertions.m32641b(cryptoData == null, "DRM on subtitles is not supported");
        int i6 = (this.f44864f - i5) - i4;
        this.f44866h.mo37916a(this.f44865g, i6, i4, SubtitleParser.OutputOptions.m37920b(), new Consumer() { // from class: androidx.media3.extractor.text.e
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                this.f45024a.m37925i(j3, i3, (CuesWithTiming) obj);
            }
        });
        this.f44863e = i6 + i4;
    }

    /* JADX INFO: renamed from: k */
    public void m37927k() {
        SubtitleParser subtitleParser = this.f44866h;
        if (subtitleParser != null) {
            subtitleParser.reset();
        }
    }
}
