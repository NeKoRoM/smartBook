package androidx.media3.extractor.text;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AbstractC3080d;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import com.google.common.primitives.Ints;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class SubtitleExtractor implements Extractor {

    /* JADX INFO: renamed from: a */
    private final SubtitleParser f44834a;

    /* JADX INFO: renamed from: c */
    private final Format f44836c;

    /* JADX INFO: renamed from: g */
    private TrackOutput f44840g;

    /* JADX INFO: renamed from: h */
    private int f44841h;

    /* JADX INFO: renamed from: b */
    private final CueEncoder f44835b = new CueEncoder();

    /* JADX INFO: renamed from: f */
    private byte[] f44839f = Util.f39948f;

    /* JADX INFO: renamed from: e */
    private final ParsableByteArray f44838e = new ParsableByteArray();

    /* JADX INFO: renamed from: d */
    private final List f44837d = new ArrayList();

    /* JADX INFO: renamed from: i */
    private int f44842i = 0;

    /* JADX INFO: renamed from: j */
    private long[] f44843j = Util.f39949g;

    /* JADX INFO: renamed from: k */
    private long f44844k = C16907C.TIME_UNSET;

    /* JADX INFO: loaded from: classes14.dex */
    private static class Sample implements Comparable<Sample> {

        /* JADX INFO: renamed from: b */
        private final long f44845b;

        /* JADX INFO: renamed from: c */
        private final byte[] f44846c;

        private Sample(long j3, byte[] bArr) {
            this.f44845b = j3;
            this.f44846c = bArr;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(Sample sample) {
            return Long.compare(this.f44845b, sample.f44845b);
        }
    }

    public SubtitleExtractor(SubtitleParser subtitleParser, Format format) {
        this.f44834a = subtitleParser;
        this.f44836c = format.m31843b().m31909i0("application/x-media3-cues").m31886L(format.f38947n).m31882H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m37906f(CuesWithTiming cuesWithTiming) {
        Sample sample = new Sample(cuesWithTiming.f44826b, this.f44835b.m37889a(cuesWithTiming.f44825a, cuesWithTiming.f44827c));
        this.f44837d.add(sample);
        long j3 = this.f44844k;
        if (j3 == C16907C.TIME_UNSET || cuesWithTiming.f44826b >= j3) {
            m37911k(sample);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m37907g() throws ParserException {
        try {
            long j3 = this.f44844k;
            this.f44834a.mo37917b(this.f44839f, j3 != C16907C.TIME_UNSET ? SubtitleParser.OutputOptions.m37921c(j3) : SubtitleParser.OutputOptions.m37920b(), new Consumer() { // from class: androidx.media3.extractor.text.b
                @Override // androidx.media3.common.util.Consumer
                public final void accept(Object obj) {
                    this.f44868a.m37906f((CuesWithTiming) obj);
                }
            });
            Collections.sort(this.f44837d);
            this.f44843j = new long[this.f44837d.size()];
            for (int i3 = 0; i3 < this.f44837d.size(); i3++) {
                this.f44843j[i3] = ((Sample) this.f44837d.get(i3)).f44845b;
            }
            this.f44839f = Util.f39948f;
        } catch (RuntimeException e3) {
            throw ParserException.m32133a("SubtitleParser failed.", e3);
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m37908h(ExtractorInput extractorInput) {
        byte[] bArr = this.f44839f;
        if (bArr.length == this.f44841h) {
            this.f44839f = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f44839f;
        int i3 = this.f44841h;
        int i4 = extractorInput.read(bArr2, i3, bArr2.length - i3);
        if (i4 != -1) {
            this.f44841h += i4;
        }
        long length = extractorInput.getLength();
        return (length != -1 && ((long) this.f44841h) == length) || i4 == -1;
    }

    /* JADX INFO: renamed from: i */
    private boolean m37909i(ExtractorInput extractorInput) {
        return extractorInput.skip((extractorInput.getLength() > (-1L) ? 1 : (extractorInput.getLength() == (-1L) ? 0 : -1)) != 0 ? Ints.m81710d(extractorInput.getLength()) : 1024) == -1;
    }

    /* JADX INFO: renamed from: j */
    private void m37910j() {
        long j3 = this.f44844k;
        for (int iM32996h = j3 == C16907C.TIME_UNSET ? 0 : Util.m32996h(this.f44843j, j3, true, true); iM32996h < this.f44837d.size(); iM32996h++) {
            m37911k((Sample) this.f44837d.get(iM32996h));
        }
    }

    /* JADX INFO: renamed from: k */
    private void m37911k(Sample sample) {
        Assertions.m32648i(this.f44840g);
        int length = sample.f44846c.length;
        this.f44838e.m32849R(sample.f44846c);
        this.f44840g.mo35221b(this.f44838e, length);
        this.f44840g.mo35225f(sample.f44845b, 1, length, 0, null);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Extractor mo35242b() {
        return AbstractC3080d.m37406a(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: c */
    public int mo35243c(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int i3 = this.f44842i;
        Assertions.m32646g((i3 == 0 || i3 == 5) ? false : true);
        if (this.f44842i == 1) {
            int iM81710d = extractorInput.getLength() != -1 ? Ints.m81710d(extractorInput.getLength()) : 1024;
            if (iM81710d > this.f44839f.length) {
                this.f44839f = new byte[iM81710d];
            }
            this.f44841h = 0;
            this.f44842i = 2;
        }
        if (this.f44842i == 2 && m37908h(extractorInput)) {
            m37907g();
            this.f44842i = 4;
        }
        if (this.f44842i == 3 && m37909i(extractorInput)) {
            m37910j();
            this.f44842i = 4;
        }
        return this.f44842i == 4 ? -1 : 0;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: d */
    public boolean mo35244d(ExtractorInput extractorInput) {
        return true;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: e */
    public void mo35245e(ExtractorOutput extractorOutput) {
        Assertions.m32646g(this.f44842i == 0);
        this.f44840g = extractorOutput.track(0, 3);
        extractorOutput.endTracks();
        extractorOutput.mo35208c(new IndexSeekMap(new long[]{0}, new long[]{0}, C16907C.TIME_UNSET));
        this.f44840g.mo35223d(this.f44836c);
        this.f44842i = 1;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
        if (this.f44842i == 5) {
            return;
        }
        this.f44834a.reset();
        this.f44842i = 5;
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j3, long j4) {
        int i3 = this.f44842i;
        Assertions.m32646g((i3 == 0 || i3 == 5) ? false : true);
        this.f44844k = j4;
        if (this.f44842i == 2) {
            this.f44842i = 1;
        }
        if (this.f44842i == 4) {
            this.f44842i = 3;
        }
    }
}
