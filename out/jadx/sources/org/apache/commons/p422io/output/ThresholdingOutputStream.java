package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;
import org.apache.commons.p422io.function.IOFunction;

/* JADX INFO: loaded from: classes.dex */
public class ThresholdingOutputStream extends OutputStream {

    /* JADX INFO: renamed from: h */
    private static final IOFunction f185212h = new IOFunction() { // from class: org.apache.commons.io.output.t
        @Override // org.apache.commons.p422io.function.IOFunction
        public final Object apply(Object obj) {
            return ThresholdingOutputStream.m162936e((ThresholdingOutputStream) obj);
        }
    };

    /* JADX INFO: renamed from: b */
    private final int f185213b;

    /* JADX INFO: renamed from: c */
    private final IOConsumer f185214c;

    /* JADX INFO: renamed from: d */
    private final IOFunction f185215d;

    /* JADX INFO: renamed from: f */
    private long f185216f;

    /* JADX INFO: renamed from: g */
    private boolean f185217g;

    public ThresholdingOutputStream(int i3) {
        this(i3, AbstractC25560t.m162607h(), f185212h);
    }

    public ThresholdingOutputStream(int i3, IOConsumer iOConsumer, IOFunction iOFunction) {
        this.f185213b = i3;
        this.f185214c = iOConsumer == null ? AbstractC25560t.m162607h() : iOConsumer;
        this.f185215d = iOFunction == null ? f185212h : iOFunction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ OutputStream m162936e(ThresholdingOutputStream thresholdingOutputStream) {
        return NullOutputStream.f185201b;
    }

    /* JADX INFO: renamed from: b */
    protected void m162937b(int i3) {
        if (this.f185217g || this.f185216f + ((long) i3) <= this.f185213b) {
            return;
        }
        this.f185217g = true;
        mo162900g();
    }

    /* JADX INFO: renamed from: c */
    protected OutputStream m162938c() {
        return (OutputStream) this.f185215d.apply(this);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
        } catch (IOException unused) {
        }
        mo162899d().close();
    }

    /* JADX INFO: renamed from: d */
    protected OutputStream mo162899d() {
        return m162938c();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        mo162899d().flush();
    }

    /* JADX INFO: renamed from: g */
    protected void mo162900g() {
        this.f185214c.accept(this);
    }

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        m162937b(1);
        mo162899d().write(i3);
        this.f185216f++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        m162937b(bArr.length);
        mo162899d().write(bArr);
        this.f185216f += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        m162937b(i4);
        mo162899d().write(bArr, i3, i4);
        this.f185216f += (long) i4;
    }
}
