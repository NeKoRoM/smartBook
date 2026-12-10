package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.function.Supplier;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.file.PathUtils;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes2.dex */
public class DeferredFileOutputStream extends ThresholdingOutputStream {

    /* JADX INFO: renamed from: i */
    private ByteArrayOutputStream f185180i;

    /* JADX INFO: renamed from: j */
    private OutputStream f185181j;

    /* JADX INFO: renamed from: k */
    private Path f185182k;

    /* JADX INFO: renamed from: l */
    private final String f185183l;

    /* JADX INFO: renamed from: m */
    private final String f185184m;

    /* JADX INFO: renamed from: n */
    private final Path f185185n;

    /* JADX INFO: renamed from: o */
    private boolean f185186o;

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder extends AbstractStreamBuilder<DeferredFileOutputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private int f185187k;

        /* JADX INFO: renamed from: l */
        private Path f185188l;

        /* JADX INFO: renamed from: m */
        private String f185189m;

        /* JADX INFO: renamed from: n */
        private String f185190n;

        /* JADX INFO: renamed from: o */
        private Path f185191o;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public DeferredFileOutputStream get() {
            return new DeferredFileOutputStream(this.f185187k, this.f185188l, this.f185189m, this.f185190n, this.f185191o, m162309j());
        }
    }

    private DeferredFileOutputStream(int i3, Path path, String str, String str2, Path path2, int i4) {
        super(i3);
        this.f185182k = m162898i(path, null);
        this.f185183l = str;
        this.f185184m = str2;
        this.f185185n = m162898i(path2, new Supplier() { // from class: org.apache.commons.io.output.d
            @Override // java.util.function.Supplier
            public final Object get() {
                return PathUtils.m162389l();
            }
        });
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(m162897h(i4));
        this.f185180i = byteArrayOutputStream;
        this.f185181j = byteArrayOutputStream;
    }

    /* JADX INFO: renamed from: h */
    private static int m162897h(int i3) {
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalArgumentException("Initial buffer size must be at least 0.");
    }

    /* JADX INFO: renamed from: i */
    private static Path m162898i(Path path, Supplier supplier) {
        if (path != null) {
            return path;
        }
        if (supplier == null) {
            return null;
        }
        return AbstractC26038b.m165422a(supplier.get());
    }

    @Override // org.apache.commons.p422io.output.ThresholdingOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.f185186o = true;
    }

    @Override // org.apache.commons.p422io.output.ThresholdingOutputStream
    /* JADX INFO: renamed from: d */
    protected OutputStream mo162899d() {
        return this.f185181j;
    }

    @Override // org.apache.commons.p422io.output.ThresholdingOutputStream
    /* JADX INFO: renamed from: g */
    protected void mo162900g() throws IOException {
        String str = this.f185183l;
        if (str != null) {
            this.f185182k = Files.createTempFile(this.f185185n, str, this.f185184m, new FileAttribute[0]);
        }
        PathUtils.m162381d(this.f185182k, null, PathUtils.f184741e);
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(this.f185182k, new OpenOption[0]);
        try {
            this.f185180i.m162894h(outputStreamNewOutputStream);
            this.f185181j = outputStreamNewOutputStream;
            this.f185180i = null;
        } catch (IOException e3) {
            outputStreamNewOutputStream.close();
            throw e3;
        }
    }
}
