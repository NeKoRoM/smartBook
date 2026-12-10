package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w */
/* JADX INFO: loaded from: classes9.dex */
public class C21089w {

    /* JADX INFO: renamed from: c */
    public static final long f149096c = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: a */
    private long f149097a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20191Nm f149098b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f149099a;

        a(C21089w c21089w, c cVar) {
            this.f149099a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f149099a.mo130036a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private boolean f149100a = false;

        /* JADX INFO: renamed from: b */
        @NonNull
        private final c f149101b;

        /* JADX INFO: renamed from: c */
        @NonNull
        private final C21089w f149102c;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$b$a */
        /* JADX INFO: loaded from: classes11.dex */
        class a implements c {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Runnable f149103a;

            a(Runnable runnable) {
                this.f149103a = runnable;
            }

            @Override // com.yandex.metrica.impl.p356ob.C21089w.c
            /* JADX INFO: renamed from: a */
            public void mo130036a() {
                b.this.f149100a = true;
                this.f149103a.run();
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$b$b, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes2.dex */
        class RunnableC28392b implements Runnable {
            RunnableC28392b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f149101b.mo130036a();
            }
        }

        @VisibleForTesting
        b(@NonNull Runnable runnable, @NonNull C21089w c21089w) {
            this.f149101b = new a(runnable);
            this.f149102c = c21089w;
        }

        /* JADX INFO: renamed from: a */
        public void m133302a(long j3, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
            if (!this.f149100a) {
                this.f149102c.m133299a(j3, interfaceExecutorC21005sn, this.f149101b);
            } else {
                ((C20978rn) interfaceExecutorC21005sn).execute(new RunnableC28392b());
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$c */
    /* JADX INFO: loaded from: classes12.dex */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo130036a();
    }

    public C21089w() {
        this(new C20191Nm());
    }

    @VisibleForTesting
    C21089w(@NonNull C20191Nm c20191Nm) {
        this.f149098b = c20191Nm;
    }

    /* JADX INFO: renamed from: a */
    public void m133298a() {
        this.f149098b.getClass();
        this.f149097a = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public void m133299a(long j3, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull c cVar) {
        this.f149098b.getClass();
        C20978rn c20978rn = (C20978rn) interfaceExecutorC21005sn;
        c20978rn.m132898a(new a(this, cVar), Math.max(j3 - (System.currentTimeMillis() - this.f149097a), 0L));
    }
}
