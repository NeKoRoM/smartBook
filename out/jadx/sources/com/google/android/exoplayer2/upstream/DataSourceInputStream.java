package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class DataSourceInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final DataSource f80029b;

    /* JADX INFO: renamed from: c */
    private final DataSpec f80030c;

    /* JADX INFO: renamed from: h */
    private long f80034h;

    /* JADX INFO: renamed from: f */
    private boolean f80032f = false;

    /* JADX INFO: renamed from: g */
    private boolean f80033g = false;

    /* JADX INFO: renamed from: d */
    private final byte[] f80031d = new byte[1];

    public DataSourceInputStream(DataSource dataSource, DataSpec dataSpec) {
        this.f80029b = dataSource;
        this.f80030c = dataSpec;
    }

    /* JADX INFO: renamed from: a */
    private void m73285a() {
        if (this.f80032f) {
            return;
        }
        this.f80029b.mo70779b(this.f80030c);
        this.f80032f = true;
    }

    /* JADX INFO: renamed from: b */
    public void m73286b() {
        m73285a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f80033g) {
            return;
        }
        this.f80029b.close();
        this.f80033g = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f80031d) == -1) {
            return -1;
        }
        return this.f80031d[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        Assertions.m73588g(!this.f80033g);
        m73285a();
        int i5 = this.f80029b.read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        this.f80034h += (long) i5;
        return i5;
    }
}
