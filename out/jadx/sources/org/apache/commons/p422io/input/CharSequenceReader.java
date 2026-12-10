package org.apache.commons.p422io.input;

import java.io.Reader;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class CharSequenceReader extends Reader implements Serializable {

    /* JADX INFO: renamed from: b */
    private final CharSequence f184918b;

    /* JADX INFO: renamed from: c */
    private int f184919c;

    /* JADX INFO: renamed from: d */
    private int f184920d;

    /* JADX INFO: renamed from: f */
    private final int f184921f;

    /* JADX INFO: renamed from: g */
    private final Integer f184922g;

    /* JADX INFO: renamed from: a */
    private int m162646a() {
        int length = this.f184918b.length();
        Integer num = this.f184922g;
        return Math.min(length, num == null ? Integer.MAX_VALUE : num.intValue());
    }

    /* JADX INFO: renamed from: b */
    private int m162647b() {
        return Math.min(this.f184918b.length(), this.f184921f);
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i3 = this.f184921f;
        this.f184919c = i3;
        this.f184920d = i3;
    }

    @Override // java.io.Reader
    public void mark(int i3) {
        this.f184920d = this.f184919c;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public int read() {
        if (this.f184919c >= m162646a()) {
            return -1;
        }
        CharSequence charSequence = this.f184918b;
        int i3 = this.f184919c;
        this.f184919c = i3 + 1;
        return charSequence.charAt(i3);
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) {
        if (this.f184919c >= m162646a()) {
            return -1;
        }
        Objects.requireNonNull(cArr, "array");
        if (i4 < 0 || i3 < 0 || i3 + i4 > cArr.length) {
            throw new IndexOutOfBoundsException("Array Size=" + cArr.length + ", offset=" + i3 + ", length=" + i4);
        }
        CharSequence charSequence = this.f184918b;
        if (charSequence instanceof String) {
            int iMin = Math.min(i4, m162646a() - this.f184919c);
            String str = (String) this.f184918b;
            int i5 = this.f184919c;
            str.getChars(i5, i5 + iMin, cArr, i3);
            this.f184919c += iMin;
            return iMin;
        }
        if (charSequence instanceof StringBuilder) {
            int iMin2 = Math.min(i4, m162646a() - this.f184919c);
            StringBuilder sb = (StringBuilder) this.f184918b;
            int i6 = this.f184919c;
            sb.getChars(i6, i6 + iMin2, cArr, i3);
            this.f184919c += iMin2;
            return iMin2;
        }
        if (charSequence instanceof StringBuffer) {
            int iMin3 = Math.min(i4, m162646a() - this.f184919c);
            StringBuffer stringBuffer = (StringBuffer) this.f184918b;
            int i7 = this.f184919c;
            stringBuffer.getChars(i7, i7 + iMin3, cArr, i3);
            this.f184919c += iMin3;
            return iMin3;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            int i10 = read();
            if (i10 == -1) {
                return i8;
            }
            cArr[i3 + i9] = (char) i10;
            i8++;
        }
        return i8;
    }

    @Override // java.io.Reader
    public boolean ready() {
        return this.f184919c < m162646a();
    }

    @Override // java.io.Reader
    public void reset() {
        this.f184919c = this.f184920d;
    }

    @Override // java.io.Reader
    public long skip(long j3) {
        if (j3 < 0) {
            throw new IllegalArgumentException("Number of characters to skip is less than zero: " + j3);
        }
        if (this.f184919c >= m162646a()) {
            return 0L;
        }
        int iMin = (int) Math.min(m162646a(), ((long) this.f184919c) + j3);
        int i3 = iMin - this.f184919c;
        this.f184919c = iMin;
        return i3;
    }

    public String toString() {
        return this.f184918b.subSequence(m162647b(), m162646a()).toString();
    }
}
