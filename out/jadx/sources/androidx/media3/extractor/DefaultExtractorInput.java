package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DefaultExtractorInput implements ExtractorInput {

    /* JADX INFO: renamed from: b */
    private final DataReader f43994b;

    /* JADX INFO: renamed from: c */
    private final long f43995c;

    /* JADX INFO: renamed from: d */
    private long f43996d;

    /* JADX INFO: renamed from: f */
    private int f43998f;

    /* JADX INFO: renamed from: g */
    private int f43999g;

    /* JADX INFO: renamed from: e */
    private byte[] f43997e = new byte[65536];

    /* JADX INFO: renamed from: a */
    private final byte[] f43993a = new byte[4096];

    static {
        MediaLibraryInfo.m32026a("media3.extractor");
    }

    public DefaultExtractorInput(DataReader dataReader, long j3, long j4) {
        this.f43994b = dataReader;
        this.f43996d = j3;
        this.f43995c = j4;
    }

    /* JADX INFO: renamed from: d */
    private void m37230d(int i3) {
        if (i3 != -1) {
            this.f43996d += (long) i3;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m37231e(int i3) {
        int i4 = this.f43998f + i3;
        byte[] bArr = this.f43997e;
        if (i4 > bArr.length) {
            this.f43997e = Arrays.copyOf(this.f43997e, Util.m33020p(bArr.length * 2, 65536 + i4, i4 + 524288));
        }
    }

    /* JADX INFO: renamed from: f */
    private int m37232f(byte[] bArr, int i3, int i4) {
        int i5 = this.f43999g;
        if (i5 == 0) {
            return 0;
        }
        int iMin = Math.min(i5, i4);
        System.arraycopy(this.f43997e, 0, bArr, i3, iMin);
        m37235j(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: g */
    private int m37233g(byte[] bArr, int i3, int i4, int i5, boolean z2) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i6 = this.f43994b.read(bArr, i3 + i5, i4 - i5);
        if (i6 != -1) {
            return i5 + i6;
        }
        if (i5 == 0 && z2) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: h */
    private int m37234h(int i3) {
        int iMin = Math.min(this.f43999g, i3);
        m37235j(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: j */
    private void m37235j(int i3) {
        int i4 = this.f43999g - i3;
        this.f43999g = i4;
        this.f43998f = 0;
        byte[] bArr = this.f43997e;
        byte[] bArr2 = i4 < bArr.length - 524288 ? new byte[65536 + i4] : bArr;
        System.arraycopy(bArr, i3, bArr2, 0, i4);
        this.f43997e = bArr2;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    /* JADX INFO: renamed from: a */
    public int mo37236a(byte[] bArr, int i3, int i4) throws EOFException, InterruptedIOException {
        int iMin;
        m37231e(i4);
        int i5 = this.f43999g;
        int i6 = this.f43998f;
        int i7 = i5 - i6;
        if (i7 == 0) {
            iMin = m37233g(this.f43997e, i6, i4, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f43999g += iMin;
        } else {
            iMin = Math.min(i4, i7);
        }
        System.arraycopy(this.f43997e, this.f43998f, bArr, i3, iMin);
        this.f43998f += iMin;
        return iMin;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void advancePeekPosition(int i3) throws EOFException, InterruptedIOException {
        advancePeekPosition(i3, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean advancePeekPosition(int i3, boolean z2) throws EOFException, InterruptedIOException {
        m37231e(i3);
        int iM37233g = this.f43999g - this.f43998f;
        while (iM37233g < i3) {
            iM37233g = m37233g(this.f43997e, this.f43998f, i3, iM37233g, z2);
            if (iM37233g == -1) {
                return false;
            }
            this.f43999g = this.f43998f + iM37233g;
        }
        this.f43998f += i3;
        return true;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return this.f43995c;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.f43996d + ((long) this.f43998f);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return this.f43996d;
    }

    /* JADX INFO: renamed from: i */
    public boolean m37237i(int i3, boolean z2) throws EOFException, InterruptedIOException {
        int iM37234h = m37234h(i3);
        while (iM37234h < i3 && iM37234h != -1) {
            iM37234h = m37233g(this.f43993a, -iM37234h, Math.min(i3, this.f43993a.length + iM37234h), iM37234h, z2);
        }
        m37230d(iM37234h);
        return iM37234h != -1;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i3, int i4) {
        peekFully(bArr, i3, i4, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i3, int i4, boolean z2) {
        if (!advancePeekPosition(i4, z2)) {
            return false;
        }
        System.arraycopy(this.f43997e, this.f43998f - i4, bArr, i3, i4);
        return true;
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public int read(byte[] bArr, int i3, int i4) throws EOFException, InterruptedIOException {
        int iM37232f = m37232f(bArr, i3, i4);
        if (iM37232f == 0) {
            iM37232f = m37233g(bArr, i3, i4, 0, true);
        }
        m37230d(iM37232f);
        return iM37232f;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i3, int i4) throws EOFException, InterruptedIOException {
        readFully(bArr, i3, i4, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i3, int i4, boolean z2) throws EOFException, InterruptedIOException {
        int iM37232f = m37232f(bArr, i3, i4);
        while (iM37232f < i4 && iM37232f != -1) {
            iM37232f = m37233g(bArr, i3, i4, iM37232f, z2);
        }
        m37230d(iM37232f);
        return iM37232f != -1;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.f43998f = 0;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int skip(int i3) throws EOFException, InterruptedIOException {
        int iM37234h = m37234h(i3);
        if (iM37234h == 0) {
            byte[] bArr = this.f43993a;
            iM37234h = m37233g(bArr, 0, Math.min(i3, bArr.length), 0, true);
        }
        m37230d(iM37234h);
        return iM37234h;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void skipFully(int i3) throws EOFException, InterruptedIOException {
        m37237i(i3, false);
    }
}
