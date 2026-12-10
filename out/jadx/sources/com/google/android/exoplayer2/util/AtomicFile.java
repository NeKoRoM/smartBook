package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class AtomicFile {

    /* JADX INFO: renamed from: a */
    private final File f80421a;

    /* JADX INFO: renamed from: b */
    private final File f80422b;

    /* JADX INFO: loaded from: classes.dex */
    private static final class AtomicFileOutputStream extends OutputStream {

        /* JADX INFO: renamed from: b */
        private final FileOutputStream f80423b;

        /* JADX INFO: renamed from: c */
        private boolean f80424c = false;

        public AtomicFileOutputStream(File file) {
            this.f80423b = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f80424c) {
                return;
            }
            this.f80424c = true;
            flush();
            try {
                this.f80423b.getFD().sync();
            } catch (IOException e3) {
                Log.m73743j("AtomicFile", "Failed to sync file descriptor:", e3);
            }
            this.f80423b.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f80423b.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i3) throws IOException {
            this.f80423b.write(i3);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f80423b.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i3, int i4) throws IOException {
            this.f80423b.write(bArr, i3, i4);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m73592e() {
        if (this.f80422b.exists()) {
            this.f80421a.delete();
            this.f80422b.renameTo(this.f80421a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m73593a() {
        this.f80421a.delete();
        this.f80422b.delete();
    }

    /* JADX INFO: renamed from: b */
    public void m73594b(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f80422b.delete();
    }

    /* JADX INFO: renamed from: c */
    public boolean m73595c() {
        return this.f80421a.exists() || this.f80422b.exists();
    }

    /* JADX INFO: renamed from: d */
    public InputStream m73596d() {
        m73592e();
        return new FileInputStream(this.f80421a);
    }

    /* JADX INFO: renamed from: f */
    public OutputStream m73597f() throws IOException {
        if (this.f80421a.exists()) {
            if (this.f80422b.exists()) {
                this.f80421a.delete();
            } else if (!this.f80421a.renameTo(this.f80422b)) {
                Log.m73742i("AtomicFile", "Couldn't rename file " + this.f80421a + " to backup file " + this.f80422b);
            }
        }
        try {
            return new AtomicFileOutputStream(this.f80421a);
        } catch (FileNotFoundException e3) {
            File parentFile = this.f80421a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f80421a, e3);
            }
            try {
                return new AtomicFileOutputStream(this.f80421a);
            } catch (FileNotFoundException e4) {
                throw new IOException("Couldn't create " + this.f80421a, e4);
            }
        }
    }
}
