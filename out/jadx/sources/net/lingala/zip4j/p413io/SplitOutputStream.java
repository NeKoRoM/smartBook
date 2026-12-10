package net.lingala.zip4j.p413io;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes13.dex */
public class SplitOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    private RandomAccessFile f183615b;

    /* JADX INFO: renamed from: c */
    private long f183616c;

    /* JADX INFO: renamed from: d */
    private File f183617d;

    /* JADX INFO: renamed from: f */
    private File f183618f;

    /* JADX INFO: renamed from: g */
    private int f183619g;

    /* JADX INFO: renamed from: h */
    private long f183620h;

    public SplitOutputStream(File file) {
        this(file, -1L);
    }

    public SplitOutputStream(File file, long j3) throws ZipException {
        if (j3 >= 0 && j3 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
            throw new ZipException("split length less than minimum allowed split length of 65536 Bytes");
        }
        this.f183615b = new RandomAccessFile(file, "rw");
        this.f183616c = j3;
        this.f183618f = file;
        this.f183617d = file;
        this.f183619g = 0;
        this.f183620h = 0L;
    }

    /* JADX INFO: renamed from: e */
    private void m161266e() throws IOException {
        File file;
        try {
            String strM161580w = Zip4jUtil.m161580w(this.f183618f.getName());
            String absolutePath = this.f183617d.getAbsolutePath();
            if (this.f183619g < 9) {
                file = new File(this.f183618f.getParent() + System.getProperty("file.separator") + strM161580w + ".z0" + (this.f183619g + 1));
            } else {
                file = new File(this.f183618f.getParent() + System.getProperty("file.separator") + strM161580w + ".z" + (this.f183619g + 1));
            }
            this.f183615b.close();
            if (file.exists()) {
                throw new IOException("split file: " + file.getName() + " already exists in the current directory, cannot rename this file");
            }
            if (!this.f183617d.renameTo(file)) {
                throw new IOException("cannot rename newly created split file");
            }
            this.f183617d = new File(absolutePath);
            this.f183615b = new RandomAccessFile(this.f183617d, "rw");
            this.f183619g++;
        } catch (ZipException e3) {
            throw new IOException(e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public int m161267a() {
        return this.f183619g;
    }

    /* JADX INFO: renamed from: b */
    public long m161268b() {
        return this.f183615b.getFilePointer();
    }

    /* JADX INFO: renamed from: c */
    public long m161269c() {
        return this.f183616c;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        RandomAccessFile randomAccessFile = this.f183615b;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m161270d() {
        return this.f183616c != -1;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    public void seek(long j3) throws IOException {
        this.f183615b.seek(j3);
    }

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        write(new byte[]{(byte) i3}, 0, 1);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 <= 0) {
            return;
        }
        long j3 = this.f183616c;
        if (j3 == -1) {
            this.f183615b.write(bArr, i3, i4);
            this.f183620h += (long) i4;
            return;
        }
        if (j3 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
            throw new IOException("split length less than minimum allowed split length of 65536 Bytes");
        }
        long j4 = this.f183620h;
        if (j4 >= j3) {
            m161266e();
            this.f183615b.write(bArr, i3, i4);
            this.f183620h = i4;
            return;
        }
        long j5 = i4;
        if (j4 + j5 <= j3) {
            this.f183615b.write(bArr, i3, i4);
            this.f183620h += j5;
            return;
        }
        this.f183615b.write(bArr, i3, (int) (j3 - j4));
        m161266e();
        RandomAccessFile randomAccessFile = this.f183615b;
        long j6 = this.f183616c;
        long j7 = this.f183620h;
        randomAccessFile.write(bArr, i3 + ((int) (j6 - j7)), (int) (j5 - (j6 - j7)));
        this.f183620h = j5 - (this.f183616c - this.f183620h);
    }
}
