package org.apache.commons.p422io.input;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.function.IOFunction;
import org.apache.commons.p422io.function.IORunnable;
import org.apache.commons.p422io.function.IOSupplier;
import org.apache.commons.p422io.function.IOTriFunction;
import org.apache.commons.p422io.function.Uncheck;

/* JADX INFO: loaded from: classes11.dex */
public final class UncheckedFilterInputStream extends FilterInputStream {

    /* JADX INFO: loaded from: classes12.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedFilterInputStream, Builder> {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public /* synthetic */ UncheckedFilterInputStream m162768w() {
            return new UncheckedFilterInputStream(m162312m());
        }

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public UncheckedFilterInputStream get() {
            return (UncheckedFilterInputStream) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.q0
                @Override // org.apache.commons.p422io.function.IOSupplier
                public final Object get() {
                    return this.f185114a.m162768w();
                }
            });
        }
    }

    private UncheckedFilterInputStream(InputStream inputStream) {
        super(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ Integer m162760i() {
        return Integer.valueOf(super.available());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void m162761j() throws IOException {
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public /* synthetic */ Integer m162762k() {
        return Integer.valueOf(super.read());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ Integer m162763l(byte[] bArr) {
        return Integer.valueOf(super.read(bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ Integer m162764m(byte[] bArr, int i3, int i4) {
        return Integer.valueOf(super.read(bArr, i3, i4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void m162765n() throws IOException {
        super.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Long m162766p(long j3) {
        return Long.valueOf(super.skip(j3));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return ((Integer) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.n0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f185106a.m162760i();
            }
        })).intValue();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.input.m0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185105a.m162761j();
            }
        });
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        return ((Integer) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.j0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f185101a.m162762k();
            }
        })).intValue();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return ((Integer) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.input.p0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185112a.m162763l((byte[]) obj);
            }
        }, bArr)).intValue();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        return ((Integer) Uncheck.m162553d(new IOTriFunction() { // from class: org.apache.commons.io.input.l0
            @Override // org.apache.commons.p422io.function.IOTriFunction
            /* JADX INFO: renamed from: a */
            public final Object mo162549a(Object obj, Object obj2, Object obj3) {
                return this.f185104a.m162764m((byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, bArr, Integer.valueOf(i3), Integer.valueOf(i4))).intValue();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.input.k0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185102a.m162765n();
            }
        });
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) {
        return ((Long) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.input.o0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185110a.m162766p(((Long) obj).longValue());
            }
        }, Long.valueOf(j3))).longValue();
    }
}
