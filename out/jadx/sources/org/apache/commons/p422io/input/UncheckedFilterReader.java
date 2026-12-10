package org.apache.commons.p422io.input;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.function.Consumer;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;
import org.apache.commons.p422io.function.IOFunction;
import org.apache.commons.p422io.function.IORunnable;
import org.apache.commons.p422io.function.IOSupplier;
import org.apache.commons.p422io.function.IOTriFunction;
import org.apache.commons.p422io.function.Uncheck;

/* JADX INFO: loaded from: classes3.dex */
public final class UncheckedFilterReader extends FilterReader {

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedFilterReader, Builder> {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public /* synthetic */ UncheckedFilterReader m162789w() {
            return new UncheckedFilterReader(m162301b().mo162297h(m162311l()));
        }

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public UncheckedFilterReader get() {
            return (UncheckedFilterReader) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.a1
                @Override // org.apache.commons.p422io.function.IOSupplier
                public final Object get() {
                    return this.f185083a.m162789w();
                }
            });
        }
    }

    private UncheckedFilterReader(Reader reader) {
        super(reader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void m162779k() throws IOException {
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void m162780l(int i3) throws IOException {
        super.mark(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ Integer m162781m() {
        return Integer.valueOf(super.read());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ Integer m162782n(char[] cArr) {
        return Integer.valueOf(super.read(cArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Integer m162783p(char[] cArr, int i3, int i4) {
        return Integer.valueOf(super.read(cArr, i3, i4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ Integer m162784q(CharBuffer charBuffer) {
        return Integer.valueOf(super.read(charBuffer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ Boolean m162785r() {
        return Boolean.valueOf(super.ready());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void m162786s() throws IOException {
        super.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ Long m162787t(long j3) {
        return Long.valueOf(super.skip(j3));
    }

    @Override // java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.input.u0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185120a.m162779k();
            }
        });
    }

    @Override // java.io.FilterReader, java.io.Reader
    public void mark(int i3) {
        Uncheck.m162550a(new IOConsumer() { // from class: org.apache.commons.io.input.x0
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                this.f185123b.m162780l(((Integer) obj).intValue());
            }
        }, Integer.valueOf(i3));
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() {
        return ((Integer) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.r0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f185115a.m162781m();
            }
        })).intValue();
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) {
        return ((Integer) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.input.t0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185119a.m162784q((CharBuffer) obj);
            }
        }, charBuffer)).intValue();
    }

    @Override // java.io.Reader
    public int read(char[] cArr) {
        return ((Integer) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.input.v0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185121a.m162782n((char[]) obj);
            }
        }, cArr)).intValue();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i3, int i4) {
        return ((Integer) Uncheck.m162553d(new IOTriFunction() { // from class: org.apache.commons.io.input.s0
            @Override // org.apache.commons.p422io.function.IOTriFunction
            /* JADX INFO: renamed from: a */
            public final Object mo162549a(Object obj, Object obj2, Object obj3) {
                return this.f185116a.m162783p((char[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, cArr, Integer.valueOf(i3), Integer.valueOf(i4))).intValue();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public boolean ready() {
        return ((Boolean) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.w0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f185122a.m162785r();
            }
        })).booleanValue();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public void reset() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.input.y0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185125a.m162786s();
            }
        });
    }

    @Override // java.io.FilterReader, java.io.Reader
    public long skip(long j3) {
        return ((Long) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.input.z0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185127a.m162787t(((Long) obj).longValue());
            }
        }, Long.valueOf(j3))).longValue();
    }
}
