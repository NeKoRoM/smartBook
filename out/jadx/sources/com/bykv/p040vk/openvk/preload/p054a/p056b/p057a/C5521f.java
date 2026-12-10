package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k;
import com.bykv.p040vk.openvk.preload.p054a.C5555i;
import com.bykv.p040vk.openvk.preload.p054a.C5559m;
import com.bykv.p040vk.openvk.preload.p054a.C5560n;
import com.bykv.p040vk.openvk.preload.p054a.C5562p;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C5521f extends C5549c {

    /* JADX INFO: renamed from: f */
    private static final Writer f62343f = new Writer() { // from class: com.bykv.vk.openvk.preload.a.b.a.f.1
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i3, int i4) {
            throw new AssertionError();
        }
    };

    /* JADX INFO: renamed from: g */
    private static final C5562p f62344g = new C5562p("closed");

    /* JADX INFO: renamed from: a */
    public final List<AbstractC5557k> f62345a;

    /* JADX INFO: renamed from: b */
    public AbstractC5557k f62346b;

    /* JADX INFO: renamed from: h */
    private String f62347h;

    public C5521f() {
        super(f62343f);
        this.f62345a = new ArrayList();
        this.f62346b = C5559m.f62637a;
    }

    /* JADX INFO: renamed from: a */
    private void m55815a(AbstractC5557k abstractC5557k) {
        if (this.f62347h != null) {
            if (!(abstractC5557k instanceof C5559m) || this.f62586e) {
                ((C5560n) m55816f()).m55966a(this.f62347h, abstractC5557k);
            }
            this.f62347h = null;
            return;
        }
        if (this.f62345a.isEmpty()) {
            this.f62346b = abstractC5557k;
            return;
        }
        AbstractC5557k abstractC5557kM55816f = m55816f();
        if (!(abstractC5557kM55816f instanceof C5555i)) {
            throw new IllegalStateException();
        }
        ((C5555i) abstractC5557kM55816f).m55958a(abstractC5557k);
    }

    /* JADX INFO: renamed from: f */
    private AbstractC5557k m55816f() {
        List<AbstractC5557k> list = this.f62345a;
        return list.get(list.size() - 1);
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: a */
    public final C5549c mo55817a() throws IOException {
        C5555i c5555i = new C5555i();
        m55815a(c5555i);
        this.f62345a.add(c5555i);
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: a */
    public final C5549c mo55818a(long j3) throws IOException {
        m55815a(new C5562p(Long.valueOf(j3)));
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: a */
    public final C5549c mo55819a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo55827e();
        }
        m55815a(new C5562p(bool));
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: a */
    public final C5549c mo55820a(Number number) throws IOException {
        if (number == null) {
            return mo55827e();
        }
        if (!this.f62584c) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: ".concat(String.valueOf(number)));
            }
        }
        m55815a(new C5562p(number));
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: a */
    public final C5549c mo55821a(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f62345a.isEmpty() || this.f62347h != null) {
            throw new IllegalStateException();
        }
        if (!(m55816f() instanceof C5560n)) {
            throw new IllegalStateException();
        }
        this.f62347h = str;
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: a */
    public final C5549c mo55822a(boolean z2) throws IOException {
        m55815a(new C5562p(Boolean.valueOf(z2)));
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: b */
    public final C5549c mo55823b() throws IOException {
        if (this.f62345a.isEmpty() || this.f62347h != null) {
            throw new IllegalStateException();
        }
        if (!(m55816f() instanceof C5555i)) {
            throw new IllegalStateException();
        }
        List<AbstractC5557k> list = this.f62345a;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: b */
    public final C5549c mo55824b(String str) throws IOException {
        if (str == null) {
            return mo55827e();
        }
        m55815a(new C5562p(str));
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: c */
    public final C5549c mo55825c() throws IOException {
        C5560n c5560n = new C5560n();
        m55815a(c5560n);
        this.f62345a.add(c5560n);
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.f62345a.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f62345a.add(f62344g);
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: d */
    public final C5549c mo55826d() throws IOException {
        if (this.f62345a.isEmpty() || this.f62347h != null) {
            throw new IllegalStateException();
        }
        if (!(m55816f() instanceof C5560n)) {
            throw new IllegalStateException();
        }
        List<AbstractC5557k> list = this.f62345a;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c
    /* JADX INFO: renamed from: e */
    public final C5549c mo55827e() throws IOException {
        m55815a(C5559m.f62637a);
        return this;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c, java.io.Flushable
    public final void flush() throws IOException {
    }
}
