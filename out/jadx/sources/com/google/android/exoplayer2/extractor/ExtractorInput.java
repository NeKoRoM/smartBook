package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.upstream.DataReader;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public interface ExtractorInput extends DataReader {
    /* JADX INFO: renamed from: a */
    int mo69317a(byte[] bArr, int i3, int i4);

    void advancePeekPosition(int i3);

    boolean advancePeekPosition(int i3, boolean z2);

    long getLength();

    long getPeekPosition();

    long getPosition();

    void peekFully(byte[] bArr, int i3, int i4);

    boolean peekFully(byte[] bArr, int i3, int i4, boolean z2);

    @Override // com.google.android.exoplayer2.upstream.DataReader
    int read(byte[] bArr, int i3, int i4);

    void readFully(byte[] bArr, int i3, int i4);

    boolean readFully(byte[] bArr, int i3, int i4, boolean z2);

    void resetPeekPosition();

    int skip(int i3);

    void skipFully(int i3);
}
