package com.bykv.p040vk.openvk.preload.p054a.p056b;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k;
import com.bykv.p040vk.openvk.preload.p054a.C5558l;
import com.bykv.p040vk.openvk.preload.p054a.C5559m;
import com.bykv.p040vk.openvk.preload.p054a.C5561o;
import com.bykv.p040vk.openvk.preload.p054a.C5564r;
import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5529n;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5550d;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.k */
/* JADX INFO: loaded from: classes9.dex */
public final class C5542k {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.k$a */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a extends Writer {

        /* JADX INFO: renamed from: a */
        private final Appendable f62537a;

        /* JADX INFO: renamed from: b */
        private final C28254a f62538b = new C28254a();

        /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes14.dex */
        static class C28254a implements CharSequence {

            /* JADX INFO: renamed from: a */
            char[] f62539a;

            C28254a() {
            }

            @Override // java.lang.CharSequence
            public final char charAt(int i3) {
                return this.f62539a[i3];
            }

            @Override // java.lang.CharSequence
            public final int length() {
                return this.f62539a.length;
            }

            @Override // java.lang.CharSequence
            public final CharSequence subSequence(int i3, int i4) {
                return new String(this.f62539a, i3, i4 - i3);
            }
        }

        a(Appendable appendable) {
            this.f62537a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
        }

        @Override // java.io.Writer
        public final void write(int i3) throws IOException {
            this.f62537a.append((char) i3);
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i3, int i4) throws IOException {
            C28254a c28254a = this.f62538b;
            c28254a.f62539a = cArr;
            this.f62537a.append(c28254a, i3, i4 + i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5557k m55902a(C5547a c5547a) throws C5561o {
        boolean z2;
        try {
            try {
                c5547a.mo55804f();
                z2 = false;
                try {
                    return C5529n.f62412X.mo55774a(c5547a);
                } catch (EOFException e3) {
                    e = e3;
                    if (z2) {
                        return C5559m.f62637a;
                    }
                    throw new C5564r(e);
                }
            } catch (EOFException e4) {
                e = e4;
                z2 = true;
            }
        } catch (C5550d e5) {
            throw new C5564r(e5);
        } catch (IOException e6) {
            throw new C5558l(e6);
        } catch (NumberFormatException e7) {
            throw new C5564r(e7);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Writer m55903a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    /* JADX INFO: renamed from: a */
    public static void m55904a(AbstractC5557k abstractC5557k, C5549c c5549c) throws IOException {
        C5529n.f62412X.mo55775a(c5549c, abstractC5557k);
    }
}
