package net.p414sf.jazzlib;

import android.support.v4.media.session.PlaybackStateCompat;
import com.json.mediationsdk.metadata.C13781a;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class InflaterInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: b */
    protected Inflater f183891b;

    /* JADX INFO: renamed from: c */
    protected byte[] f183892c;

    /* JADX INFO: renamed from: d */
    protected int f183893d;

    /* JADX INFO: renamed from: f */
    private final byte[] f183894f;

    public InflaterInputStream(InputStream inputStream, Inflater inflater) {
        this(inputStream, inflater, 4096);
    }

    public InflaterInputStream(InputStream inputStream, Inflater inflater, int i3) {
        super(inputStream);
        this.f183894f = new byte[1];
        this.f183893d = 0;
        if (inputStream == null) {
            throw new NullPointerException("in may not be null");
        }
        if (inflater == null) {
            throw new NullPointerException("inf may not be null");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("size may not be negative");
        }
        this.f183891b = inflater;
        this.f183892c = new byte[i3];
    }

    /* JADX INFO: renamed from: a */
    protected void m161663a() throws IOException {
        if (((FilterInputStream) this).in == null) {
            throw new ZipException("InflaterInputStream is closed");
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr = this.f183892c;
        int i3 = inputStream.read(bArr, 0, bArr.length);
        this.f183893d = i3;
        if (i3 < 0) {
            throw new ZipException("Deflated stream ends early.");
        }
        this.f183891b.m161657n(this.f183892c, 0, i3);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return !this.f183891b.m161649f() ? 1 : 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (((FilterInputStream) this).in != null) {
                ((FilterInputStream) this).in.close();
            }
            ((FilterInputStream) this).in = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (read(this.f183894f, 0, 1) > 0) {
            return this.f183894f[0] & 255;
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 == 0) {
            return 0;
        }
        while (true) {
            try {
                int iM161653j = this.f183891b.m161653j(bArr, i3, i4);
                if (iM161653j > 0) {
                    return iM161653j;
                }
                if (this.f183891b.m161654k() || this.f183891b.m161649f()) {
                    return -1;
                }
                if (!this.f183891b.m161655l()) {
                    throw new InternalError("Don't know what to do");
                }
                m161663a();
            } catch (DataFormatException e3) {
                throw new ZipException(e3.getMessage());
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) throws IOException {
        if (j3 < 0) {
            throw new IllegalArgumentException();
        }
        if (j3 == 0) {
            return 0L;
        }
        int i3 = j3 > PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH ? C13781a.f101803n : (int) j3;
        byte[] bArr = new byte[i3];
        long j4 = j3;
        while (j4 > 0) {
            int i4 = read(bArr, 0, j4 > ((long) i3) ? i3 : (int) j4);
            if (i4 <= 0) {
                break;
            }
            j4 -= (long) i4;
        }
        return j3 - j4;
    }
}
