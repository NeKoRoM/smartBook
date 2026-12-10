package org.apache.commons.p422io.input;

import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes.dex */
public class ReadAheadInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: q */
    private static final ThreadLocal f184971q = ThreadLocal.withInitial(new Supplier() { // from class: org.apache.commons.io.input.u
        @Override // java.util.function.Supplier
        public final Object get() {
            return ReadAheadInputStream.m162694j();
        }
    });

    /* JADX INFO: renamed from: b */
    private final ReentrantLock f184972b;

    /* JADX INFO: renamed from: c */
    private ByteBuffer f184973c;

    /* JADX INFO: renamed from: d */
    private ByteBuffer f184974d;

    /* JADX INFO: renamed from: f */
    private boolean f184975f;

    /* JADX INFO: renamed from: g */
    private boolean f184976g;

    /* JADX INFO: renamed from: h */
    private boolean f184977h;

    /* JADX INFO: renamed from: i */
    private Throwable f184978i;

    /* JADX INFO: renamed from: j */
    private boolean f184979j;

    /* JADX INFO: renamed from: k */
    private boolean f184980k;

    /* JADX INFO: renamed from: l */
    private boolean f184981l;

    /* JADX INFO: renamed from: m */
    private final AtomicBoolean f184982m;

    /* JADX INFO: renamed from: n */
    private final ExecutorService f184983n;

    /* JADX INFO: renamed from: o */
    private final boolean f184984o;

    /* JADX INFO: renamed from: p */
    private final Condition f184985p;

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<ReadAheadInputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private ExecutorService f184986k;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public ReadAheadInputStream get() {
            InputStream inputStreamM162312m = m162312m();
            int iM162309j = m162309j();
            ExecutorService executorServiceM162696l = this.f184986k;
            if (executorServiceM162696l == null) {
                executorServiceM162696l = ReadAheadInputStream.m162696l();
            }
            return new ReadAheadInputStream(inputStreamM162312m, iM162309j, executorServiceM162696l, this.f184986k == null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ReadAheadInputStream(InputStream inputStream, int i3, ExecutorService executorService, boolean z2) {
        super(inputStream);
        Objects.requireNonNull(inputStream, "inputStream");
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f184972b = reentrantLock;
        this.f184982m = new AtomicBoolean(false);
        this.f184985p = reentrantLock.newCondition();
        if (i3 <= 0) {
            throw new IllegalArgumentException("bufferSizeInBytes should be greater than 0, but the value is " + i3);
        }
        Objects.requireNonNull(executorService, "executorService");
        this.f184983n = executorService;
        this.f184984o = z2;
        this.f184973c = ByteBuffer.allocate(i3);
        this.f184974d = ByteBuffer.allocate(i3);
        this.f184973c.flip();
        this.f184974d.flip();
    }

    /* JADX INFO: renamed from: e */
    private void m162690e() throws IOException {
        if (this.f184977h) {
            Throwable th = this.f184978i;
            if (!(th instanceof IOException)) {
                throw new IOException(this.f184978i);
            }
            throw ((IOException) th);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m162691g() {
        this.f184972b.lock();
        boolean z2 = false;
        try {
            this.f184981l = false;
            if (this.f184979j && !this.f184980k) {
                z2 = true;
            }
            this.f184972b.unlock();
            if (z2) {
                try {
                    super.close();
                } catch (IOException unused) {
                }
            }
        } catch (Throwable th) {
            this.f184972b.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m162692h() {
        return (this.f184973c.hasRemaining() || this.f184974d.hasRemaining() || !this.f184975f) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m162693i(byte[] bArr) {
        this.f184972b.lock();
        try {
            if (this.f184979j) {
                this.f184976g = false;
                this.f184972b.unlock();
                return;
            }
            this.f184981l = true;
            this.f184972b.unlock();
            int length = bArr.length;
            int i3 = 0;
            int i4 = 0;
            do {
                try {
                    i4 = ((FilterInputStream) this).in.read(bArr, i3, length);
                    if (i4 > 0) {
                        i3 += i4;
                        length -= i4;
                        if (length <= 0) {
                            break;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    try {
                        if (th instanceof Error) {
                            throw th;
                        }
                        this.f184972b.lock();
                        try {
                            this.f184974d.limit(i3);
                            if (i4 < 0 || (th instanceof EOFException)) {
                                this.f184975f = true;
                            } else {
                                this.f184977h = true;
                                this.f184978i = th;
                            }
                            this.f184976g = false;
                            m162698n();
                        } catch (Throwable th2) {
                            this.f184972b.unlock();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        this.f184972b.lock();
                        try {
                            this.f184974d.limit(i3);
                            if (i4 < 0 || (th instanceof EOFException)) {
                                this.f184975f = true;
                            } else {
                                this.f184977h = true;
                                this.f184978i = th;
                            }
                            this.f184976g = false;
                            m162698n();
                            this.f184972b.unlock();
                            m162691g();
                            throw th3;
                        } catch (Throwable th4) {
                            this.f184972b.unlock();
                            throw th4;
                        }
                    }
                }
            } while (!this.f184982m.get());
            this.f184972b.lock();
            try {
                this.f184974d.limit(i3);
                if (i4 < 0) {
                    this.f184975f = true;
                }
                this.f184976g = false;
                m162698n();
                this.f184972b.unlock();
                m162691g();
            } catch (Throwable th5) {
                this.f184972b.unlock();
                throw th5;
            }
        } catch (Throwable th6) {
            this.f184972b.unlock();
            throw th6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ byte[] m162694j() {
        return new byte[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static Thread m162695k(Runnable runnable) {
        Thread thread = new Thread(runnable, "commons-io-read-ahead");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static ExecutorService m162696l() {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: org.apache.commons.io.input.v
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ReadAheadInputStream.m162695k(runnable);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    private void m162697m() {
        this.f184972b.lock();
        try {
            final byte[] bArrArray = this.f184974d.array();
            if (!this.f184975f && !this.f184976g) {
                m162690e();
                this.f184974d.position(0);
                this.f184974d.flip();
                this.f184976g = true;
                this.f184972b.unlock();
                this.f184983n.execute(new Runnable() { // from class: org.apache.commons.io.input.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f185117b.m162693i(bArrArray);
                    }
                });
                return;
            }
            this.f184972b.unlock();
        } catch (Throwable th) {
            this.f184972b.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m162698n() {
        this.f184972b.lock();
        try {
            this.f184985p.signalAll();
        } finally {
            this.f184972b.unlock();
        }
    }

    /* JADX INFO: renamed from: p */
    private long m162699p(long j3) throws IOException {
        m162701r();
        if (m162692h()) {
            return 0L;
        }
        if (available() >= j3) {
            int iRemaining = ((int) j3) - this.f184973c.remaining();
            this.f184973c.position(0);
            this.f184973c.flip();
            ByteBuffer byteBuffer = this.f184974d;
            byteBuffer.position(iRemaining + byteBuffer.position());
            m162700q();
            m162697m();
            return j3;
        }
        long jAvailable = available();
        this.f184973c.position(0);
        this.f184973c.flip();
        this.f184974d.position(0);
        this.f184974d.flip();
        long jSkip = ((FilterInputStream) this).in.skip(j3 - jAvailable);
        m162697m();
        return jAvailable + jSkip;
    }

    /* JADX INFO: renamed from: q */
    private void m162700q() {
        ByteBuffer byteBuffer = this.f184973c;
        this.f184973c = this.f184974d;
        this.f184974d = byteBuffer;
    }

    /* JADX INFO: renamed from: r */
    private void m162701r() throws IOException {
        this.f184972b.lock();
        try {
            try {
                this.f184982m.set(true);
                while (this.f184976g) {
                    this.f184985p.await();
                }
                try {
                    this.f184982m.set(false);
                    this.f184972b.unlock();
                    m162690e();
                } catch (Throwable th) {
                    this.f184972b.unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.f184982m.set(false);
                    throw th2;
                } finally {
                    this.f184972b.unlock();
                }
            }
        } catch (InterruptedException e3) {
            InterruptedIOException interruptedIOException = new InterruptedIOException(e3.getMessage());
            interruptedIOException.initCause(e3);
            throw interruptedIOException;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        this.f184972b.lock();
        try {
            return (int) Math.min(2147483647L, ((long) this.f184973c.remaining()) + ((long) this.f184974d.remaining()));
        } finally {
            this.f184972b.unlock();
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x003c */
    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() throws IOException {
        this.f184972b.lock();
        try {
            if (this.f184979j) {
                this.f184972b.unlock();
                return;
            }
            boolean z2 = true;
            this.f184979j = true;
            if (this.f184981l) {
                z2 = false;
            } else {
                this.f184980k = true;
            }
            this.f184972b.unlock();
            if (this.f184984o) {
                try {
                    this.f184983n.shutdownNow();
                    this.f184983n.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS);
                    if (z2) {
                        super.close();
                    }
                } catch (InterruptedException e3) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException(e3.getMessage());
                    interruptedIOException.initCause(e3);
                    throw interruptedIOException;
                }
            }
        } catch (Throwable th) {
            this.f184972b.unlock();
            throw th;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (this.f184973c.hasRemaining()) {
            return this.f184973c.get() & 255;
        }
        byte[] bArr = (byte[]) f184971q.get();
        bArr[0] = 0;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        if (i3 < 0 || i4 < 0 || i4 > bArr.length - i3) {
            throw new IndexOutOfBoundsException();
        }
        if (i4 == 0) {
            return 0;
        }
        if (!this.f184973c.hasRemaining()) {
            this.f184972b.lock();
            try {
                m162701r();
                if (!this.f184974d.hasRemaining()) {
                    m162697m();
                    m162701r();
                    if (m162692h()) {
                        this.f184972b.unlock();
                        return -1;
                    }
                }
                m162700q();
                m162697m();
                this.f184972b.unlock();
            } catch (Throwable th) {
                this.f184972b.unlock();
                throw th;
            }
        }
        int iMin = Math.min(i4, this.f184973c.remaining());
        this.f184973c.get(bArr, i3, iMin);
        return iMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) {
        if (j3 <= 0) {
            return 0L;
        }
        if (j3 <= this.f184973c.remaining()) {
            ByteBuffer byteBuffer = this.f184973c;
            byteBuffer.position(((int) j3) + byteBuffer.position());
            return j3;
        }
        this.f184972b.lock();
        try {
            return m162699p(j3);
        } finally {
            this.f184972b.unlock();
        }
    }
}
