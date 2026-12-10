package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public interface ExtractorInput {
    void advancePeekPosition(int i3) throws InterruptedException, IOException;

    boolean advancePeekPosition(int i3, boolean z2) throws InterruptedException, IOException;

    long getLength();

    long getPeekPosition();

    long getPosition();

    void peekFully(byte[] bArr, int i3, int i4) throws InterruptedException, IOException;

    boolean peekFully(byte[] bArr, int i3, int i4, boolean z2) throws InterruptedException, IOException;

    int read(byte[] bArr, int i3, int i4) throws InterruptedException, IOException;

    void readFully(byte[] bArr, int i3, int i4) throws InterruptedException, IOException;

    boolean readFully(byte[] bArr, int i3, int i4, boolean z2) throws InterruptedException, IOException;

    void resetPeekPosition();

    <E extends Throwable> void setRetryPosition(long j3, E e3) throws Throwable;

    int skip(int i3) throws InterruptedException, IOException;

    void skipFully(int i3) throws InterruptedException, IOException;

    boolean skipFully(int i3, boolean z2) throws InterruptedException, IOException;
}
