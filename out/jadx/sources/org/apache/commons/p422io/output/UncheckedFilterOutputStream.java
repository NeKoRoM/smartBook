package org.apache.commons.p422io.output;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.function.Consumer;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;
import org.apache.commons.p422io.function.IORunnable;
import org.apache.commons.p422io.function.IOTriConsumer;
import org.apache.commons.p422io.function.Uncheck;

/* JADX INFO: loaded from: classes12.dex */
public final class UncheckedFilterOutputStream extends FilterOutputStream {

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedFilterOutputStream, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public UncheckedFilterOutputStream get() {
            return new UncheckedFilterOutputStream(m162314o());
        }
    }

    private UncheckedFilterOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m162947g() throws IOException {
        super.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m162948h() throws IOException {
        super.flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m162949i(byte[] bArr) throws IOException {
        super.write(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void m162950j(byte[] bArr, int i3, int i4) throws IOException {
        super.write(bArr, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void m162951k(int i3) throws IOException {
        super.write(i3);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.output.b0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185232a.m162947g();
            }
        });
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() {
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.output.a0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() throws IOException {
                this.f185231a.m162948h();
            }
        });
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i3) {
        Uncheck.m162550a(new IOConsumer() { // from class: org.apache.commons.io.output.x
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                this.f185262b.m162951k(((Integer) obj).intValue());
            }
        }, Integer.valueOf(i3));
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        Uncheck.m162550a(new IOConsumer() { // from class: org.apache.commons.io.output.y
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                this.f185263b.m162949i((byte[]) obj);
            }
        }, bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) {
        Uncheck.m162551b(new IOTriConsumer() { // from class: org.apache.commons.io.output.z
            @Override // org.apache.commons.p422io.function.IOTriConsumer
            /* JADX INFO: renamed from: a */
            public final void mo162548a(Object obj, Object obj2, Object obj3) throws IOException {
                this.f185264a.m162950j((byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        }, bArr, Integer.valueOf(i3), Integer.valueOf(i4));
    }
}
