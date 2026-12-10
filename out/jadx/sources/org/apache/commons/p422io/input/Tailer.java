package org.apache.commons.p422io.input;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C14170v8;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.time.Duration;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import org.apache.commons.p422io.IOUtils;
import org.apache.commons.p422io.ThreadUtils;
import org.apache.commons.p422io.build.AbstractOrigin;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.file.PathUtils;
import org.apache.commons.p422io.file.attribute.FileTimes;
import p431r.AbstractC26038b;

/* JADX INFO: loaded from: classes7.dex */
public class Tailer implements Runnable, AutoCloseable {

    /* JADX INFO: renamed from: k */
    private static final Charset f185013k = Charset.defaultCharset();

    /* JADX INFO: renamed from: b */
    private final byte[] f185014b;

    /* JADX INFO: renamed from: c */
    private final Tailable f185015c;

    /* JADX INFO: renamed from: d */
    private final Charset f185016d;

    /* JADX INFO: renamed from: f */
    private final Duration f185017f;

    /* JADX INFO: renamed from: g */
    private final boolean f185018g;

    /* JADX INFO: renamed from: h */
    private final TailerListener f185019h;

    /* JADX INFO: renamed from: i */
    private final boolean f185020i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f185021j;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<Tailer, Builder> {

        /* JADX INFO: renamed from: r */
        private static final Duration f185022r = Duration.ofMillis(1000);

        /* JADX INFO: renamed from: k */
        private Tailable f185023k;

        /* JADX INFO: renamed from: l */
        private TailerListener f185024l;

        /* JADX INFO: renamed from: m */
        private Duration f185025m;

        /* JADX INFO: renamed from: n */
        private boolean f185026n;

        /* JADX INFO: renamed from: o */
        private boolean f185027o;

        /* JADX INFO: renamed from: p */
        private boolean f185028p;

        /* JADX INFO: renamed from: q */
        private ExecutorService f185029q;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Tailer get() {
            Tailer tailer = new Tailer(this.f185023k, m162311l(), this.f185024l, this.f185025m, this.f185026n, this.f185027o, m162309j());
            if (this.f185028p) {
                this.f185029q.submit(tailer);
            }
            return tailer;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.apache.commons.p422io.build.AbstractOriginSupplier
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Builder mo162303f(AbstractOrigin abstractOrigin) {
            m162719w(new TailablePath(abstractOrigin.mo162296g(), new LinkOption[0]));
            return (Builder) super.mo162303f(abstractOrigin);
        }

        /* JADX INFO: renamed from: w */
        public Builder m162719w(Tailable tailable) {
            Objects.requireNonNull(tailable, "tailable");
            this.f185023k = tailable;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class RandomAccessFileBridge implements RandomAccessResourceBridge {

        /* JADX INFO: renamed from: b */
        private final RandomAccessFile f185030b;

        private RandomAccessFileBridge(File file, String str) {
            this.f185030b = new RandomAccessFile(file, str);
        }

        @Override // org.apache.commons.io.input.Tailer.RandomAccessResourceBridge
        /* JADX INFO: renamed from: I1 */
        public long mo162720I1() {
            return this.f185030b.getFilePointer();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f185030b.close();
        }

        @Override // org.apache.commons.io.input.Tailer.RandomAccessResourceBridge
        public int read(byte[] bArr) {
            return this.f185030b.read(bArr);
        }

        @Override // org.apache.commons.io.input.Tailer.RandomAccessResourceBridge
        public void seek(long j3) throws IOException {
            this.f185030b.seek(j3);
        }
    }

    public interface RandomAccessResourceBridge extends Closeable {
        /* JADX INFO: renamed from: I1 */
        long mo162720I1();

        int read(byte[] bArr);

        void seek(long j3);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface Tailable {
        /* JADX INFO: renamed from: a */
        FileTime mo162721a();

        /* JADX INFO: renamed from: b */
        RandomAccessResourceBridge mo162722b(String str);

        /* JADX INFO: renamed from: c */
        boolean mo162723c(FileTime fileTime);

        long size();
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class TailablePath implements Tailable {

        /* JADX INFO: renamed from: a */
        private final Path f185031a;

        /* JADX INFO: renamed from: b */
        private final LinkOption[] f185032b;

        private TailablePath(Path path, LinkOption... linkOptionArr) {
            Objects.requireNonNull(path, "path");
            this.f185031a = AbstractC26038b.m165422a(path);
            this.f185032b = linkOptionArr;
        }

        @Override // org.apache.commons.io.input.Tailer.Tailable
        /* JADX INFO: renamed from: a */
        public FileTime mo162721a() {
            return Files.getLastModifiedTime(this.f185031a, this.f185032b);
        }

        @Override // org.apache.commons.io.input.Tailer.Tailable
        /* JADX INFO: renamed from: b */
        public RandomAccessResourceBridge mo162722b(String str) {
            return new RandomAccessFileBridge(this.f185031a.toFile(), str);
        }

        @Override // org.apache.commons.io.input.Tailer.Tailable
        /* JADX INFO: renamed from: c */
        public boolean mo162723c(FileTime fileTime) {
            return PathUtils.m162391n(this.f185031a, fileTime, this.f185032b);
        }

        @Override // org.apache.commons.io.input.Tailer.Tailable
        public long size() {
            return Files.size(this.f185031a);
        }

        public String toString() {
            return "TailablePath [file=" + this.f185031a + ", linkOptions=" + Arrays.toString(this.f185032b) + C14170v8.i.f104248e;
        }
    }

    private Tailer(Tailable tailable, Charset charset, TailerListener tailerListener, Duration duration, boolean z2, boolean z3, int i3) {
        this.f185021j = true;
        Objects.requireNonNull(tailable, "tailable");
        this.f185015c = tailable;
        Objects.requireNonNull(tailerListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f185019h = tailerListener;
        this.f185017f = duration;
        this.f185018g = z2;
        this.f185014b = IOUtils.m162255e(i3);
        tailerListener.mo162728e(this);
        this.f185020i = z3;
        this.f185016d = charset;
    }

    /* JADX INFO: renamed from: b */
    private long m162715b(RandomAccessResourceBridge randomAccessResourceBridge) throws IOException {
        int i3;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(64);
        try {
            long jMo162720I1 = randomAccessResourceBridge.mo162720I1();
            long jMo162720I2 = jMo162720I1;
            boolean z2 = false;
            while (m162716a() && (i3 = randomAccessResourceBridge.read(this.f185014b)) != -1) {
                for (int i4 = 0; i4 < i3; i4++) {
                    byte b3 = this.f185014b[i4];
                    if (b3 == 10) {
                        this.f185019h.mo162724a(new String(byteArrayOutputStream.toByteArray(), this.f185016d));
                        byteArrayOutputStream.reset();
                        jMo162720I1 = ((long) i4) + jMo162720I2 + 1;
                        z2 = false;
                    } else if (b3 != 13) {
                        if (z2) {
                            this.f185019h.mo162724a(new String(byteArrayOutputStream.toByteArray(), this.f185016d));
                            byteArrayOutputStream.reset();
                            jMo162720I1 = ((long) i4) + jMo162720I2 + 1;
                            z2 = false;
                        }
                        byteArrayOutputStream.write(b3);
                    } else {
                        if (z2) {
                            byteArrayOutputStream.write(13);
                        }
                        z2 = true;
                    }
                }
                jMo162720I2 = randomAccessResourceBridge.mo162720I1();
            }
            randomAccessResourceBridge.seek(jMo162720I1);
            TailerListener tailerListener = this.f185019h;
            if (tailerListener instanceof TailerListenerAdapter) {
                ((TailerListenerAdapter) tailerListener).m162729f();
            }
            byteArrayOutputStream.close();
            return jMo162720I1;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    protected boolean m162716a() {
        return this.f185021j;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f185021j = false;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        RandomAccessResourceBridge randomAccessResourceBridgeMo162722b;
        RandomAccessResourceBridge randomAccessResourceBridgeMo162722b2 = null;
        try {
            try {
                FileTime fileTimeMo162721a = FileTimes.f184751a;
                long jM162715b = 0;
                while (m162716a() && randomAccessResourceBridgeMo162722b2 == null) {
                    try {
                        randomAccessResourceBridgeMo162722b2 = this.f185015c.mo162722b("r");
                    } catch (FileNotFoundException unused) {
                        this.f185019h.mo162726c();
                    }
                    if (randomAccessResourceBridgeMo162722b2 == null) {
                        ThreadUtils.m162288b(this.f185017f);
                    } else {
                        jM162715b = this.f185018g ? this.f185015c.size() : 0L;
                        fileTimeMo162721a = this.f185015c.mo162721a();
                        randomAccessResourceBridgeMo162722b2.seek(jM162715b);
                    }
                }
                while (m162716a()) {
                    boolean zMo162723c = this.f185015c.mo162723c(fileTimeMo162721a);
                    long size = this.f185015c.size();
                    if (size < jM162715b) {
                        this.f185019h.mo162727d();
                        try {
                            randomAccessResourceBridgeMo162722b = this.f185015c.mo162722b("r");
                            try {
                                try {
                                    m162715b(randomAccessResourceBridgeMo162722b2);
                                } catch (Throwable th) {
                                    th = th;
                                    if (randomAccessResourceBridgeMo162722b2 != null) {
                                        try {
                                            randomAccessResourceBridgeMo162722b2.close();
                                        } catch (Throwable th2) {
                                            try {
                                                th.addSuppressed(th2);
                                            } catch (FileNotFoundException unused2) {
                                                randomAccessResourceBridgeMo162722b2 = randomAccessResourceBridgeMo162722b;
                                                this.f185019h.mo162726c();
                                                ThreadUtils.m162288b(this.f185017f);
                                            }
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException e3) {
                                this.f185019h.mo162725b(e3);
                            }
                            if (randomAccessResourceBridgeMo162722b2 != null) {
                                try {
                                    try {
                                        randomAccessResourceBridgeMo162722b2.close();
                                    } catch (FileNotFoundException unused3) {
                                        jM162715b = 0;
                                        randomAccessResourceBridgeMo162722b2 = randomAccessResourceBridgeMo162722b;
                                        this.f185019h.mo162726c();
                                        ThreadUtils.m162288b(this.f185017f);
                                    }
                                } catch (InterruptedException e4) {
                                    e = e4;
                                    randomAccessResourceBridgeMo162722b2 = randomAccessResourceBridgeMo162722b;
                                    Thread.currentThread().interrupt();
                                    this.f185019h.mo162725b(e);
                                    try {
                                        IOUtils.m162258h(randomAccessResourceBridgeMo162722b2);
                                    } catch (IOException e5) {
                                        e = e5;
                                        this.f185019h.mo162725b(e);
                                    }
                                    close();
                                } catch (Exception e6) {
                                    e = e6;
                                    randomAccessResourceBridgeMo162722b2 = randomAccessResourceBridgeMo162722b;
                                    this.f185019h.mo162725b(e);
                                    try {
                                        IOUtils.m162258h(randomAccessResourceBridgeMo162722b2);
                                    } catch (IOException e7) {
                                        e = e7;
                                        this.f185019h.mo162725b(e);
                                    }
                                    close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    randomAccessResourceBridgeMo162722b2 = randomAccessResourceBridgeMo162722b;
                                    try {
                                        IOUtils.m162258h(randomAccessResourceBridgeMo162722b2);
                                    } catch (IOException e8) {
                                        this.f185019h.mo162725b(e8);
                                    }
                                    close();
                                    throw th;
                                }
                            }
                            jM162715b = 0;
                            randomAccessResourceBridgeMo162722b2 = randomAccessResourceBridgeMo162722b;
                        } catch (Throwable th4) {
                            th = th4;
                            randomAccessResourceBridgeMo162722b = randomAccessResourceBridgeMo162722b2;
                        }
                    } else {
                        if (size > jM162715b) {
                            jM162715b = m162715b(randomAccessResourceBridgeMo162722b2);
                            fileTimeMo162721a = this.f185015c.mo162721a();
                        } else if (zMo162723c) {
                            randomAccessResourceBridgeMo162722b2.seek(0L);
                            jM162715b = m162715b(randomAccessResourceBridgeMo162722b2);
                            fileTimeMo162721a = this.f185015c.mo162721a();
                        }
                        if (this.f185020i && randomAccessResourceBridgeMo162722b2 != null) {
                            randomAccessResourceBridgeMo162722b2.close();
                        }
                        ThreadUtils.m162288b(this.f185017f);
                        if (m162716a() && this.f185020i) {
                            randomAccessResourceBridgeMo162722b2 = this.f185015c.mo162722b("r");
                            randomAccessResourceBridgeMo162722b2.seek(jM162715b);
                        }
                    }
                }
                try {
                    IOUtils.m162258h(randomAccessResourceBridgeMo162722b2);
                } catch (IOException e9) {
                    e = e9;
                    this.f185019h.mo162725b(e);
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (InterruptedException e10) {
            e = e10;
        } catch (Exception e11) {
            e = e11;
        }
        close();
    }
}
