package com.mbridge.msdk.newreward.function.p296c.p298b;

import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.C17151g;
import com.mbridge.msdk.tracker.network.C17180v;
import com.mbridge.msdk.tracker.network.toolbox.C17166b;
import com.mbridge.msdk.tracker.network.toolbox.C17174j;
import com.mbridge.msdk.tracker.network.toolbox.C17175k;
import com.mbridge.msdk.tracker.network.toolbox.C17178n;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.b.f */
/* JADX INFO: loaded from: classes10.dex */
public class C16692f {

    /* JADX INFO: renamed from: a */
    private static volatile C16692f f124556a;

    /* JADX INFO: renamed from: b */
    private C17180v f124557b;

    private C16692f() {
    }

    /* JADX INFO: renamed from: a */
    public static C16692f m113947a() {
        if (f124556a == null) {
            synchronized (C16692f.class) {
                try {
                    if (f124556a == null) {
                        f124556a = new C16692f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f124556a;
    }

    /* JADX INFO: renamed from: b */
    private C17180v m113948b() {
        if (this.f124557b == null) {
            C17180v c17180vM114755a = C17178n.m114755a(new C17166b(new C17175k()), new C17151g(m113949c()), 5, new C17174j());
            this.f124557b = c17180vM114755a;
            c17180vM114755a.m114802a();
        }
        return this.f124557b;
    }

    /* JADX INFO: renamed from: c */
    private static ThreadPoolExecutor m113949c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 100L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.newreward.function.c.b.f.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("campaign_response_thread");
                return thread;
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final void m113950a(C16687a c16687a) {
        m113948b().m114801a(c16687a);
    }

    /* JADX INFO: renamed from: a */
    public final void m113951a(AbstractC17179u<JSONObject> abstractC17179u) {
        m113948b().m114801a(abstractC17179u);
    }
}
