package org.apache.commons.p422io.input;

import java.io.BufferedReader;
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

/* JADX INFO: loaded from: classes9.dex */
public final class UncheckedBufferedReader extends BufferedReader {

    /* JADX INFO: loaded from: classes2.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedBufferedReader, Builder> {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public /* synthetic */ UncheckedBufferedReader m162751w() {
            return new UncheckedBufferedReader(m162301b().mo162297h(m162311l()), m162309j());
        }

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public UncheckedBufferedReader get() {
            return (UncheckedBufferedReader) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.i0
                @Override // org.apache.commons.p422io.function.IOSupplier
                public final Object get() {
                    return this.f185099a.m162751w();
                }
            });
        }
    }

    private UncheckedBufferedReader(Reader reader, int i3) {
        super(reader, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void m162740l() throws IOException {
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void m162741m(int i3) throws IOException {
        super.mark(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ Integer m162742n() {
        return Integer.valueOf(super.read());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ Integer m162743p(char[] cArr) {
        return Integer.valueOf(super.read(cArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ Integer m162744q(char[] cArr, int i3, int i4) {
        return Integer.valueOf(super.read(cArr, i3, i4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ Integer m162745r(CharBuffer charBuffer) {
        return Integer.valueOf(super.read(charBuffer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ String m162746s() {
        return super.readLine();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ Boolean m162747t() {
        return Boolean.valueOf(super.ready());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void m162748u() throws IOException {
        super.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Long m162749v(long j3) {
        return Long.valueOf(super.skip(j3));
    }

    @Override // java.io.BufferedReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.input.h0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185098a.m162740l();
            }
        });
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public void mark(int i3) {
        Uncheck.m162550a(new IOConsumer() { // from class: org.apache.commons.io.input.z
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                this.f185126b.m162741m(((Integer) obj).intValue());
            }
        }, Integer.valueOf(i3));
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public int read() {
        return ((Integer) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.e0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f185093a.m162742n();
            }
        })).intValue();
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) {
        return ((Integer) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.input.b0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185084a.m162745r((CharBuffer) obj);
            }
        }, charBuffer)).intValue();
    }

    @Override // java.io.Reader
    public int read(char[] cArr) {
        return ((Integer) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.input.y
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185124a.m162743p((char[]) obj);
            }
        }, cArr)).intValue();
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public int read(char[] cArr, int i3, int i4) {
        return ((Integer) Uncheck.m162553d(new IOTriFunction() { // from class: org.apache.commons.io.input.c0
            @Override // org.apache.commons.p422io.function.IOTriFunction
            /* JADX INFO: renamed from: a */
            public final Object mo162549a(Object obj, Object obj2, Object obj3) {
                return this.f185091a.m162744q((char[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, cArr, Integer.valueOf(i3), Integer.valueOf(i4))).intValue();
    }

    @Override // java.io.BufferedReader
    public String readLine() {
        return (String) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.a0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f185082a.m162746s();
            }
        });
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public boolean ready() {
        return ((Boolean) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.input.g0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return this.f185097a.m162747t();
            }
        })).booleanValue();
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public void reset() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.input.f0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185096a.m162748u();
            }
        });
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public long skip(long j3) {
        return ((Long) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.input.d0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185092a.m162749v(((Long) obj).longValue());
            }
        }, Long.valueOf(j3))).longValue();
    }
}
