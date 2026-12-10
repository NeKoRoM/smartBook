package net.p414sf.jazzlib;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes14.dex */
public class GZIPInputStream extends InflaterInputStream {

    /* JADX INFO: renamed from: g */
    protected CRC32 f183850g;

    /* JADX INFO: renamed from: h */
    protected boolean f183851h;

    /* JADX INFO: renamed from: i */
    private boolean f183852i;

    /* JADX INFO: renamed from: b */
    private void m161642b() throws IOException {
        byte[] bArr = new byte[8];
        int iM161650g = this.f183891b.m161650g();
        if (iM161650g > 8) {
            iM161650g = 8;
        }
        System.arraycopy(this.f183892c, this.f183893d - this.f183891b.m161650g(), bArr, 0, iM161650g);
        int i3 = 8 - iM161650g;
        while (i3 > 0) {
            int i4 = ((FilterInputStream) this).in.read(bArr, 8 - i3, i3);
            if (i4 <= 0) {
                throw new EOFException("Early EOF in GZIP footer");
            }
            i3 -= i4;
        }
        int i5 = (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16) | (bArr[3] << Ascii.CAN);
        if (i5 == ((int) this.f183850g.m161596a())) {
            if ((((bArr[5] & 255) << 8) | (bArr[4] & 255) | ((bArr[6] & 255) << 16) | (bArr[7] << Ascii.CAN)) != this.f183891b.m161652i()) {
                throw new IOException("Number of bytes mismatch");
            }
            this.f183851h = true;
            return;
        }
        throw new IOException("GZIP crc sum mismatch, theirs \"" + Integer.toHexString(i5) + "\" and ours \"" + Integer.toHexString((int) this.f183850g.m161596a()));
    }

    /* JADX INFO: renamed from: c */
    private void m161643c() throws IOException {
        int i3;
        int i4;
        CRC32 crc32 = new CRC32();
        int i5 = ((FilterInputStream) this).in.read();
        if (i5 < 0) {
            this.f183851h = true;
            return;
        }
        crc32.update(i5);
        if (i5 != 31) {
            throw new IOException("Error in GZIP header, first byte doesn't match");
        }
        int i6 = ((FilterInputStream) this).in.read();
        if (i6 != 139) {
            throw new IOException("Error in GZIP header, second byte doesn't match");
        }
        crc32.update(i6);
        int i7 = ((FilterInputStream) this).in.read();
        if (i7 != 8) {
            throw new IOException("Error in GZIP header, data not in deflate format");
        }
        crc32.update(i7);
        int i8 = ((FilterInputStream) this).in.read();
        if (i8 < 0) {
            throw new EOFException("Early EOF in GZIP header");
        }
        crc32.update(i8);
        if ((i8 & 208) != 0) {
            throw new IOException("Reserved flag bits in GZIP header != 0");
        }
        for (int i9 = 0; i9 < 6; i9++) {
            int i10 = ((FilterInputStream) this).in.read();
            if (i10 < 0) {
                throw new EOFException("Early EOF in GZIP header");
            }
            crc32.update(i10);
        }
        if ((i8 & 4) != 0) {
            for (int i11 = 0; i11 < 2; i11++) {
                int i12 = ((FilterInputStream) this).in.read();
                if (i12 < 0) {
                    throw new EOFException("Early EOF in GZIP header");
                }
                crc32.update(i12);
            }
            if (((FilterInputStream) this).in.read() < 0 || ((FilterInputStream) this).in.read() < 0) {
                throw new EOFException("Early EOF in GZIP header");
            }
            int i13 = ((FilterInputStream) this).in.read();
            int i14 = ((FilterInputStream) this).in.read();
            if (i13 < 0 || i14 < 0) {
                throw new EOFException("Early EOF in GZIP header");
            }
            crc32.update(i13);
            crc32.update(i14);
            int i15 = (i13 << 8) | i14;
            for (int i16 = 0; i16 < i15; i16++) {
                int i17 = ((FilterInputStream) this).in.read();
                if (i17 < 0) {
                    throw new EOFException("Early EOF in GZIP header");
                }
                crc32.update(i17);
            }
        }
        if ((i8 & 8) != 0) {
            while (true) {
                i4 = ((FilterInputStream) this).in.read();
                if (i4 <= 0) {
                    break;
                } else {
                    crc32.update(i4);
                }
            }
            if (i4 < 0) {
                throw new EOFException("Early EOF in GZIP file name");
            }
            crc32.update(i4);
        }
        if ((i8 & 16) != 0) {
            while (true) {
                i3 = ((FilterInputStream) this).in.read();
                if (i3 <= 0) {
                    break;
                } else {
                    crc32.update(i3);
                }
            }
            if (i3 < 0) {
                throw new EOFException("Early EOF in GZIP comment");
            }
            crc32.update(i3);
        }
        if ((i8 & 2) != 0) {
            int i18 = ((FilterInputStream) this).in.read();
            if (i18 < 0) {
                throw new EOFException("Early EOF in GZIP header");
            }
            int i19 = ((FilterInputStream) this).in.read();
            if (i19 < 0) {
                throw new EOFException("Early EOF in GZIP header");
            }
            if (((i18 << 8) | i19) != (((int) crc32.m161596a()) & Settings.DEFAULT_INITIAL_WINDOW_SIZE)) {
                throw new IOException("Header CRC value mismatch");
            }
        }
        this.f183852i = true;
    }

    @Override // net.p414sf.jazzlib.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
    }

    @Override // net.p414sf.jazzlib.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        if (!this.f183852i) {
            m161643c();
        }
        if (this.f183851h) {
            return -1;
        }
        int i5 = super.read(bArr, i3, i4);
        if (i5 > 0) {
            this.f183850g.update(bArr, i3, i5);
        }
        if (this.f183891b.m161649f()) {
            m161642b();
        }
        return i5;
    }
}
