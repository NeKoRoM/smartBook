package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC24277m0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24303n0 f165291a;

    public RunnableC24277m0(C24303n0 c24303n0) {
        this.f165291a = c24303n0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f165291a.f165365a;
        C24110fj c24110fj = AbstractC23472Fi.f163245a;
        synchronized (c24110fj) {
            try {
                c24110fj.f164808b = AbstractC23471Fh.f163244a.m144200a(context, "20799a27-fa80-4b36-b2db-0f8141f24180");
                Iterator it = c24110fj.f164807a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC23656Na) it.next()).mo144201a(c24110fj.f164808b);
                }
                c24110fj.f164807a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
