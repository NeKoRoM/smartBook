package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.lang.ref.WeakReference;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jb */
/* JADX INFO: loaded from: classes14.dex */
public final class RunnableC24210jb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final WeakReference f165098a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f165099b;

    public RunnableC24210jb(Handler handler, AbstractC23720Q2 abstractC23720Q2) {
        this.f165098a = new WeakReference(handler);
        this.f165099b = new WeakReference(abstractC23720Q2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = (Handler) this.f165098a.get();
        AbstractC23720Q2 abstractC23720Q2 = (AbstractC23720Q2) this.f165099b.get();
        if (handler == null || abstractC23720Q2 == null) {
            return;
        }
        boolean zMo144582f = abstractC23720Q2.f163741b.mo144582f();
        if (!zMo144582f) {
            PublicLogger publicLogger = abstractC23720Q2.f163742c;
            Set set = AbstractC24442s9.f165690a;
            EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
            C23988b4 c23988b4 = new C23988b4("", "", 3, 0, publicLogger);
            C23663Nh c23663Nh = abstractC23720Q2.f163747h;
            C23925Yg c23925Yg = abstractC23720Q2.f163741b;
            c23663Nh.getClass();
            c23663Nh.m144413a(C23663Nh.m144410a(c23988b4, c23925Yg), c23925Yg, 1, null);
        }
        if (zMo144582f) {
            return;
        }
        C24183ib.m145327a(handler, abstractC23720Q2, this);
    }
}
