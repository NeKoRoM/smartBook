package org.apache.commons.p422io.output;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.function.Consumer;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;
import org.apache.commons.p422io.function.IOFunction;
import org.apache.commons.p422io.function.IORunnable;
import org.apache.commons.p422io.function.IOTriConsumer;
import org.apache.commons.p422io.function.IOTriFunction;
import org.apache.commons.p422io.function.Uncheck;

/* JADX INFO: loaded from: classes8.dex */
public final class UncheckedFilterWriter extends FilterWriter {

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedFilterWriter, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public UncheckedFilterWriter get() {
            return new UncheckedFilterWriter(m162316q());
        }
    }

    private UncheckedFilterWriter(Writer writer) {
        super(writer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ Writer m162963l(char c3) {
        return super.append(c3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ Writer m162964m(CharSequence charSequence) {
        return super.append(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ Writer m162965n(CharSequence charSequence, int i3, int i4) {
        return super.append(charSequence, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void m162966p() throws IOException {
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ void m162967q() throws IOException {
        super.flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ void m162968r(char[] cArr) {
        super.write(cArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void m162969s(char[] cArr, int i3, int i4) throws IOException {
        super.write(cArr, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m162970t(int i3) throws IOException {
        super.write(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void m162971u(String str) {
        super.write(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void m162972v(String str, int i3, int i4) throws IOException {
        super.write(str, i3, i4);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c3) {
        return (Writer) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.output.d0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185234a.m162963l(((Character) obj).charValue());
            }
        }, Character.valueOf(c3));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        return (Writer) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.output.c0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return this.f185233a.m162964m((CharSequence) obj);
            }
        }, charSequence);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i3, int i4) {
        return (Writer) Uncheck.m162553d(new IOTriFunction() { // from class: org.apache.commons.io.output.h0
            @Override // org.apache.commons.p422io.function.IOTriFunction
            /* JADX INFO: renamed from: a */
            public final Object mo162549a(Object obj, Object obj2, Object obj3) {
                return this.f185242a.m162965n((CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, charSequence, Integer.valueOf(i3), Integer.valueOf(i4));
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.output.i0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185243a.m162966p();
            }
        });
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Flushable
    public void flush() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.output.g0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185238a.m162967q();
            }
        });
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i3) {
        Uncheck.m162550a(new IOConsumer() { // from class: org.apache.commons.io.output.l0
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                this.f185248b.m162970t(((Integer) obj).intValue());
            }
        }, Integer.valueOf(i3));
    }

    @Override // java.io.Writer
    public void write(String str) {
        Uncheck.m162550a(new IOConsumer() { // from class: org.apache.commons.io.output.k0
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                this.f185246b.m162971u((String) obj);
            }
        }, str);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i3, int i4) {
        Uncheck.m162551b(new IOTriConsumer() { // from class: org.apache.commons.io.output.e0
            @Override // org.apache.commons.p422io.function.IOTriConsumer
            /* JADX INFO: renamed from: a */
            public final void mo162548a(Object obj, Object obj2, Object obj3) throws IOException {
                this.f185235a.m162972v((String) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, str, Integer.valueOf(i3), Integer.valueOf(i4));
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        Uncheck.m162550a(new IOConsumer() { // from class: org.apache.commons.io.output.j0
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) {
                this.f185244b.m162968r((char[]) obj);
            }
        }, cArr);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i3, int i4) {
        Uncheck.m162551b(new IOTriConsumer() { // from class: org.apache.commons.io.output.f0
            @Override // org.apache.commons.p422io.function.IOTriConsumer
            /* JADX INFO: renamed from: a */
            public final void mo162548a(Object obj, Object obj2, Object obj3) throws IOException {
                this.f185236a.m162969s((char[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, cArr, Integer.valueOf(i3), Integer.valueOf(i4));
    }
}
