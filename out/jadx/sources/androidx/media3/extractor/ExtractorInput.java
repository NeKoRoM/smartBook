package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public interface ExtractorInput extends DataReader {
    /* JADX INFO: renamed from: a */
    int mo37236a(byte[] bArr, int i3, int i4);

    void advancePeekPosition(int i3);

    boolean advancePeekPosition(int i3, boolean z2);

    long getLength();

    long getPeekPosition();

    long getPosition();

    void peekFully(byte[] bArr, int i3, int i4);

    boolean peekFully(byte[] bArr, int i3, int i4, boolean z2);

    @Override // androidx.media3.common.DataReader
    int read(byte[] bArr, int i3, int i4);

    void readFully(byte[] bArr, int i3, int i4);

    boolean readFully(byte[] bArr, int i3, int i4, boolean z2);

    void resetPeekPosition();

    int skip(int i3);

    void skipFully(int i3);
}
