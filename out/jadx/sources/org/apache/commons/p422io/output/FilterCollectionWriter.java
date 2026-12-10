package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;

/* JADX INFO: loaded from: classes11.dex */
public class FilterCollectionWriter extends Writer {

    /* JADX INFO: renamed from: b */
    protected final Collection f185195b;

    /* JADX INFO: renamed from: j */
    private FilterCollectionWriter m162913j(IOConsumer iOConsumer) {
        AbstractC25560t.m162603d(iOConsumer, m162922t());
        return this;
    }

    /* JADX INFO: renamed from: t */
    private Stream m162922t() {
        return this.f185195b.stream().filter(new Predicate() { // from class: org.apache.commons.io.output.i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AbstractC25679f.m162986a((Writer) obj);
            }
        });
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(final char c3) {
        return m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.g
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).append(c3);
            }
        });
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(final CharSequence charSequence) {
        return m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.l
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).append(charSequence);
            }
        });
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(final CharSequence charSequence, final int i3, final int i4) {
        return m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.h
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).append(charSequence, i3, i4);
            }
        });
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.j
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).close();
            }
        });
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.o
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).flush();
            }
        });
    }

    @Override // java.io.Writer
    public void write(final int i3) {
        m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.q
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).write(i3);
            }
        });
    }

    @Override // java.io.Writer
    public void write(final String str) {
        m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.k
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).write(str);
            }
        });
    }

    @Override // java.io.Writer
    public void write(final String str, final int i3, final int i4) {
        m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.p
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).write(str, i3, i4);
            }
        });
    }

    @Override // java.io.Writer
    public void write(final char[] cArr) {
        m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.m
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).write(cArr);
            }
        });
    }

    @Override // java.io.Writer
    public void write(final char[] cArr, final int i3, final int i4) {
        m162913j(new IOConsumer() { // from class: org.apache.commons.io.output.n
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                ((Writer) obj).write(cArr, i3, i4);
            }
        });
    }
}
