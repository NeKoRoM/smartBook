package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;

/* JADX INFO: loaded from: classes8.dex */
public class ObservableInputStream extends ProxyInputStream {

    /* JADX INFO: renamed from: b */
    private final List f184962b;

    /* JADX INFO: loaded from: classes12.dex */
    public static abstract class Observer {
        /* JADX INFO: renamed from: a */
        public void mo162675a() {
        }

        /* JADX INFO: renamed from: b */
        public void mo162653b(int i3) {
        }

        /* JADX INFO: renamed from: c */
        public void mo162654c(byte[] bArr, int i3, int i4) {
        }

        /* JADX INFO: renamed from: d */
        public void m162676d(IOException iOException) throws IOException {
            throw iOException;
        }

        /* JADX INFO: renamed from: e */
        public void m162677e() {
        }
    }

    private ObservableInputStream(InputStream inputStream, List list) {
        super(inputStream);
        this.f184962b = list;
    }

    public ObservableInputStream(InputStream inputStream, Observer... observerArr) {
        this(inputStream, Arrays.asList(observerArr));
    }

    /* JADX INFO: renamed from: h */
    private void m162665h(IOConsumer iOConsumer) {
        AbstractC25560t.m162602c(iOConsumer, this.f184962b);
    }

    /* JADX INFO: renamed from: r */
    private void m162669r(byte[] bArr, int i3, int i4, IOException iOException) throws IOException {
        if (iOException != null) {
            m162673p(iOException);
            throw iOException;
        }
        if (i4 == -1) {
            m162674q();
        } else if (i4 > 0) {
            m162672n(bArr, i3, i4);
        }
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
            e = null;
        } catch (IOException e3) {
            e = e3;
        }
        if (e == null) {
            m162670l();
        } else {
            m162673p(e);
        }
    }

    /* JADX INFO: renamed from: l */
    protected void m162670l() {
        m162665h(new IOConsumer() { // from class: org.apache.commons.io.input.n
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                ((ObservableInputStream.Observer) obj).mo162675a();
            }
        });
    }

    /* JADX INFO: renamed from: m */
    protected void m162671m(final int i3) {
        m162665h(new IOConsumer() { // from class: org.apache.commons.io.input.l
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                ((ObservableInputStream.Observer) obj).mo162653b(i3);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    protected void m162672n(final byte[] bArr, final int i3, final int i4) {
        m162665h(new IOConsumer() { // from class: org.apache.commons.io.input.o
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                ((ObservableInputStream.Observer) obj).mo162654c(bArr, i3, i4);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    protected void m162673p(final IOException iOException) {
        m162665h(new IOConsumer() { // from class: org.apache.commons.io.input.p
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((ObservableInputStream.Observer) obj).m162676d(iOException);
            }
        });
    }

    /* JADX INFO: renamed from: q */
    protected void m162674q() {
        m162665h(new IOConsumer() { // from class: org.apache.commons.io.input.m
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                ((ObservableInputStream.Observer) obj).m162677e();
            }
        });
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i3;
        try {
            i3 = super.read();
            e = null;
        } catch (IOException e3) {
            e = e3;
            i3 = 0;
        }
        if (e != null) {
            m162673p(e);
            throw e;
        }
        if (i3 == -1) {
            m162674q();
        } else {
            m162671m(i3);
        }
        return i3;
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i3;
        try {
            i3 = super.read(bArr);
            e = null;
        } catch (IOException e3) {
            e = e3;
            i3 = 0;
        }
        m162669r(bArr, 0, i3, e);
        return i3;
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5;
        try {
            i5 = super.read(bArr, i3, i4);
            e = null;
        } catch (IOException e3) {
            e = e3;
            i5 = 0;
        }
        m162669r(bArr, i3, i5, e);
        return i5;
    }
}
