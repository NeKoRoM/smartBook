package org.apache.commons.p422io.output;

import com.json.C14170v8;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Objects;
import org.apache.commons.p422io.Charsets;
import org.apache.commons.p422io.FileUtils;
import org.apache.commons.p422io.build.AbstractOrigin;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes7.dex */
public class LockableFileWriter extends Writer {

    /* JADX INFO: renamed from: b */
    private final Writer f185196b;

    /* JADX INFO: renamed from: c */
    private final File f185197c;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<LockableFileWriter, Builder> {

        /* JADX INFO: renamed from: k */
        private boolean f185198k;

        /* JADX INFO: renamed from: l */
        private AbstractOrigin f185199l;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public LockableFileWriter get() {
            return new LockableFileWriter(m162301b().mo162293d(), m162311l(), this.f185198k, this.f185199l.mo162293d().toString());
        }
    }

    public LockableFileWriter(File file, Charset charset, boolean z2, String str) throws IOException {
        Objects.requireNonNull(file, C14170v8.h.f104164b);
        File absoluteFile = file.getAbsoluteFile();
        if (absoluteFile.getParentFile() != null) {
            FileUtils.m162208g(absoluteFile.getParentFile());
        }
        if (absoluteFile.isDirectory()) {
            throw new IOException("File specified is a directory");
        }
        File file2 = new File(str == null ? FileUtils.m162209h() : str);
        FileUtils.m162208g(file2);
        m162925c(file2);
        this.f185197c = new File(file2, absoluteFile.getName() + ".lck");
        m162923a();
        this.f185196b = m162924b(absoluteFile, charset, z2);
    }

    /* JADX INFO: renamed from: a */
    private void m162923a() {
        synchronized (LockableFileWriter.class) {
            try {
                if (!this.f185197c.createNewFile()) {
                    throw new IOException("Can't write file, lock " + this.f185197c.getAbsolutePath() + " exists");
                }
                this.f185197c.deleteOnExit();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private Writer m162924b(File file, Charset charset, boolean z2) {
        boolean zExists = file.exists();
        try {
            return new OutputStreamWriter(new FileOutputStream(file.getAbsolutePath(), z2), Charsets.m162179a(charset));
        } catch (IOException | RuntimeException e3) {
            FileUtils.m162206e(this.f185197c);
            if (!zExists) {
                FileUtils.m162206e(file);
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m162925c(File file) throws IOException {
        if (!file.exists()) {
            throw new IOException("Could not find lockDir: " + file.getAbsolutePath());
        }
        if (file.canWrite()) {
            return;
        }
        throw new IOException("Could not write to lockDir: " + file.getAbsolutePath());
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f185196b.close();
        } finally {
            FileUtils.m162205d(this.f185197c);
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.f185196b.flush();
    }

    @Override // java.io.Writer
    public void write(int i3) throws IOException {
        this.f185196b.write(i3);
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        this.f185196b.write(str);
    }

    @Override // java.io.Writer
    public void write(String str, int i3, int i4) throws IOException {
        this.f185196b.write(str, i3, i4);
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        this.f185196b.write(cArr);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        this.f185196b.write(cArr, i3, i4);
    }
}
