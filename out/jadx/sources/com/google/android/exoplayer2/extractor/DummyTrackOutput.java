package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class DummyTrackOutput implements TrackOutput {

    /* JADX INFO: renamed from: a */
    private final byte[] f75285a = new byte[4096];

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: a */
    public int mo69329a(DataReader dataReader, int i3, boolean z2, int i4) throws EOFException {
        int i5 = dataReader.read(this.f75285a, 0, Math.min(this.f75285a.length, i3));
        if (i5 != -1) {
            return i5;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: b */
    public /* synthetic */ int mo69330b(DataReader dataReader, int i3, boolean z2) {
        return AbstractC9871f.m69459a(this, dataReader, i3, z2);
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void mo69331c(ParsableByteArray parsableByteArray, int i3) {
        AbstractC9871f.m69460b(this, parsableByteArray, i3);
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: d */
    public void mo69332d(Format format) {
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: e */
    public void mo69333e(long j3, int i3, int i4, int i5, TrackOutput.CryptoData cryptoData) {
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* JADX INFO: renamed from: f */
    public void mo69334f(ParsableByteArray parsableByteArray, int i3, int i4) {
        parsableByteArray.m73854V(i3);
    }
}
