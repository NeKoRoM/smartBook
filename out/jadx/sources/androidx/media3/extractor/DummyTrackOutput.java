package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import java.io.EOFException;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class DummyTrackOutput implements TrackOutput {

    /* JADX INFO: renamed from: a */
    private final byte[] f44028a = new byte[4096];

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: a */
    public void mo35220a(ParsableByteArray parsableByteArray, int i3, int i4) {
        parsableByteArray.m32853V(i3);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo35221b(ParsableByteArray parsableByteArray, int i3) {
        AbstractC3087g.m37446b(this, parsableByteArray, i3);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: c */
    public int mo35222c(DataReader dataReader, int i3, boolean z2, int i4) throws EOFException {
        int i5 = dataReader.read(this.f44028a, 0, Math.min(this.f44028a.length, i3));
        if (i5 != -1) {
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
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: e */
    public /* synthetic */ int mo35224e(DataReader dataReader, int i3, boolean z2) {
        return AbstractC3087g.m37445a(this, dataReader, i3, z2);
    }

    @Override // androidx.media3.extractor.TrackOutput
    /* JADX INFO: renamed from: f */
    public void mo35225f(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
    }
}
