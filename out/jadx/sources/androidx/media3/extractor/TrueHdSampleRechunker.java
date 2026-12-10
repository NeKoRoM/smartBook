package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public final class TrueHdSampleRechunker {

    /* JADX INFO: renamed from: a */
    private final byte[] f44105a = new byte[10];

    /* JADX INFO: renamed from: b */
    private boolean f44106b;

    /* JADX INFO: renamed from: c */
    private int f44107c;

    /* JADX INFO: renamed from: d */
    private long f44108d;

    /* JADX INFO: renamed from: e */
    private int f44109e;

    /* JADX INFO: renamed from: f */
    private int f44110f;

    /* JADX INFO: renamed from: g */
    private int f44111g;

    /* JADX INFO: renamed from: a */
    public void m37324a(TrackOutput trackOutput, TrackOutput.CryptoData cryptoData) {
        if (this.f44107c > 0) {
            trackOutput.mo35225f(this.f44108d, this.f44109e, this.f44110f, this.f44111g, cryptoData);
            this.f44107c = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m37325b() {
        this.f44106b = false;
        this.f44107c = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m37326c(TrackOutput trackOutput, long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
        Assertions.m32647h(this.f44111g <= i4 + i5, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f44106b) {
            int i6 = this.f44107c;
            int i7 = i6 + 1;
            this.f44107c = i7;
            if (i6 == 0) {
                this.f44108d = j3;
                this.f44109e = i3;
                this.f44110f = 0;
            }
            this.f44110f += i4;
            this.f44111g = i5;
            if (i7 >= 16) {
                m37324a(trackOutput, cryptoData);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m37327d(ExtractorInput extractorInput) {
        if (this.f44106b) {
            return;
        }
        extractorInput.peekFully(this.f44105a, 0, 10);
        extractorInput.resetPeekPosition();
        if (Ac3Util.m37174j(this.f44105a) == 0) {
            return;
        }
        this.f44106b = true;
    }
}
