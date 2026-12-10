package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C23263a extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23266d f162664a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BillingResult f162665b;

    public C23263a(C23266d c23266d, BillingResult billingResult) {
        this.f162664a = c23266d;
        this.f162665b = billingResult;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C23266d c23266d = this.f162664a;
        BillingResult billingResult = this.f162665b;
        c23266d.getClass();
        if (billingResult.getResponseCode() != 0) {
            return;
        }
        for (String str : CollectionsKt.m151045q("inapp", "subs")) {
            BillingConfig billingConfig = c23266d.f162671a;
            BillingClient billingClient = c23266d.f162672b;
            UtilsProvider utilsProvider = c23266d.f162673c;
            C23269g c23269g = c23266d.f162674d;
            C23278p c23278p = new C23278p(billingConfig, billingClient, utilsProvider, str, c23269g);
            c23269g.f162681c.add(c23278p);
            c23266d.f162673c.getUiExecutor().execute(new C23265c(c23266d, str, c23278p));
        }
    }
}
