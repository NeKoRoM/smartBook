package com.mbridge.msdk.tracker.network;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.g */
/* JADX INFO: loaded from: classes14.dex */
public final class C17151g implements InterfaceC17182x {

    /* JADX INFO: renamed from: a */
    private final Executor f125569a;

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.g$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final AbstractC17179u f125572a;

        /* JADX INFO: renamed from: b */
        private final C17181w f125573b;

        /* JADX INFO: renamed from: c */
        private final Runnable f125574c;

        public a(AbstractC17179u abstractC17179u, C17181w c17181w, Runnable runnable) {
            this.f125572a = abstractC17179u;
            this.f125573b = c17181w;
            this.f125574c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f125572a.m114780n()) {
                this.f125572a.m114767c("canceled-at-delivery");
                return;
            }
            C17181w c17181w = this.f125573b;
            AbstractC17144ad abstractC17144ad = c17181w.f125706c;
            if (abstractC17144ad == null) {
                this.f125572a.mo113926a(c17181w.f125704a);
            } else {
                this.f125572a.m114764b(abstractC17144ad);
            }
            if (!this.f125573b.f125707d) {
                this.f125572a.m114767c("done");
            }
            Runnable runnable = this.f125574c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public C17151g(final Handler handler) {
        this.f125569a = new Executor() { // from class: com.mbridge.msdk.tracker.network.g.1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public C17151g(Executor executor) {
        this.f125569a = executor;
    }

    @Override // com.mbridge.msdk.tracker.network.InterfaceC17182x
    /* JADX INFO: renamed from: a */
    public final void mo114670a(AbstractC17179u<?> abstractC17179u, AbstractC17144ad abstractC17144ad) {
        this.f125569a.execute(new a(abstractC17179u, C17181w.m114806a(abstractC17144ad), null));
    }

    @Override // com.mbridge.msdk.tracker.network.InterfaceC17182x
    /* JADX INFO: renamed from: a */
    public final void mo114671a(AbstractC17179u<?> abstractC17179u, C17181w<?> c17181w) {
        abstractC17179u.m114789w();
        this.f125569a.execute(new a(abstractC17179u, c17181w, null));
    }
}
