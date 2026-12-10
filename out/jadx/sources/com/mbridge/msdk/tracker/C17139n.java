package com.mbridge.msdk.tracker;

import android.util.Log;
import com.mbridge.msdk.tracker.network.AbstractC17144ad;
import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.C17151g;
import com.mbridge.msdk.tracker.network.C17180v;
import com.mbridge.msdk.tracker.network.C17181w;
import com.mbridge.msdk.tracker.network.toolbox.C17166b;
import com.mbridge.msdk.tracker.network.toolbox.C17178n;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.n */
/* JADX INFO: loaded from: classes3.dex */
final class C17139n {

    /* JADX INFO: renamed from: a */
    private InterfaceC17187q f125534a;

    /* JADX INFO: renamed from: b */
    private final int f125535b;

    /* JADX INFO: renamed from: c */
    private final C17185o f125536c;

    /* JADX INFO: renamed from: d */
    private final AbstractC17192v f125537d;

    /* JADX INFO: renamed from: e */
    private final int f125538e;

    /* JADX INFO: renamed from: f */
    private C17180v f125539f;

    /* JADX INFO: renamed from: g */
    private final Executor f125540g;

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.n$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class a implements C17181w.a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC17187q f125542a;

        /* JADX INFO: renamed from: b */
        private final C17189s f125543b;

        public a(InterfaceC17187q interfaceC17187q, C17189s c17189s) {
            this.f125542a = interfaceC17187q;
            this.f125543b = c17189s;
        }

        @Override // com.mbridge.msdk.tracker.network.C17181w.a
        /* JADX INFO: renamed from: a */
        public final void mo113925a(AbstractC17144ad abstractC17144ad) {
            if (C17195y.m114874b(this.f125542a)) {
                try {
                    this.f125542a.mo114812a(this.f125543b, 0, abstractC17144ad.getMessage());
                } catch (Exception e3) {
                    if (C17126a.f125474a) {
                        Log.e("TrackManager", "onErrorResponse error", e3);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.tracker.n$b */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class b implements C17181w.b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC17187q f125544a;

        /* JADX INFO: renamed from: b */
        private final C17189s f125545b;

        public b(InterfaceC17187q interfaceC17187q, C17189s c17189s) {
            this.f125544a = interfaceC17187q;
            this.f125545b = c17189s;
        }

        @Override // com.mbridge.msdk.tracker.network.C17181w.b
        /* JADX INFO: renamed from: a */
        public final void mo114652a(Object obj) {
            if (C17195y.m114874b(this.f125544a)) {
                try {
                    this.f125544a.mo114811a(this.f125545b);
                } catch (Exception e3) {
                    if (C17126a.f125474a) {
                        Log.e("TrackManager", "onResponse error", e3);
                    }
                }
            }
        }
    }

    public C17139n(int i3, C17185o c17185o, AbstractC17192v abstractC17192v, int i4) {
        this.f125535b = i3;
        this.f125536c = c17185o;
        this.f125537d = abstractC17192v;
        this.f125538e = i4;
        this.f125540g = new ThreadPoolExecutor(i3, i3, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.tracker.n.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "MBridgeReportResponseThread");
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
    }

    /* JADX INFO: renamed from: a */
    public final void m114650a(InterfaceC17187q interfaceC17187q) {
        this.f125534a = interfaceC17187q;
    }

    /* JADX INFO: renamed from: a */
    public final void m114651a(C17189s c17189s, Map<String, String> map, boolean z2) {
        if (C17195y.m114871a(map)) {
            InterfaceC17187q interfaceC17187q = this.f125534a;
            if (interfaceC17187q != null) {
                try {
                    interfaceC17187q.mo114812a(c17189s, 0, "params is null");
                    return;
                } catch (Exception e3) {
                    if (C17126a.f125474a) {
                        Log.e("TrackManager", "send error", e3);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        try {
            if (!C17195y.m114874b(this.f125539f)) {
                C17180v c17180vM114755a = C17178n.m114755a(new C17166b(this.f125536c.m114810c()), new C17151g(this.f125540g), this.f125535b, null);
                this.f125539f = c17180vM114755a;
                c17180vM114755a.m114802a();
            }
            C17191u c17191u = this.f125538e == 1 ? new C17191u(this.f125536c.m114809b(), 1, this.f125536c.m114808a()) : new C17191u(this.f125536c.m114809b(), 1);
            c17191u.m114846a(map);
            c17191u.m114762b(false);
            c17191u.m114766c(true);
            c17191u.m114769d(true);
            c17191u.m114845a(this.f125537d);
            c17191u.m114843a(z2 ? AbstractC17179u.b.HIGH : AbstractC17179u.b.NORMAL);
            c17191u.m114844a((C17181w.b) new b(this.f125534a, c17189s));
            c17191u.m114760a((C17181w.a) new a(this.f125534a, c17189s));
            this.f125539f.m114801a(c17191u);
        } catch (Exception e4) {
            if (C17126a.f125474a) {
                Log.e("TrackManager", "send error", e4);
            }
            if (C17195y.m114874b(this.f125534a)) {
                this.f125534a.mo114812a(c17189s, 0, e4.getMessage());
            }
        }
    }
}
