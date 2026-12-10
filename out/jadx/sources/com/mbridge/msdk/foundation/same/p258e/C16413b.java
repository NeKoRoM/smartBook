package com.mbridge.msdk.foundation.same.p258e;

import android.annotation.SuppressLint;
import android.content.Context;
import com.mbridge.msdk.foundation.tools.C16491ah;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.e.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16413b {

    /* JADX INFO: renamed from: a */
    ThreadPoolExecutor f123180a;

    /* JADX INFO: renamed from: b */
    HashMap<Long, AbstractRunnableC16412a> f123181b;

    /* JADX INFO: renamed from: c */
    WeakReference<Context> f123182c;

    @SuppressLint({"UseSparseArrays"})
    public C16413b(Context context) {
        if (C16491ah.m112977a().m112988a("c_t_l_t_p", true)) {
            this.f123180a = C16414c.m112550a();
        } else {
            if (C16491ah.m112977a().m112988a("c_t_p_t_l", true)) {
                int iAvailableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
                this.f123180a = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            } else {
                this.f123180a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            }
            this.f123180a.allowCoreThreadTimeOut(true);
        }
        this.f123181b = new HashMap<>();
        this.f123182c = new WeakReference<>(context);
    }

    @SuppressLint({"UseSparseArrays"})
    public C16413b(Context context, int i3) {
        if (C16491ah.m112977a().m112988a("c_t_l_t_p", true)) {
            this.f123180a = C16414c.m112550a();
        } else {
            if (i3 == 0) {
                this.f123180a = new ThreadPoolExecutor(1, 5, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            } else {
                this.f123180a = new ThreadPoolExecutor(i3, (i3 * 2) + 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
            }
            this.f123180a.allowCoreThreadTimeOut(true);
        }
        this.f123181b = new HashMap<>();
        this.f123182c = new WeakReference<>(context);
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m112545b(final AbstractRunnableC16412a abstractRunnableC16412a, final AbstractRunnableC16412a.a aVar) {
        this.f123181b.put(Long.valueOf(abstractRunnableC16412a.getId()), abstractRunnableC16412a);
        abstractRunnableC16412a.setOnStateChangeListener(new AbstractRunnableC16412a.a() { // from class: com.mbridge.msdk.foundation.same.e.b.1
            @Override // com.mbridge.msdk.foundation.same.p258e.AbstractRunnableC16412a.a
            /* JADX INFO: renamed from: a */
            public final void mo111689a(AbstractRunnableC16412a.b bVar) {
                if (bVar == AbstractRunnableC16412a.b.CANCEL || bVar == AbstractRunnableC16412a.b.FINISH) {
                    C16413b.this.f123181b.remove(Long.valueOf(abstractRunnableC16412a.getId()));
                } else if (bVar == AbstractRunnableC16412a.b.RUNNING && C16413b.this.f123182c.get() == null) {
                    C16413b.this.m112546a();
                }
                AbstractRunnableC16412a.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo111689a(bVar);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m112546a() {
        try {
            Iterator<Map.Entry<Long, AbstractRunnableC16412a>> it = this.f123181b.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().cancel();
            }
            this.f123181b.clear();
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112547a(AbstractRunnableC16412a abstractRunnableC16412a) {
        m112545b(abstractRunnableC16412a, null);
        this.f123180a.execute(abstractRunnableC16412a);
    }

    /* JADX INFO: renamed from: a */
    public final void m112548a(AbstractRunnableC16412a abstractRunnableC16412a, AbstractRunnableC16412a.a aVar) {
        m112545b(abstractRunnableC16412a, aVar);
        this.f123180a.execute(abstractRunnableC16412a);
    }
}
