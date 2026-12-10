package nl.siegmann.epublib.domain;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes11.dex */
public class ResourceInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: b */
    private final ZipFile f184251b;

    public ResourceInputStream(InputStream inputStream, ZipFile zipFile) {
        super(inputStream);
        this.f184251b = zipFile;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.f184251b.close();
    }
}
