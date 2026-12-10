package com.bykv.p040vk.openvk.preload.geckox.buffer.p069a;

import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.buffer.a.b */
/* JADX INFO: loaded from: classes8.dex */
final class C5603b implements InterfaceC5601a {

    /* JADX INFO: renamed from: a */
    private RandomAccessFile f62747a;

    /* JADX INFO: renamed from: b */
    private AtomicBoolean f62748b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private File f62749c;

    C5603b(File file) throws IOException {
        this.f62749c = file;
        file.getParentFile().mkdirs();
        try {
            this.f62747a = new RandomAccessFile(file, "rw");
        } catch (Exception e3) {
            CloseableUtils.close(this.f62747a);
            throw new IOException("create raf mSwap failed! path: " + file.getAbsolutePath() + " caused by: " + e3.getMessage(), e3);
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: a */
    public final int mo56023a(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f62748b.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || bArr.length == 0 || i4 <= 0 || i3 < 0 || i3 >= bArr.length) {
            return 0;
        }
        if (i3 + i4 > bArr.length) {
            i4 = bArr.length - i3;
        }
        synchronized (this) {
            this.f62747a.write(bArr, i3, i4);
        }
        return i4;
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: a */
    public final synchronized long mo56024a(long j3) throws IOException {
        int i3;
        if (this.f62748b.get()) {
            throw new IOException("released!");
        }
        i3 = (int) j3;
        if (i3 != j3) {
            throw new IOException("too large:".concat(String.valueOf(j3)));
        }
        return this.f62747a.skipBytes(i3);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: a */
    public final void mo56025a() throws IOException {
        if (this.f62748b.get()) {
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
        int i5;
        if (this.f62748b.get()) {
            throw new IOException("released!");
        }
        if (bArr == null || i4 <= 0 || i3 < 0 || i3 >= bArr.length) {
            return 0;
        }
        if (i3 + i4 > bArr.length) {
            i4 = bArr.length - i3;
        }
        synchronized (this) {
            i5 = this.f62747a.read(bArr, i3, i4);
        }
        return i5;
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: b */
    public final long mo56030b() throws IOException {
        return this.f62747a.length();
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: b */
    public final void mo56031b(long j3) throws IOException {
        if (this.f62748b.get()) {
            throw new IOException("released!");
        }
        if (j3 < 0) {
            j3 = 0;
        }
        this.f62747a.seek(j3);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: c */
    public final long mo56032c() throws IOException {
        if (this.f62748b.get()) {
            throw new IOException("released!");
        }
        return this.f62747a.getFilePointer();
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: d */
    public final int mo56033d() throws IOException {
        byte[] bArr = new byte[1];
        if (mo56028b(bArr) <= 0) {
            return -1;
        }
        return bArr[0];
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: e */
    public final void mo56034e() {
        if (this.f62748b.getAndSet(true)) {
            return;
        }
        CloseableUtils.close(this.f62747a);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a
    /* JADX INFO: renamed from: f */
    public final File mo56035f() {
        return this.f62749c;
    }
}
