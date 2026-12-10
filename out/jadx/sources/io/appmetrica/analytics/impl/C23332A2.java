package io.appmetrica.analytics.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.BiConsumer;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.A2 */
/* JADX INFO: loaded from: classes9.dex */
public final class C23332A2 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final BiConsumer f162935a;

    /* JADX INFO: renamed from: b */
    public final ICommonExecutor f162936b;

    public C23332A2(C23839V2 c23839v2, ICommonExecutor iCommonExecutor) {
        this.f162935a = c23839v2;
        this.f162936b = iCommonExecutor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f162936b.execute(new RunnableC24617z2(this, context, intent));
    }
}
