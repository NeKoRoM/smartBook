package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.SystemClock;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ib */
/* JADX INFO: loaded from: classes11.dex */
public final class C24183ib {

    /* JADX INFO: renamed from: a */
    public final Handler f165051a;

    /* JADX INFO: renamed from: b */
    public final AbstractC23720Q2 f165052b;

    /* JADX INFO: renamed from: c */
    public final RunnableC24210jb f165053c;

    public C24183ib(Handler handler, AbstractC23720Q2 abstractC23720Q2) {
        this.f165051a = handler;
        this.f165052b = abstractC23720Q2;
        this.f165053c = new RunnableC24210jb(handler, abstractC23720Q2);
    }

    /* JADX INFO: renamed from: a */
    public static void m145327a(Handler handler, AbstractC23720Q2 abstractC23720Q2, Runnable runnable) {
        handler.removeCallbacks(runnable, abstractC23720Q2.f163741b.f164187b.getApiKey());
        handler.postAtTime(runnable, abstractC23720Q2.f163741b.f164187b.getApiKey(), SystemClock.uptimeMillis() + ((long) (((Integer) WrapUtils.getOrDefault(abstractC23720Q2.f163741b.f164187b.getSessionTimeout(), 10)).intValue() * UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)));
    }
}
