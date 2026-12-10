package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingResult;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C23270h extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23273k f162682a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BillingResult f162683b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f162684c;

    public C23270h(C23273k c23273k, BillingResult billingResult, List list) {
        this.f162682a = c23273k;
        this.f162683b = billingResult;
        this.f162684c = list;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C23273k c23273k = this.f162682a;
        BillingResult billingResult = this.f162683b;
        List list = this.f162684c;
        c23273k.getClass();
        if (billingResult.getResponseCode() == 0 && !list.isEmpty()) {
            UtilsProvider utilsProvider = c23273k.f162691c;
            Function0 function0 = c23273k.f162692d;
            List list2 = c23273k.f162693e;
            C23269g c23269g = c23273k.f162694f;
            C23280r c23280r = new C23280r(utilsProvider, function0, list2, list, c23269g);
            c23269g.f162681c.add(c23280r);
            c23273k.f162691c.getUiExecutor().execute(new C23272j(c23273k, c23280r));
        }
        C23273k c23273k2 = this.f162682a;
        c23273k2.f162694f.m143901a(c23273k2);
    }
}
