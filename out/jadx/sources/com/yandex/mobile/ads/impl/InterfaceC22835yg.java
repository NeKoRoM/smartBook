package com.yandex.mobile.ads.impl;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yg */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC22835yg {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yg$a */
    /* JADX INFO: loaded from: classes10.dex */
    public interface a {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yg$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class C28400a {

            /* JADX INFO: renamed from: a */
            private final CopyOnWriteArrayList<C28401a> f161420a = new CopyOnWriteArrayList<>();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yg$a$a$a, reason: collision with other inner class name */
            static final class C28401a {

                /* JADX INFO: renamed from: a */
                private final Handler f161421a;

                /* JADX INFO: renamed from: b */
                private final a f161422b;

                /* JADX INFO: renamed from: c */
                private boolean f161423c;

                public C28401a(Handler handler, InterfaceC22431sb interfaceC22431sb) {
                    this.f161421a = handler;
                    this.f161422b = interfaceC22431sb;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public static /* synthetic */ void m143229a(C28401a c28401a, int i3, long j3, long j4) {
                c28401a.f161422b.mo139688b(i3, j3, j4);
            }

            /* JADX INFO: renamed from: a */
            public final void m143231a(final int i3, final long j3, final long j4) {
                for (final C28401a c28401a : this.f161420a) {
                    if (!c28401a.f161423c) {
                        c28401a.f161421a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.yy2
                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC22835yg.a.C28400a.m143229a(c28401a, i3, j3, j4);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: renamed from: a */
            public final void m143232a(Handler handler, InterfaceC22431sb interfaceC22431sb) {
                interfaceC22431sb.getClass();
                m143233a(interfaceC22431sb);
                this.f161420a.add(new C28401a(handler, interfaceC22431sb));
            }

            /* JADX INFO: renamed from: a */
            public final void m143233a(InterfaceC22431sb interfaceC22431sb) {
                for (C28401a c28401a : this.f161420a) {
                    if (c28401a.f161422b == interfaceC22431sb) {
                        c28401a.f161423c = true;
                        this.f161420a.remove(c28401a);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void mo139688b(int i3, long j3, long j4);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    C22527tw mo141238a();

    /* JADX INFO: renamed from: a */
    void mo141239a(Handler handler, InterfaceC22431sb interfaceC22431sb);

    /* JADX INFO: renamed from: a */
    void mo141242a(InterfaceC22431sb interfaceC22431sb);
}
