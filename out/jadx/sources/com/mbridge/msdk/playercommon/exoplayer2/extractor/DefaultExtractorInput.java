package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class DefaultExtractorInput implements ExtractorInput {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final DataSource dataSource;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final long streamLength;
    private byte[] peekBuffer = new byte[65536];
    private final byte[] scratchSpace = new byte[4096];

    public DefaultExtractorInput(DataSource dataSource, long j3, long j4) {
        this.dataSource = dataSource;
        this.position = j3;
        this.streamLength = j4;
    }

    private void commitBytesRead(int i3) {
        if (i3 != -1) {
            this.position += (long) i3;
        }
    }

    private void ensureSpaceForPeek(int i3) {
        int i4 = this.peekBufferPosition + i3;
        byte[] bArr = this.peekBuffer;
        if (i4 > bArr.length) {
            this.peekBuffer = Arrays.copyOf(this.peekBuffer, Util.constrainValue(bArr.length * 2, 65536 + i4, i4 + PEEK_MAX_FREE_SPACE));
        }
    }

    private int readFromDataSource(byte[] bArr, int i3, int i4, int i5, boolean z2) throws InterruptedException, IOException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        int i6 = this.dataSource.read(bArr, i3 + i5, i4 - i5);
        if (i6 != -1) {
            return i5 + i6;
        }
        if (i5 == 0 && z2) {
            return -1;
        }
        throw new EOFException();
    }

    private int readFromPeekBuffer(byte[] bArr, int i3, int i4) {
        int i5 = this.peekBufferLength;
        if (i5 == 0) {
            return 0;
        }
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.peekBuffer, 0, bArr, i3, iMin);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private int skipFromPeekBuffer(int i3) {
        int iMin = Math.min(this.peekBufferLength, i3);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private void updatePeekBuffer(int i3) {
        int i4 = this.peekBufferLength - i3;
        this.peekBufferLength = i4;
        this.peekBufferPosition = 0;
        byte[] bArr = this.peekBuffer;
        byte[] bArr2 = i4 < bArr.length - PEEK_MAX_FREE_SPACE ? new byte[65536 + i4] : bArr;
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        this.peekBuffer = bArr2;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final void advancePeekPosition(int i3) throws InterruptedException, IOException {
        advancePeekPosition(i3, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final boolean advancePeekPosition(int i3, boolean z2) throws InterruptedException, IOException {
        ensureSpaceForPeek(i3);
        int iMin = Math.min(this.peekBufferLength - this.peekBufferPosition, i3);
        while (iMin < i3) {
            iMin = readFromDataSource(this.peekBuffer, this.peekBufferPosition, i3, iMin, z2);
            if (iMin == -1) {
                return false;
            }
        }
        int i4 = this.peekBufferPosition + i3;
        this.peekBufferPosition = i4;
        this.peekBufferLength = Math.max(this.peekBufferLength, i4);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final long getLength() {
        return this.streamLength;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final long getPeekPosition() {
        return this.position + ((long) this.peekBufferPosition);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final long getPosition() {
        return this.position;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final void peekFully(byte[] bArr, int i3, int i4) throws InterruptedException, IOException {
        peekFully(bArr, i3, i4, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final boolean peekFully(byte[] bArr, int i3, int i4, boolean z2) throws InterruptedException, IOException {
        if (!advancePeekPosition(i4, z2)) {
            return false;
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition - i4, bArr, i3, i4);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final int read(byte[] bArr, int i3, int i4) throws InterruptedException, IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i3, i4);
        if (fromPeekBuffer == 0) {
            fromPeekBuffer = readFromDataSource(bArr, i3, i4, 0, true);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final void readFully(byte[] bArr, int i3, int i4) throws InterruptedException, IOException {
        readFully(bArr, i3, i4, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final boolean readFully(byte[] bArr, int i3, int i4, boolean z2) throws InterruptedException, IOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i3, i4);
        while (fromPeekBuffer < i4 && fromPeekBuffer != -1) {
            fromPeekBuffer = readFromDataSource(bArr, i3, i4, fromPeekBuffer, z2);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer != -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final <E extends Throwable> void setRetryPosition(long j3, E e3) throws Throwable {
        Assertions.checkArgument(j3 >= 0);
        this.position = j3;
        throw e3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final int skip(int i3) throws InterruptedException, IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i3);
        if (iSkipFromPeekBuffer == 0) {
            byte[] bArr = this.scratchSpace;
            iSkipFromPeekBuffer = readFromDataSource(bArr, 0, Math.min(i3, bArr.length), 0, true);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final void skipFully(int i3) throws InterruptedException, IOException {
        skipFully(i3, false);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput
    public final boolean skipFully(int i3, boolean z2) throws InterruptedException, IOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i3);
        while (iSkipFromPeekBuffer < i3 && iSkipFromPeekBuffer != -1) {
            iSkipFromPeekBuffer = readFromDataSource(this.scratchSpace, -iSkipFromPeekBuffer, Math.min(i3, this.scratchSpace.length + iSkipFromPeekBuffer), iSkipFromPeekBuffer, z2);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer != -1;
    }
}
