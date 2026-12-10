package com.yandex.metrica.billing.p354v4.library;

import android.os.Handler;
import android.os.Looper;
import com.android.billingclient.api.BillingClient;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.billing.v4.library.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C19800b {

    /* JADX INFO: renamed from: a */
    private final Set f144645a;

    /* JADX INFO: renamed from: b */
    private final BillingClient f144646b;

    /* JADX INFO: renamed from: c */
    private final Handler f144647c;

    public C19800b(BillingClient billingClient, Handler mainHandler) {
        Intrinsics.m151744j(billingClient, "billingClient");
        Intrinsics.m151744j(mainHandler, "mainHandler");
        this.f144646b = billingClient;
        this.f144647c = mainHandler;
        this.f144645a = new LinkedHashSet();
    }

    public /* synthetic */ C19800b(BillingClient billingClient, Handler handler, int i3) {
        this(billingClient, (i3 & 2) != 0 ? new Handler(Looper.getMainLooper()) : null);
    }

    /* JADX INFO: renamed from: b */
    public final void m129973b(Object listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f144645a.add(listener);
    }

    /* JADX INFO: renamed from: c */
    public final void m129974c(Object listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f144645a.remove(listener);
        if (this.f144645a.size() == 0) {
            this.f144647c.post(new C19799a(this));
        }
    }
}
