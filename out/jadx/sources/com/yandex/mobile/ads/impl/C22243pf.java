package com.yandex.mobile.ads.impl;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pf */
/* JADX INFO: loaded from: classes8.dex */
public final class C22243pf {

    /* JADX INFO: renamed from: a */
    private final File f156700a;

    /* JADX INFO: renamed from: b */
    private final File f156701b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pf$a */
    private static final class a extends OutputStream {

        /* JADX INFO: renamed from: b */
        private final FileOutputStream f156702b;

        /* JADX INFO: renamed from: c */
        private boolean f156703c = false;

        public a(File file) throws FileNotFoundException {
            this.f156702b = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f156703c) {
                return;
            }
            this.f156703c = true;
            this.f156702b.flush();
            try {
                this.f156702b.getFD().sync();
            } catch (IOException e3) {
                oo0.m139504b("AtomicFile", "Failed to sync file descriptor:", e3);
            }
            this.f156702b.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() throws IOException {
            this.f156702b.flush();
        }

        @Override // java.io.OutputStream
        public final void write(int i3) throws IOException {
            this.f156702b.write(i3);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            this.f156702b.write(bArr);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i3, int i4) throws IOException {
            this.f156702b.write(bArr, i3, i4);
        }
    }

    public C22243pf(File file) {
        this.f156700a = file;
        this.f156701b = new File(file.getPath() + ".bak");
    }

    /* JADX INFO: renamed from: a */
    public final void m139782a() {
        this.f156700a.delete();
        this.f156701b.delete();
    }

    /* JADX INFO: renamed from: a */
    public final void m139783a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.close();
        this.f156701b.delete();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m139784b() {
        return this.f156700a.exists() || this.f156701b.exists();
    }

    /* JADX INFO: renamed from: c */
    public final FileInputStream m139785c() throws FileNotFoundException {
        if (this.f156701b.exists()) {
            this.f156700a.delete();
            this.f156701b.renameTo(this.f156700a);
        }
        return new FileInputStream(this.f156700a);
    }

    /* JADX INFO: renamed from: d */
    public final OutputStream m139786d() throws IOException {
        if (this.f156700a.exists()) {
            if (this.f156701b.exists()) {
                this.f156700a.delete();
            } else if (!this.f156700a.renameTo(this.f156701b)) {
                oo0.m139506d("AtomicFile", "Couldn't rename file " + this.f156700a + " to backup file " + this.f156701b);
            }
        }
        try {
            return new a(this.f156700a);
        } catch (FileNotFoundException e3) {
            File parentFile = this.f156700a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f156700a, e3);
            }
            try {
                return new a(this.f156700a);
            } catch (FileNotFoundException e4) {
                throw new IOException("Couldn't create " + this.f156700a, e4);
            }
        }
    }
}
