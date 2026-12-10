package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Gh */
/* JADX INFO: loaded from: classes11.dex */
public final class C23495Gh {

    /* JADX INFO: renamed from: a */
    public final HashMap f163281a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final C24329o0 f163282b;

    public C23495Gh(C24329o0 c24329o0) {
        this.f163282b = c24329o0;
    }

    /* JADX INFO: renamed from: a */
    public static C23495Gh m144199a() {
        return AbstractC23471Fh.f163244a;
    }

    /* JADX INFO: renamed from: a */
    public final C24606yh m144200a(Context context, String str) {
        C24606yh c24606yh = (C24606yh) this.f163281a.get(str);
        if (c24606yh == null) {
            synchronized (this.f163281a) {
                try {
                    c24606yh = (C24606yh) this.f163281a.get(str);
                    if (c24606yh == null) {
                        IHandlerExecutor iHandlerExecutorM145160a = C24385q4.m145682i().f165552c.m145160a();
                        this.f163282b.getClass();
                        if (C24303n0.f165363e == null) {
                            ((C24546w9) iHandlerExecutorM145160a).f165900b.post(new RunnableC23447Eh(this, context));
                        }
                        c24606yh = new C24606yh(context.getApplicationContext(), str, new C24329o0());
                        this.f163281a.put(str, c24606yh);
                        c24606yh.m145976c(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c24606yh;
    }
}
