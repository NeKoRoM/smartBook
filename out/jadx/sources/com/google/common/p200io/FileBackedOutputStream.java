package com.google.common.p200io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class FileBackedOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    private final int f87840b;

    /* JADX INFO: renamed from: c */
    private final boolean f87841c;

    /* JADX INFO: renamed from: d */
    private final File f87842d;

    /* JADX INFO: renamed from: f */
    private OutputStream f87843f;

    /* JADX INFO: renamed from: g */
    private MemoryOutput f87844g;

    /* JADX INFO: renamed from: h */
    private File f87845h;

    /* JADX INFO: renamed from: com.google.common.io.FileBackedOutputStream$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class C113541 extends ByteSource {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ FileBackedOutputStream f87846a;

        @Override // com.google.common.p200io.ByteSource
        /* JADX INFO: renamed from: a */
        public InputStream mo81520a() {
            return this.f87846a.m81545b();
        }

        protected void finalize() {
            try {
                this.f87846a.m81547c();
            } catch (Throwable th) {
                th.printStackTrace(System.err);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.io.FileBackedOutputStream$2 */
    /* JADX INFO: loaded from: classes5.dex */
    class C113552 extends ByteSource {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ FileBackedOutputStream f87847a;

        @Override // com.google.common.p200io.ByteSource
        /* JADX INFO: renamed from: a */
        public InputStream mo81520a() {
            return this.f87847a.m81545b();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static class MemoryOutput extends ByteArrayOutputStream {
        private MemoryOutput() {
        }

        /* synthetic */ MemoryOutput(C113541 c113541) {
            this();
        }

        /* JADX INFO: renamed from: a */
        byte[] m81548a() {
            return ((ByteArrayOutputStream) this).buf;
        }

        int getCount() {
            return ((ByteArrayOutputStream) this).count;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized InputStream m81545b() {
        if (this.f87845h != null) {
            return new FileInputStream(this.f87845h);
        }
        Objects.requireNonNull(this.f87844g);
        return new ByteArrayInputStream(this.f87844g.m81548a(), 0, this.f87844g.getCount());
    }

    /* JADX INFO: renamed from: d */
    private void m81546d(int i3) throws IOException {
        MemoryOutput memoryOutput = this.f87844g;
        if (memoryOutput == null || memoryOutput.getCount() + i3 <= this.f87840b) {
            return;
        }
        File fileCreateTempFile = File.createTempFile("FileBackedOutputStream", null, this.f87842d);
        if (this.f87841c) {
            fileCreateTempFile.deleteOnExit();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(this.f87844g.m81548a(), 0, this.f87844g.getCount());
            fileOutputStream.flush();
            this.f87843f = fileOutputStream;
            this.f87845h = fileCreateTempFile;
            this.f87844g = null;
        } catch (IOException e3) {
            fileCreateTempFile.delete();
            throw e3;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m81547c() {
        C113541 c113541 = null;
        try {
            try {
                close();
                MemoryOutput memoryOutput = this.f87844g;
                if (memoryOutput == null) {
                    this.f87844g = new MemoryOutput(c113541);
                } else {
                    memoryOutput.reset();
                }
                this.f87843f = this.f87844g;
                File file = this.f87845h;
                if (file != null) {
                    this.f87845h = null;
                    if (!file.delete()) {
                        String strValueOf = String.valueOf(file);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
                        sb.append("Could not delete: ");
                        sb.append(strValueOf);
                        throw new IOException(sb.toString());
                    }
                }
            } catch (Throwable th) {
                if (this.f87844g == null) {
                    this.f87844g = new MemoryOutput(c113541);
                } else {
                    this.f87844g.reset();
                }
                this.f87843f = this.f87844g;
                File file2 = this.f87845h;
                if (file2 != null) {
                    this.f87845h = null;
                    if (!file2.delete()) {
                        String strValueOf2 = String.valueOf(file2);
                        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 18);
                        sb2.append("Could not delete: ");
                        sb2.append(strValueOf2);
                        throw new IOException(sb2.toString());
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f87843f.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public synchronized void flush() {
        this.f87843f.flush();
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i3) {
        m81546d(1);
        this.f87843f.write(i3);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i3, int i4) {
        m81546d(i4);
        this.f87843f.write(bArr, i3, i4);
    }
}
