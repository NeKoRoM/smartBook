package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class DefaultExtractorInput implements ExtractorInput {

    /* JADX INFO: renamed from: b */
    private final DataReader f75260b;

    /* JADX INFO: renamed from: c */
    private final long f75261c;

    /* JADX INFO: renamed from: d */
    private long f75262d;

    /* JADX INFO: renamed from: f */
    private int f75264f;

    /* JADX INFO: renamed from: g */
    private int f75265g;

    /* JADX INFO: renamed from: e */
    private byte[] f75263e = new byte[65536];

    /* JADX INFO: renamed from: a */
    private final byte[] f75259a = new byte[4096];

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.extractor");
    }

    public DefaultExtractorInput(DataReader dataReader, long j3, long j4) {
        this.f75260b = dataReader;
        this.f75262d = j3;
        this.f75261c = j4;
    }

    /* JADX INFO: renamed from: g */
    private void m69311g(int i3) {
        if (i3 != -1) {
            this.f75262d += (long) i3;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m69312i(int i3) {
        int i4 = this.f75264f + i3;
        byte[] bArr = this.f75263e;
        if (i4 > bArr.length) {
            this.f75263e = Arrays.copyOf(this.f75263e, Util.m74050q(bArr.length * 2, 65536 + i4, i4 + 524288));
        }
    }

    /* JADX INFO: renamed from: j */
    private int m69313j(byte[] bArr, int i3, int i4) {
        int i5 = this.f75265g;
        if (i5 == 0) {
            return 0;
        }
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.f75263e, 0, bArr, i3, iMin);
        m69316n(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: k */
    private int m69314k(byte[] bArr, int i3, int i4, int i5, boolean z2) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i6 = this.f75260b.read(bArr, i3 + i5, i4 - i5);
        if (i6 != -1) {
            return i5 + i6;
        }
        if (i5 == 0 && z2) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: l */
    private int m69315l(int i3) {
        int iMin = Math.min(this.f75265g, i3);
        m69316n(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: n */
    private void m69316n(int i3) {
        int i4 = this.f75265g - i3;
        this.f75265g = i4;
        this.f75264f = 0;
        byte[] bArr = this.f75263e;
        byte[] bArr2 = i4 < bArr.length - 524288 ? new byte[65536 + i4] : bArr;
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        this.f75263e = bArr2;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* JADX INFO: renamed from: a */
    public int mo69317a(byte[] bArr, int i3, int i4) throws EOFException, InterruptedIOException {
        int iMin;
        m69312i(i4);
        int i5 = this.f75265g;
        int i6 = this.f75264f;
        int i7 = i5 - i6;
        if (i7 == 0) {
            iMin = m69314k(this.f75263e, i6, i4, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f75265g += iMin;
        } else {
            iMin = Math.min(i4, i7);
        }
        System.arraycopy(this.f75263e, this.f75264f, bArr, i3, iMin);
        this.f75264f += iMin;
        return iMin;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void advancePeekPosition(int i3) throws EOFException, InterruptedIOException {
        advancePeekPosition(i3, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean advancePeekPosition(int i3, boolean z2) throws EOFException, InterruptedIOException {
        m69312i(i3);
        int iM69314k = this.f75265g - this.f75264f;
        while (iM69314k < i3) {
            iM69314k = m69314k(this.f75263e, this.f75264f, i3, iM69314k, z2);
            if (iM69314k == -1) {
                return false;
            }
            this.f75265g = this.f75264f + iM69314k;
        }
        this.f75264f += i3;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getLength() {
        return this.f75261c;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.f75262d + ((long) this.f75264f);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPosition() {
        return this.f75262d;
    }

    /* JADX INFO: renamed from: m */
    public boolean m69318m(int i3, boolean z2) throws EOFException, InterruptedIOException {
        int iM69315l = m69315l(i3);
        while (iM69315l < i3 && iM69315l != -1) {
            iM69315l = m69314k(this.f75259a, -iM69315l, Math.min(i3, this.f75259a.length + iM69315l), iM69315l, z2);
        }
        m69311g(iM69315l);
        return iM69315l != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i3, int i4) {
        peekFully(bArr, i3, i4, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i3, int i4, boolean z2) {
        if (!advancePeekPosition(i4, z2)) {
            return false;
        }
        System.arraycopy(this.f75263e, this.f75264f - i4, bArr, i3, i4);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput, com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i3, int i4) throws EOFException, InterruptedIOException {
        int iM69313j = m69313j(bArr, i3, i4);
        if (iM69313j == 0) {
            iM69313j = m69314k(bArr, i3, i4, 0, true);
        }
        m69311g(iM69313j);
        return iM69313j;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i3, int i4) throws EOFException, InterruptedIOException {
        readFully(bArr, i3, i4, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i3, int i4, boolean z2) throws EOFException, InterruptedIOException {
        int iM69313j = m69313j(bArr, i3, i4);
        while (iM69313j < i4 && iM69313j != -1) {
            iM69313j = m69314k(bArr, i3, i4, iM69313j, z2);
        }
        m69311g(iM69313j);
        return iM69313j != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.f75264f = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public int skip(int i3) throws EOFException, InterruptedIOException {
        int iM69315l = m69315l(i3);
        if (iM69315l == 0) {
            byte[] bArr = this.f75259a;
            iM69315l = m69314k(bArr, 0, Math.min(i3, bArr.length), 0, true);
        }
        m69311g(iM69315l);
        return iM69315l;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void skipFully(int i3) throws EOFException, InterruptedIOException {
        m69318m(i3, false);
    }
}
