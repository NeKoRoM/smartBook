package com.google.firebase.database.connection.util;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class StringListReader extends Reader {

    /* JADX INFO: renamed from: b */
    private List f90282b;

    /* JADX INFO: renamed from: c */
    private boolean f90283c = false;

    /* JADX INFO: renamed from: d */
    private int f90284d;

    /* JADX INFO: renamed from: g */
    private int f90286g = this.f90284d;

    /* JADX INFO: renamed from: f */
    private int f90285f;

    /* JADX INFO: renamed from: h */
    private int f90287h = this.f90285f;

    /* JADX INFO: renamed from: i */
    private boolean f90288i = false;

    public StringListReader() {
        this.f90282b = null;
        this.f90282b = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    private long m84101b(long j3) {
        long j4 = 0;
        while (this.f90285f < this.f90282b.size() && j4 < j3) {
            long j5 = j3 - j4;
            long jM84104e = m84104e();
            if (j5 < jM84104e) {
                this.f90284d = (int) (((long) this.f90284d) + j5);
                j4 += j5;
            } else {
                j4 += jM84104e;
                this.f90284d = 0;
                this.f90285f++;
            }
        }
        return j4;
    }

    /* JADX INFO: renamed from: c */
    private void m84102c() throws IOException {
        if (this.f90283c) {
            throw new IOException("Stream already closed");
        }
        if (!this.f90288i) {
            throw new IOException("Reader needs to be frozen before read operations can be called");
        }
    }

    /* JADX INFO: renamed from: d */
    private String m84103d() {
        if (this.f90285f < this.f90282b.size()) {
            return (String) this.f90282b.get(this.f90285f);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private int m84104e() {
        String strM84103d = m84103d();
        if (strM84103d == null) {
            return 0;
        }
        return strM84103d.length() - this.f90284d;
    }

    /* JADX INFO: renamed from: a */
    public void m84105a(String str) {
        if (this.f90288i) {
            throw new IllegalStateException("Trying to add string after reading");
        }
        if (str.length() > 0) {
            this.f90282b.add(str);
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m84102c();
        this.f90283c = true;
    }

    /* JADX INFO: renamed from: g */
    public void m84106g() {
        if (this.f90288i) {
            throw new IllegalStateException("Trying to freeze frozen StringListReader");
        }
        this.f90288i = true;
    }

    @Override // java.io.Reader
    public void mark(int i3) throws IOException {
        m84102c();
        this.f90286g = this.f90284d;
        this.f90287h = this.f90285f;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        m84102c();
        String strM84103d = m84103d();
        if (strM84103d == null) {
            return -1;
        }
        char cCharAt = strM84103d.charAt(this.f90284d);
        m84101b(1L);
        return cCharAt;
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) throws IOException {
        m84102c();
        int iRemaining = charBuffer.remaining();
        String strM84103d = m84103d();
        int i3 = 0;
        while (iRemaining > 0 && strM84103d != null) {
            int iMin = Math.min(strM84103d.length() - this.f90284d, iRemaining);
            String str = (String) this.f90282b.get(this.f90285f);
            int i4 = this.f90284d;
            charBuffer.put(str, i4, i4 + iMin);
            iRemaining -= iMin;
            i3 += iMin;
            m84101b(iMin);
            strM84103d = m84103d();
        }
        if (i3 > 0 || strM84103d != null) {
            return i3;
        }
        return -1;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws IOException {
        m84102c();
        String strM84103d = m84103d();
        int i5 = 0;
        while (strM84103d != null && i5 < i4) {
            int iMin = Math.min(m84104e(), i4 - i5);
            int i6 = this.f90284d;
            strM84103d.getChars(i6, i6 + iMin, cArr, i3 + i5);
            i5 += iMin;
            m84101b(iMin);
            strM84103d = m84103d();
        }
        if (i5 > 0 || strM84103d != null) {
            return i5;
        }
        return -1;
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        m84102c();
        return true;
    }

    @Override // java.io.Reader
    public void reset() {
        this.f90284d = this.f90286g;
        this.f90285f = this.f90287h;
    }

    @Override // java.io.Reader
    public long skip(long j3) throws IOException {
        m84102c();
        return m84101b(j3);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f90282b.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        return sb.toString();
    }
}
