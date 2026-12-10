package com.bykv.p040vk.openvk.preload.geckox.buffer.p069a;

import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.buffer.a.c */
/* JADX INFO: loaded from: classes10.dex */
final class C5604c implements InterfaceC5601a {

    /* JADX INFO: renamed from: a */
    private long f62750a;

    /* JADX INFO: renamed from: b */
    private long f62751b;

    /* JADX INFO: renamed from: c */
    private RandomAccessFile f62752c;

    /* JADX INFO: renamed from: d */
    private AtomicBoolean f62753d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    private File f62754e;

    C5604c(long j3, File file) throws IOException {
        this.f62750a = j3;
        this.f62754e = file;
        file.getParentFile().mkdirs();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.f62752c = randomAccessFile;
            randomAccessFile.setLength(j3);
        } catch (Exception e3) {
            CloseableUtils.close(this.f62752c);
            throw new IOException("create raf swap failed! path: " + file.getAbsolutePath() + " caused by: " + e3.getMessage(), e3);
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: a */
    public final int mo56023a(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f62753d.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || bArr.length == 0 || i4 <= 0 || i3 < 0 || i3 >= bArr.length) {
            return 0;
        }
        if (i3 + i4 > bArr.length) {
            i4 = bArr.length - i3;
        }
        synchronized (this) {
            try {
                long j3 = this.f62751b;
                long j4 = this.f62750a;
                if (j3 == j4) {
                    return 0;
                }
                if (((long) i4) + j3 > j4) {
                    i4 = (int) (j4 - j3);
                }
                this.f62752c.write(bArr, i3, i4);
                this.f62751b += (long) i4;
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: a */
    public final synchronized long mo56024a(long j3) throws IOException {
        int iSkipBytes;
        if (this.f62753d.get()) {
            throw new IOException("released!");
        }
        int i3 = (int) j3;
        if (i3 != j3) {
            throw new IOException("too large:".concat(String.valueOf(j3)));
        }
        iSkipBytes = this.f62752c.skipBytes(i3);
        this.f62751b = this.f62752c.getFilePointer();
        return iSkipBytes;
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: a */
    public final void mo56025a() throws IOException {
        if (this.f62753d.get()) {
            throw new IOException("released!");
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: a */
    public final void mo56026a(int i3) throws IOException {
        mo56027a(new byte[]{(byte) i3});
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: a */
    public final void mo56027a(byte[] bArr) throws IOException {
        mo56023a(bArr, 0, bArr.length);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: b */
    public final int mo56028b(byte[] bArr) throws IOException {
        return mo56029b(bArr, 0, bArr.length);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: b */
    public final int mo56029b(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f62753d.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || i4 <= 0 || i3 < 0 || i3 >= bArr.length) {
            return 0;
        }
        if (i3 + i4 > bArr.length) {
            i4 = bArr.length - i3;
        }
        synchronized (this) {
            try {
                long j3 = this.f62751b;
                long j4 = this.f62750a;
                if (j3 == j4) {
                    return -1;
                }
                if (((long) i4) + j3 > j4) {
                    i4 = (int) (j4 - j3);
                }
                int i5 = this.f62752c.read(bArr, i3, i4);
                if (i5 == -1) {
                    return -1;
                }
                this.f62751b += (long) i5;
                return i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: b */
    public final long mo56030b() {
        return this.f62750a;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e A[PHI: r0
      0x000e: PHI (r0v5 long) = (r0v2 long), (r0v3 long) binds: [B:5:0x000c, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: b */
    public final void mo56031b(long j3) throws IOException {
        if (this.f62753d.get()) {
            throw new IOException("released!");
        }
        long j4 = 0;
        if (j3 < 0) {
            j3 = j4;
        } else {
            j4 = this.f62750a;
            if (j3 > j4) {
                j3 = j4;
            }
        }
        this.f62751b = j3;
        this.f62752c.seek(j3);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: c */
    public final long mo56032c() throws IOException {
        if (this.f62753d.get()) {
            throw new IOException("released!");
        }
        return this.f62751b;
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: d */
    public final int mo56033d() throws IOException {
        byte[] bArr = new byte[1];
        if (mo56028b(bArr) == 0) {
            return -1;
        }
        return bArr[0];
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: e */
    public final void mo56034e() {
        if (this.f62753d.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.f62752c);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: f */
    public final File mo56035f() {
        return this.f62754e;
    }
}
