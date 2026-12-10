package org.apache.commons.p422io.input;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes9.dex */
public class AutoCloseInputStream extends ProxyInputStream {

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder extends AbstractStreamBuilder<AutoCloseInputStream, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public AutoCloseInputStream get() {
            return new AutoCloseInputStream(m162312m());
        }
    }

    public AutoCloseInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream
    /* JADX INFO: renamed from: a */
    protected void mo162618a(int i3) throws IOException {
        if (i3 == -1) {
            close();
        }
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ((FilterInputStream) this).in.close();
        ((FilterInputStream) this).in = ClosedInputStream.f184928b;
    }

    protected void finalize() throws Throwable {
        close();
        super.finalize();
    }
}
