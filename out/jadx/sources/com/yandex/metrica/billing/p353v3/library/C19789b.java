package com.yandex.metrica.billing.p353v3.library;

import android.os.Handler;
import android.os.Looper;
import com.android.billingclient.api.BillingClient;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.billing.v3.library.b */
/* JADX INFO: loaded from: classes5.dex */
class C19789b {

    /* JADX INFO: renamed from: a */
    private final Handler f144587a;

    /* JADX INFO: renamed from: b */
    private final BillingClient f144588b;

    /* JADX INFO: renamed from: c */
    private final Set f144589c;

    C19789b(BillingClient billingClient) {
        this(billingClient, new Handler(Looper.getMainLooper()));
    }

    C19789b(BillingClient billingClient, Handler handler) {
        this.f144588b = billingClient;
        this.f144589c = new HashSet();
        this.f144587a = handler;
    }

    /* JADX INFO: renamed from: b */
    void m129936b(Object obj) {
        this.f144589c.add(obj);
    }

    /* JADX INFO: renamed from: c */
    void m129937c(Object obj) {
        this.f144589c.remove(obj);
        if (this.f144589c.size() == 0) {
            this.f144587a.post(new C19788a(this));
        }
    }
}
