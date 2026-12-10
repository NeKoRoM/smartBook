package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.io.InputStream;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public final class DataSourceInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final DataSource f40068b;

    /* JADX INFO: renamed from: c */
    private final DataSpec f40069c;

    /* JADX INFO: renamed from: h */
    private long f40073h;

    /* JADX INFO: renamed from: f */
    private boolean f40071f = false;

    /* JADX INFO: renamed from: g */
    private boolean f40072g = false;

    /* JADX INFO: renamed from: d */
    private final byte[] f40070d = new byte[1];

    public DataSourceInputStream(DataSource dataSource, DataSpec dataSpec) {
        this.f40068b = dataSource;
        this.f40069c = dataSpec;
    }

    /* JADX INFO: renamed from: a */
    private void m33120a() {
        if (this.f40071f) {
            return;
        }
        this.f40068b.mo33106b(this.f40069c);
        this.f40071f = true;
    }

    /* JADX INFO: renamed from: b */
    public void m33121b() {
        m33120a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f40072g) {
            return;
        }
        this.f40068b.close();
        this.f40072g = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f40070d) == -1) {
            return -1;
        }
        return this.f40070d[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        Assertions.m32646g(!this.f40072g);
        m33120a();
        int i5 = this.f40068b.read(bArr, i3, i4);
        if (i5 == -1) {
            return -1;
        }
        this.f40073h += (long) i5;
        return i5;
    }
}
